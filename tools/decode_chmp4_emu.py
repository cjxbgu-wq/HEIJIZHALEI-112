#!/usr/bin/env python3
"""Emulate the CHMP4 asset decryptor (assets/sh + 0x30bc) with Unicorn.

The wrapper ELF accepts ``sh chmp4.sh <args...>``. Its hex decoder allocates a
buffer and calls a block cipher routine at offset 0x30bc with two 16-byte keys
("nvshendaesdkey12", "csfd12349876admi"). This script bypasses the obfuscated
key-builder functions, hex-decodes chmp4.sh, runs the actual in-binary
decryptor, and trims its PKCS#7-like padding.

Requires: pyelftools, unicorn. Tested with Python 3.13, Unicorn 2.1.4.
"""
from __future__ import annotations

import argparse
import binascii
import io
import struct
import sys
from pathlib import Path

from unicorn import (
    UC_ARCH_ARM,
    UC_HOOK_CODE,
    UC_HOOK_MEM_READ_UNMAPPED,
    UC_HOOK_MEM_WRITE_UNMAPPED,
    UC_MODE_ARM,
    UC_MODE_LITTLE_ENDIAN,
    Uc,
    UcError,
)
from unicorn.arm_const import (
    UC_ARM_REG_CPSR,
    UC_ARM_REG_LR,
    UC_ARM_REG_PC,
    UC_ARM_REG_R0,
    UC_ARM_REG_R1,
    UC_ARM_REG_R2,
    UC_ARM_REG_R3,
    UC_ARM_REG_R5,
    UC_ARM_REG_R6,
    UC_ARM_REG_SP,
    UC_CPU_ARM_CORTEX_A15,
)
from elftools.elf.elffile import ELFFile

BASE = 0x10000000
STACK = 0x70000000
STACKSZ = 0x100000
HEAP = 0x60000000
HEAPSZ = 0x1000000
SENTINEL = 0x7FFF0000
DATA = 0x50010000
INBUF = 0x50030000
OUTBUF = 0x50020000
KEY1 = b"nvshendaesdkey12"
KEY2 = b"csfd12349876admi"
DECRYPT_OFFSET = 0x30BC
HEX_DECODE_OFFSET = 0x31B8


def cstr(uc, addr, limit=1 << 20):
    out = bytearray()
    while len(out) < limit:
        chunk = bytes(uc.mem_read(addr + len(out), min(256, limit - len(out))))
        end = chunk.find(0)
        if end >= 0:
            out += chunk[:end]
            break
        out += chunk
    return bytes(out)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--sh", required=True, type=Path)
    ap.add_argument("--input", required=True, type=Path)
    ap.add_argument("--output", required=True, type=Path)
    ap.add_argument("--raw-output", type=Path)
    args = ap.parse_args()

    blob = args.sh.read_bytes()
    elf = ELFFile(io.BytesIO(blob))
    uc = Uc(UC_ARCH_ARM, UC_MODE_ARM | UC_MODE_LITTLE_ENDIAN)
    uc.ctl_set_cpu_model(UC_CPU_ARM_CORTEX_A15)
    for seg in elf.iter_segments():
        if seg["p_type"] != "PT_LOAD":
            continue
        va, memsz = seg["p_vaddr"], seg["p_memsz"]
        start, end = va & ~0xFFF, (va + memsz + 0xFFF) & ~0xFFF
        uc.mem_map(BASE + start, end - start)
        uc.mem_write(BASE + va, blob[seg["p_offset"]:seg["p_offset"] + seg["p_filesz"]])
    for addr, size in ((STACK, STACKSZ), (HEAP, HEAPSZ), (SENTINEL, 0x1000),
                       (DATA, 0x10000), (INBUF, 0x10000), (OUTBUF, 0x10000)):
        uc.mem_map(addr, size)

    dynsym = elf.get_section_by_name(".dynsym")
    pltmap = {}
    relplt = [r for s in elf.iter_sections() if s.name == ".rel.plt" for r in s.iter_relocations()]
    for i, rel in enumerate(relplt):
        pltmap[0x290C + i * 12] = dynsym.get_symbol(rel["r_info_sym"]).name

    data_next = [DATA + 0x1000]
    for section in elf.iter_sections():
        if section["sh_type"] not in ("SHT_REL", "SHT_RELA"):
            continue
        for rel in section.iter_relocations():
            off, typ, symidx = rel["r_offset"], rel["r_info_type"], rel["r_info_sym"]
            if section.name == ".rel.plt":
                name = dynsym.get_symbol(symidx).name
                stubs = [k for k, v in pltmap.items() if v == name]
                if stubs:
                    uc.mem_write(BASE + off, struct.pack("<I", BASE + stubs[0]))
            elif typ == 23:  # R_ARM_RELATIVE
                cur = struct.unpack("<I", uc.mem_read(BASE + off, 4))[0]
                uc.mem_write(BASE + off, struct.pack("<I", (cur + BASE) & 0xFFFFFFFF))
            elif typ == 21:  # R_ARM_GLOB_DAT
                name = dynsym.get_symbol(symidx).name
                stubs = [k for k, v in pltmap.items() if v == name]
                if stubs:
                    uc.mem_write(BASE + off, struct.pack("<I", BASE + stubs[0]))
                else:
                    ptr = data_next[0]
                    data_next[0] += 0x100
                    uc.mem_write(BASE + off, struct.pack("<I", ptr))

    heap_next = [HEAP]

    def alloc(n):
        n = max(16, (n + 15) & ~15)
        ptr = heap_next[0]
        heap_next[0] += n
        uc.mem_write(ptr, b"\x00" * n)
        return ptr

    def ret(value=None):
        if value is not None:
            uc.reg_write(UC_ARM_REG_R0, value & 0xFFFFFFFF)
        lr = uc.reg_read(UC_ARM_REG_LR)
        uc.reg_write(UC_ARM_REG_CPSR, uc.reg_read(UC_ARM_REG_CPSR) | 0x20)
        uc.reg_write(UC_ARM_REG_PC, lr | 1)

    calls = {}

    def handle_import(name):
        r0 = uc.reg_read(UC_ARM_REG_R0)
        r1 = uc.reg_read(UC_ARM_REG_R1)
        r2 = uc.reg_read(UC_ARM_REG_R2)
        calls[name] = calls.get(name, 0) + 1
        if name in ("malloc", "calloc"):
            ret(alloc(r0 if name == "malloc" else r0 * r1))
        elif name in ("__aeabi_memclr", "__aeabi_memclr8", "__aeabi_memclr4"):
            if r1:
                uc.mem_write(r0, b"\x00" * r1)
            ret(0)
        elif name in ("__aeabi_memcpy", "__aeabi_memcpy4", "__aeabi_memmove", "__aeabi_memmove4"):
            uc.mem_write(r0, bytes(uc.mem_read(r1, r2)))
            ret(r0)
        elif name == "free":
            ret(0)
        elif name in ("strlen", "__strlen_chk"):
            ret(len(cstr(uc, r0)))
        elif name == "isxdigit":
            ret(1 if (48 <= r0 <= 57 or 65 <= r0 <= 70 or 97 <= r0 <= 102) else 0)
        elif name == "islower":
            ret(1 if 97 <= r0 <= 122 else 0)
        elif name in ("pthread_once", "pthread_mutex_lock", "pthread_mutex_unlock",
                      "pthread_getspecific", "pthread_setspecific"):
            ret(0)
        elif name == "pthread_key_create":
            if r0:
                uc.mem_write(r0, struct.pack("<I", 1))
            ret(0)
        elif name == "__stack_chk_fail":
            raise RuntimeError("stack_chk_fail")
        else:
            raise RuntimeError(f"unhandled import {name} r0={r0:#x} r1={r1:#x} r2={r2:#x}")

    counts = [0]

    def on_code(uc_, addr, size, _user):
        if (addr & ~1) == SENTINEL:
            uc_.emu_stop()
            return
        off = (addr & ~1) - BASE
        # Unicorn 2.1.4 does not execute the NEON pair at 0x30f2/0x30f6 on
        # this generic ARM CPU model. It is a straight 32-byte load+store from
        # r6 to r5; perform the equivalent copy and skip both instructions.
        if off == 0x30F2:
            r5 = uc_.reg_read(UC_ARM_REG_R5)
            r6 = uc_.reg_read(UC_ARM_REG_R6)
            uc_.mem_write(r5, bytes(uc_.mem_read(r6, 32)))
            uc_.reg_write(UC_ARM_REG_CPSR, uc_.reg_read(UC_ARM_REG_CPSR) | 0x20)
            uc_.reg_write(UC_ARM_REG_PC, (addr + 8) | 1)
            return
        if off in pltmap:
            handle_import(pltmap[off])
            return
        counts[0] += 1
        if counts[0] > 5_000_000:
            uc_.emu_stop()
            raise RuntimeError("instruction limit exceeded")

    def on_invalid(uc_, access, addr, size, value, _user):
        raise RuntimeError(f"invalid memory access type={access} addr={addr:#x} size={size} "
                           f"pc={uc_.reg_read(UC_ARM_REG_PC):#x}")

    uc.hook_add(UC_HOOK_CODE, on_code)
    uc.hook_add(UC_HOOK_MEM_READ_UNMAPPED | UC_HOOK_MEM_WRITE_UNMAPPED, on_invalid)

    hex_text = args.input.read_bytes().strip()
    raw = binascii.unhexlify(hex_text)
    if len(raw) % 16:
        raise ValueError("ciphertext must be 16-byte aligned")
    uc.mem_write(INBUF, raw)
    uc.mem_write(OUTBUF, b"\x00" * len(raw))
    key1, key2 = DATA + 0x100, DATA + 0x200
    uc.mem_write(key1, KEY1 + b"\x00")
    uc.mem_write(key2, KEY2 + b"\x00")
    sp = STACK + STACKSZ - 0x10000
    uc.mem_write(sp, struct.pack("<I", key2))
    uc.reg_write(UC_ARM_REG_SP, sp)
    uc.reg_write(UC_ARM_REG_LR, SENTINEL | 1)
    uc.reg_write(UC_ARM_REG_R0, OUTBUF)
    uc.reg_write(UC_ARM_REG_R1, INBUF)
    uc.reg_write(UC_ARM_REG_R2, len(raw))
    uc.reg_write(UC_ARM_REG_R3, key1)
    uc.reg_write(UC_ARM_REG_CPSR, 0x20 | 0x13)
    try:
        uc.emu_start((BASE + DECRYPT_OFFSET) | 1, 0)
    except UcError as exc:
        pc = uc.reg_read(UC_ARM_REG_PC)
        print(f"emulation error: {exc}; pc={pc:#x} offset={pc - BASE:#x} "
              f"instructions={counts[0]} calls={calls}", file=sys.stderr)
        try:
            print("code:", bytes(uc.mem_read(pc - 8, 24)).hex(), file=sys.stderr)
        except UcError:
            pass
        raise
    out = bytes(uc.mem_read(OUTBUF, len(raw)))
    if args.raw_output:
        args.raw_output.write_bytes(out)
    pad = out[-1]
    if pad == 0:
        # The wrapper passes the result to fputs(); a NUL-terminated script is
        # the normal case (outer 0x3258 leaves trailing zeroes untouched).
        plain = out.rstrip(b"\x00")
    elif 0 < pad <= 16:
        # Outer 0x3258 zeroes the final `pad` bytes without checking their
        # value; mirror its length reduction.
        plain = out[:-pad]
    else:
        raise ValueError(f"unexpected trailing pad byte {pad:#x}; tail={out[-32:].hex()}")
    args.output.write_bytes(plain)
    print(f"ciphertext={len(raw)} plaintext={len(plain)} padding={pad}")
    print(f"instructions={counts[0]} imports={calls}")
    print("head:", plain[:200])
    print("tail:", plain[-200:])


if __name__ == "__main__":
    main()
