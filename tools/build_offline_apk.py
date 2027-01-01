#!/usr/bin/env python3
"""Rebuild com.telegram.a1064 2.0.40 with all license/network gates removed.

Inputs are the untouched APK and the recovered Smali trees in this repository.
The script assembles a new classes.dex, patches the two arm64 native files,
repackages the APK without the stale v1 signature, and signs it with APK
Signature Scheme v2 using the AOSP test key (the key that signed the sample).

The output is functionally reproducible, not bit-for-bit reproducible: smali
2.5.2 can vary DEX debug/layout ordering between runs.  See
docs/BUILD_AND_VERIFY.md for the commands and the documented hash caveat.
"""
from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import shutil
import struct
import subprocess
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_APK = ROOT / "apk" / "base.apk.1"
DEFAULT_SMALI = ROOT / "decompiled" / "smali"
DEFAULT_NATIVE = ROOT / "native" / "apk_assets"
DEFAULT_KEY = ROOT / "keys" / "testkey.pk8"
DEFAULT_CERT = ROOT / "keys" / "testkey.x509.pem"

# 2100-01-01T00:00:00Z.  The UI only formats this value; there is no remote
# clock source anymore.
FUTURE_MS = 4102444800000
FAKE_TOKEN = "OFFLINE-BUILD-2027"
FAKE_REMAIN = 0x7FFFFFFF


def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def sha256_file(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def replace_method(text: str, signature: str, replacement: str) -> str:
    """Replace one complete .method block, asserting it occurs exactly once."""
    pattern = re.compile(
        r"^\.method[^\n]*" + re.escape(signature) + r"\n.*?^\.end method\n",
        re.MULTILINE | re.DOTALL,
    )
    matches = list(pattern.finditer(text))
    if len(matches) != 1:
        raise RuntimeError(f"method {signature!r}: expected 1 match, found {len(matches)}")
    m = matches[0]
    if not replacement.endswith("\n"):
        replacement += "\n"
    return text[: m.start()] + replacement + text[m.end() :]


def replace_once(text: str, old: str, new: str, label: str) -> str:
    n = text.count(old)
    if n != 1:
        raise RuntimeError(f"{label}: expected 1 match, found {n}")
    return text.replace(old, new, 1)


def java_patches(stage_smali: Path, evidence: dict) -> None:
    """Apply the audited by-name patches to a staging copy of Smali."""
    native = stage_smali / "com" / "nmmedit" / "protect" / "NativeUtil.smali"
    text = native.read_text(encoding="utf-8")
    text = replace_method(
        text,
        "static constructor <clinit>()V",
        """.method static constructor <clinit>()V
    .registers 1

    # NMMP dex-vm is no longer used: every virtualized method is already
    # restored to Dalvik bytecode in the baseline DEX.
    return-void
.end method""",
    )
    text = replace_method(
        text,
        "classesInit0(I)V",
        """.method public static classesInit0(I)V
    .registers 1

    return-void
.end method""",
    )
    native.write_text(text, encoding="utf-8", newline="\n")

    # ---- Root shell discovery (real-device issue: granted Root but app still
    # asks for an "su path") ------------------------------------------------
    # The vendor libsu clone scans only System.getenv("PATH").  KernelSU,
    # APatch and Magisk-family managers commonly keep su in manager-specific
    # directories, so a granted package can still fall back to a non-root
    # shell.  Try the known absolute paths first, also accept absolute paths
    # added through s2.b.i()/w.a(), and return the absolute path for PATH hits.
    w = stage_smali / "t2" / "w.smali"
    text = w.read_text(encoding="utf-8")
    text = replace_method(
        text,
        "public static f()Ljava/lang/String;",
        """.method public static f()Ljava/lang/String;
    .registers 8

    const/16 v0, 0xe
    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0
    const-string v2, "/data/adb/ksu/bin/su"
    aput-object v2, v0, v1
    const/4 v1, 0x1
    const-string v2, "/data/adb/ap/bin/su"
    aput-object v2, v0, v1
    const/4 v1, 0x2
    const-string v2, "/data/adb/magisk/su"
    aput-object v2, v0, v1
    const/4 v1, 0x3
    const-string v2, "/data/adb/apatch/su"
    aput-object v2, v0, v1
    const/4 v1, 0x4
    const-string v2, "/system/bin/su"
    aput-object v2, v0, v1
    const/4 v1, 0x5
    const-string v2, "/system/xbin/su"
    aput-object v2, v0, v1
    const/4 v1, 0x6
    const-string v2, "/sbin/su"
    aput-object v2, v0, v1
    const/4 v1, 0x7
    const-string v2, "/su/bin/su"
    aput-object v2, v0, v1
    const/16 v1, 0x8
    const-string v2, "/vendor/bin/su"
    aput-object v2, v0, v1
    const/16 v1, 0x9
    const-string v2, "/debug_ramdisk/su"
    aput-object v2, v0, v1
    const/16 v1, 0xa
    const-string v2, "/odm/bin/su"
    aput-object v2, v0, v1
    const/16 v1, 0xb
    const-string v2, "/product/bin/su"
    aput-object v2, v0, v1
    const/16 v1, 0xc
    const-string v2, "/data/local/bin/su"
    aput-object v2, v0, v1
    const/16 v1, 0xd
    const-string v2, "/apex/com.android.runtime/bin/su"
    aput-object v2, v0, v1

    array-length v1, v0
    const/4 v2, 0x0

    :loop_abs
    if-ge v2, v1, :after_abs
    aget-object v3, v0, v2
    new-instance v4, Ljava/io/File;
    invoke-direct {v4, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    invoke-virtual {v4}, Ljava/io/File;->canExecute()Z
    move-result v5
    if-eqz v5, :next_abs
    return-object v3

    :next_abs
    add-int/lit8 v2, v2, 0x1
    goto :loop_abs

    :after_abs
    sget-object v0, Lt2/w;->c:Ljava/util/List;
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;
    move-result-object v0

    :loop_list
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z
    move-result v1
    if-eqz v1, :scan_path
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;
    move-result-object v1
    check-cast v1, Ljava/lang/String;
    const-string v2, "/"
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
    move-result v2
    if-eqz v2, :loop_list
    new-instance v3, Ljava/io/File;
    invoke-direct {v3, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    invoke-virtual {v3}, Ljava/io/File;->canExecute()Z
    move-result v3
    if-eqz v3, :loop_list
    return-object v1

    :scan_path
    const-string v0, "PATH"
    invoke-static {v0}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;
    move-result-object v0
    if-nez v0, :fallback
    const-string v1, ":"
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;
    move-result-object v0
    array-length v1, v0
    const/4 v2, 0x0

    :loop_dirs
    if-ge v2, v1, :fallback
    aget-object v3, v0, v2
    sget-object v4, Lt2/w;->c:Ljava/util/List;
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;
    move-result-object v4

    :loop_names
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z
    move-result v5
    if-eqz v5, :next_dir
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;
    move-result-object v5
    check-cast v5, Ljava/lang/String;
    new-instance v6, Ljava/io/File;
    invoke-direct {v6, v3, v5}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    invoke-virtual {v6}, Ljava/io/File;->canExecute()Z
    move-result v7
    if-eqz v7, :loop_names
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    move-result-object v0
    return-object v0

    :next_dir
    add-int/lit8 v2, v2, 0x1
    goto :loop_dirs

    :fallback
    const-string v0, "su"
    return-object v0
.end method""",
    )
    w.write_text(text, encoding="utf-8", newline="\n")

    splash = stage_smali / "com" / "nvshen" / "chmp4" / "SplashActivity.smali"
    text = splash.read_text(encoding="utf-8")
    text = replace_once(
        text,
        """    const-wide/16 v1, 0xa

    invoke-virtual {v0, v1, v2}, Ls2/b$a;->c(J)Ls2/b$a;""",
        """    const-wide/16 v1, 0x3c

    invoke-virtual {v0, v1, v2}, Ls2/b$a;->c(J)Ls2/b$a;""",
        "Splash root-prompt timeout",
    )
    text = replace_once(
        text,
        """    invoke-static {v0, v2, v3}, Landroid/system/Os;->setenv(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;""",
        """    invoke-static {v0, v2, v3}, Landroid/system/Os;->setenv(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/b;->i(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;""",
        "Splash custom su path registration",
    )
    splash.write_text(text, encoding="utf-8", newline="\n")

    d = stage_smali / "com" / "nvshen" / "chmp4" / "d.smali"
    text = d.read_text(encoding="utf-8")

    text = replace_method(
        text,
        "public b0(Lcom/nvshen/chmp4/d$e;)V",
        f""".method public b0(Lcom/nvshen/chmp4/d$e;)V
    .registers 4

    # Offline replacement for POST /camera/device: install a non-expiring
    # local license, then invoke the original UI callback with code 200.
    const v0, 0x7fffffff
    iput v0, p0, Lcom/nvshen/chmp4/d;->d:I
    const v0, 0x0
    iput v0, p0, Lcom/nvshen/chmp4/d;->f:I
    const/4 v0, 0x0
    iput v0, p0, Lcom/nvshen/chmp4/d;->i:I
    const-wide v0, 0x3bb2cc3d800L
    iput-wide v0, p0, Lcom/nvshen/chmp4/d;->e:J
    const-string/jumbo v0, "{FAKE_TOKEN}"
    iput-object v0, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    invoke-direct {{p0}}, Lcom/nvshen/chmp4/d;->N()V
    const/16 v0, 0xc8
    const-string v1, "{{}}"
    invoke-interface {{p1, v0, v1}}, Lcom/nvshen/chmp4/d$e;->a(ILjava/lang/String;)V
    return-void
.end method""",
    )

    text = replace_method(
        text,
        "public f(Ljava/lang/String;Lcom/nvshen/chmp4/d$f;)V",
        f""".method public f(Ljava/lang/String;Lcom/nvshen/chmp4/d$f;)V
    .registers 5

    # Offline replacement for POST /camera/useTimeCode.  The entered code is
    # deliberately ignored; any non-empty code accepted by the UI succeeds.
    const v0, 0x7fffffff
    iput v0, p0, Lcom/nvshen/chmp4/d;->d:I
    const v0, 0x0
    iput v0, p0, Lcom/nvshen/chmp4/d;->f:I
    const/4 v0, 0x0
    iput v0, p0, Lcom/nvshen/chmp4/d;->i:I
    const-wide v0, 0x3bb2cc3d800L
    iput-wide v0, p0, Lcom/nvshen/chmp4/d;->e:J
    const-string/jumbo v0, "{FAKE_TOKEN}"
    iput-object v0, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    invoke-direct {{p0}}, Lcom/nvshen/chmp4/d;->N()V
    const/16 v0, 0xc8
    invoke-interface {{p2, v0}}, Lcom/nvshen/chmp4/d$f;->a(I)V
    return-void
.end method""",
    )

    # ProgressDialog.show() raises BadTokenException on current Android
    # releases when this app calls it from onCreate.  The dialog is cosmetic;
    # make the factory a safe null object.
    text = replace_method(
        text,
        "public i(Ljava/lang/String;)Landroid/app/ProgressDialog;",
        """.method public i(Ljava/lang/String;)Landroid/app/ProgressDialog;
    .registers 2

    const/4 v0, 0x0
    return-object v0
.end method""",
    )

    text = replace_method(
        text,
        "public v()J",
        f""".method public v()J
    .registers 3

    const-wide v0, 0x3bb2cc3d800L
    return-wide v0
.end method""",
    )

    # Remove the expiry/token gate from Z and initialize local state directly.
    # The remaining method body is the untouched privileged shell launcher.
    zpat = re.compile(
        r"^\.method public Z\(\)V\n.*?^\.end method\n", re.MULTILINE | re.DOTALL
    )
    zm = list(zpat.finditer(text))
    if len(zm) != 1:
        raise RuntimeError("Z()V block not found exactly once")
    block = zm[0].group(0)
    # Match the label at start of a line.  A plain substring search would
    # hit the earlier "if-ge ..., :cond_2e" branch instruction.
    tail_match = re.search(r"^[ \t]*:cond_2e[ \t]*$", block, re.MULTILINE)
    if not tail_match:
        raise RuntimeError("Z()V body anchor :cond_2e missing")
    tail_at = tail_match.start()
    new_z = f""".method public Z()V
    .registers 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {{
            "DefaultLocale"
        }}
    .end annotation

    invoke-static {{}}, Ls2/b;->J()Ls2/b;

    # Local license state: no expiry check, no token length gate, no server.
    const v0, 0x7fffffff
    iput v0, p0, Lcom/nvshen/chmp4/d;->d:I
    const v0, 0x0
    iput v0, p0, Lcom/nvshen/chmp4/d;->f:I
    const/4 v0, 0x0
    iput v0, p0, Lcom/nvshen/chmp4/d;->i:I
    const-wide v0, 0x3bb2cc3d800L
    iput-wide v0, p0, Lcom/nvshen/chmp4/d;->e:J
    const-string/jumbo v0, "{FAKE_TOKEN}"
    iput-object v0, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    :try_start_3
"""
    # Keep :try_start_3 a zero-width anchor.  The following label is the
    # original shell invocation section.
    new_z += "    goto :cond_2e\n\n"
    new_z += block[tail_at : block.rfind(".end method")]
    new_z += ".end method\n"
    text = text[: zm[0].start()] + new_z + text[zm[0].end() :]
    d.write_text(text, encoding="utf-8", newline="\n")

    main = stage_smali / "com" / "nvshen" / "chmp4" / "MainActivity.smali"
    text = main.read_text(encoding="utf-8")
    text = replace_method(
        text,
        "public M()V",
        """.method public M()V
    .registers 1

    # Remote APK update is disabled in the offline build.  It would otherwise
    # install the vendor's signed package over this build.
    return-void
.end method""",
    )
    text = replace_method(
        text,
        "protected onResume()V",
        """.method protected onResume()V
    .registers 2

    invoke-super {p0}, Landroidx/fragment/app/d;->onResume()V
    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;
    move-result-object v0
    invoke-virtual {v0}, Lcom/nvshen/chmp4/k;->b()Landroid/os/IBinder;
    # Removed: d.l("crashReport"), which uploaded tombstones to mp4vcam.xyz.
    return-void
.end method""",
    )
    main.write_text(text, encoding="utf-8", newline="\n")

    evidence["java"] = {
        "nativeutil": "nmmp <clinit>/classesInit0 -> no-op; 146 restored methods stay Dalvik",
        "d.b0": "offline 200; license -> remain=INT_MAX, expiry=2100-01-01, token=OFFLINE-BUILD-2027",
        "d.f": "offline 200; activation code ignored; license installed",
        "d.Z": "expiry/token gate removed; shell launcher unchanged",
        "d.i": "ProgressDialog factory -> null (Android 16 BadTokenException compatibility)",
        "d.v": "returns 2100-01-01 epoch millis",
        "MainActivity.M": "remote update check disabled",
        "MainActivity.onResume": "crashReport upload removed; binder poll retained",
        "t2.w.f": "root discovery: KSU/APatch/Magisk and common su paths, absolute-path candidates, absolute PATH hits",
        "SplashActivity": "root prompt timeout 10s -> 60s; custom su file path registered directly",
    }


def va_to_offset(blob: bytes, va: int) -> int:
    """Resolve a virtual address to a file offset using ELF64 program headers."""
    if blob[:4] != b"\x7fELF" or blob[4] != 2 or blob[5] != 1:
        raise ValueError("expected a little-endian ELF64 image")
    e_phoff = struct.unpack_from("<Q", blob, 0x20)[0]
    e_phentsize, e_phnum = struct.unpack_from("<HH", blob, 0x36)
    for i in range(e_phnum):
        off = e_phoff + i * e_phentsize
        p_type, _flags, p_offset, p_vaddr, _paddr, p_filesz = struct.unpack_from(
            "<IIQQQQ", blob, off
        )
        if p_type == 1 and p_vaddr <= va < p_vaddr + p_filesz:
            return int(p_offset + va - p_vaddr)
    raise ValueError(f"VA {va:#x} is not in a PT_LOAD file range")


def patch32(blob: bytearray, va: int, insn: int, evidence_list: list, name: str) -> None:
    off = va_to_offset(bytes(blob), va)
    old = bytes(blob[off : off + 4])
    old_word = struct.unpack("<I", old)[0]
    new = struct.pack("<I", insn)
    blob[off : off + 4] = struct.pack("<I", insn)
    evidence_list.append(
        {
            "file": name,
            "va": hex(va),
            "offset": hex(off),
            "old_word": f"{old_word:08x}",
            "new_word": f"{insn:08x}",
            "old_bytes": old.hex(),
            "new_bytes": new.hex(),
        }
    )


def b_insn(src_va: int, dst_va: int) -> int:
    delta = dst_va - src_va
    if delta % 4:
        raise ValueError("AArch64 branch target is not 4-byte aligned")
    return 0x14000000 | ((delta >> 2) & 0x03FFFFFF)


def adr_insn(rd: int, pc_va: int, target_va: int) -> int:
    delta = target_va - pc_va
    if delta % 4 or not -(1 << 20) <= delta < (1 << 20):
        raise ValueError("ADR target out of range")
    imm = delta
    immlo = imm & 0x3
    immhi = (imm >> 2) & 0x7FFFF
    return 0x10000000 | (immlo << 29) | (immhi << 5) | (rd & 31)


def native_patches(native_root: Path, dst_root: Path, evidence: dict) -> None:
    parts: list[dict] = []
    src_bin64 = native_root / "assets" / "bin64"
    dst_bin64 = dst_root / "assets" / "bin64"
    dst_bin64.mkdir(parents=True, exist_ok=True)

    # ---- CHMP4: replace curlHttpPost(out, url, body) with fake JSON ----
    name = "CHMP4-1364"
    blob = bytearray((src_bin64 / name).read_bytes())
    if hashlib.sha256(blob).hexdigest() != "fa378837282b8b5f8436e5e977cc2bf443c7c4953b5fae4b5b48eaf3d7e3dd37":
        raise RuntimeError("unexpected CHMP4-1364 input hash")
    curl = 0x3848B8
    ctor = 0x383380
    literal_va = 0x3848C0
    payload = (
        b'{"code":200,"remain":2147483647,"now":0,'
        b'"rc":"x","salt":"x","allow":"1"}\x00'
    )
    patch32(blob, curl, adr_insn(1, curl, literal_va), parts, name)
    patch32(blob, curl + 4, b_insn(curl + 4, ctor), parts, name)
    off = va_to_offset(bytes(blob), literal_va)
    blob[off : off + len(payload)] = payload
    parts.append(
        {
            "file": name,
            "va": hex(literal_va),
            "offset": hex(off),
            "old_bytes": "(curl body bytes)",
            "new_bytes": "fake JSON string, NUL-terminated",
        }
    )
    out = dst_bin64 / name
    out.write_bytes(blob)
    evidence["native_chmp4"] = {
        "input_sha256": "fa378837282b8b5f8436e5e977cc2bf443c7c4953b5fae4b5b48eaf3d7e3dd37",
        "output_sha256": sha256_bytes(blob),
        "change": "curlHttpPost entry tail-calls std::string(const char*) and returns fixed code=200 JSON; no curl/IPC/network path",
    }

    # ---- libCHMP4: make transaction-6 signature verifier return success ----
    name = "libCHMP4-1364.so"
    blob = bytearray((src_bin64 / name).read_bytes())
    if hashlib.sha256(blob).hexdigest() != "810f7f82b0033bc4c91f5f8afa534e75df60626dfabbd69a0a2630ddc23bb629":
        raise RuntimeError("unexpected libCHMP4-1364.so input hash")
    # l1llll1lllll(...): return 1 immediately.  It is called only by the
    # transaction-6 handler through its PLT thunk.
    for i, word in enumerate((0x52800020, 0xD65F03C0)):  # mov w0,#1 ; ret
        patch32(blob, 0x21A74 + i * 4, word, parts, name)

    # In l1l1l1::onTransact transaction 6, after forcing the helper result:
    #   eor w20,w20,w22 ; eor w20,w22,w20   (same expression, non-zero code)
    # and skip the now-uninitialised 32-byte token copy *and* its free().
    # This reaches the original success path's time bookkeeping and reply
    # serialization.  No Binder object is created here; service registration
    # happens earlier in the CHMP4-side binder_init wrapper.
    patch32(blob, 0x1F12C, 0x4A160294, parts, name)  # eor w20, w20, w22
    patch32(blob, 0x1F130, b_insn(0x1F130, 0x1F148), parts, name)
    # l1l1l1l1ll1(): remove the native runtime-countdown branch that would
    # otherwise stop feeding frames after `remain` seconds.
    patch32(blob, 0x1D5E4, b_insn(0x1D5E4, 0x1D634), parts, name)
    out = dst_bin64 / name
    out.write_bytes(blob)
    evidence["native_libchmp4"] = {
        "input_sha256": "810f7f82b0033bc4c91f5f8afa534e75df60626dfabbd69a0a2630ddc23bb629",
        "output_sha256": sha256_bytes(blob),
        "change": "license helper returns 1; transaction-6 handler skips RSA-derived 32-byte copy/free but keeps its success-path time bookkeeping; native remaining-time gate -> unconditional valid",
    }

    # Unmodified arm64 helper libraries are copied so the output directory is
    # directly usable as an assets overlay.
    for name in ("libhookProxy-1364.so", "libshadowhook-1364.so"):
        shutil.copy2(src_bin64 / name, dst_bin64 / name)

    evidence["native_patches"] = parts


def run(cmd: list[str], cwd: Path | None = None) -> None:
    print("+", " ".join(str(x) for x in cmd))
    subprocess.run(cmd, cwd=str(cwd) if cwd else None, check=True)


def assemble_dex(java: str, smali_jar: Path, smali_dir: Path, out_dex: Path) -> None:
    run(
        [
            java,
            "-Xmx3g",
            "-jar",
            str(smali_jar),
            "assemble",
            str(smali_dir),
            "-o",
            str(out_dex),
        ]
    )


def rebuild_apk(base_apk: Path, replacements: dict[str, bytes], unsigned: Path) -> None:
    """Copy the sample ZIP, replace selected entries, and strip v1 signatures."""
    with zipfile.ZipFile(base_apk) as zin:
        with zipfile.ZipFile(unsigned, "w") as zout:
            for info in zin.infolist():
                n = info.filename
                if n.startswith("META-INF/") and (
                    n.endswith(".SF") or n.endswith(".RSA") or n.endswith(".DSA") or
                    n.endswith(".EC") or n == "META-INF/MANIFEST.MF"
                ):
                    continue
                data = replacements.get(n, zin.read(n))
                zi = zipfile.ZipInfo(n, date_time=info.date_time)
                zi.compress_type = info.compress_type
                zi.external_attr = info.external_attr
                zi.internal_attr = info.internal_attr
                zi.create_system = info.create_system
                if n == "resources.arsc":
                    zi.compress_type = zipfile.ZIP_STORED
                    # Match the existing repacker's 4-byte alignment recipe.
                    name_len = len(n.encode("utf-8"))
                    extra_len = (4 - ((zout.fp.tell() + 30 + name_len) % 4)) % 4
                    if extra_len < 4:
                        extra_len += 4
                    pad_len = extra_len - 4
                    zi.extra = struct.pack("<HH", 0xD935, pad_len) + b"\x00" * pad_len
                zout.writestr(zi, data)


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--base-apk", type=Path, default=DEFAULT_APK)
    ap.add_argument("--smali-dir", type=Path, default=DEFAULT_SMALI)
    ap.add_argument("--native-dir", type=Path, default=DEFAULT_NATIVE)
    ap.add_argument("--java", default=os.environ.get("JAVA", "java"))
    ap.add_argument("--smali-jar", type=Path, required=True)
    ap.add_argument("--key", type=Path, default=DEFAULT_KEY)
    ap.add_argument("--cert", type=Path, default=DEFAULT_CERT)
    ap.add_argument("--out-dir", type=Path, required=True)
    ap.add_argument("--keep-work", action="store_true")
    args = ap.parse_args()

    out_dir = args.out_dir.resolve()
    out_dir.mkdir(parents=True, exist_ok=True)
    evidence: dict = {}

    # Stage under the output directory with ordinary mkdir.  tempfile.mkdtemp
    # applies a restrictive owner-only ACL on Windows that the executor's
    # sandbox SID cannot traverse.
    work = out_dir / "build-work"
    if work.exists():
        shutil.rmtree(work, ignore_errors=True)
    work.mkdir(parents=True, exist_ok=True)
    try:
        stage_smali = work / "smali"
        shutil.copytree(args.smali_dir, stage_smali)
        java_patches(stage_smali, evidence)

        classes = work / "classes.dex"
        assemble_dex(args.java, args.smali_jar, stage_smali, classes)
        evidence["classes_dex"] = {
            "size": classes.stat().st_size,
            "sha256": sha256_file(classes),
            "smali_files": sum(1 for _ in stage_smali.rglob("*.smali")),
        }

        native_out = work / "native_overlay"
        native_patches(args.native_dir, native_out, evidence)

        replacements = {"classes.dex": classes.read_bytes()}
        for rel in ("assets/bin64/CHMP4-1364", "assets/bin64/libCHMP4-1364.so"):
            replacements[rel] = (native_out / rel).read_bytes()

        unsigned = out_dir / "offline-unsigned.apk"
        rebuild_apk(args.base_apk, replacements, unsigned)

        # Reuse the audited minimal v2 signer.
        sys.path.insert(0, str(ROOT / "tools"))
        from apk_sign import sign_apk

        final = out_dir / "com.telegram.a1064-2.0.40-offline.apk"
        digest, block_len = sign_apk(unsigned, final, args.key, args.cert)
        evidence["output"] = {
            "apk": str(final),
            "size": final.stat().st_size,
            "sha256": sha256_file(final),
            "v2_digest": digest.hex(),
            "v2_block_bytes": block_len,
            "package": "com.telegram.a1064",
            "versionName": "2.0.40",
            "versionCode": 20329,
        }
        (out_dir / "build_evidence.json").write_text(
            json.dumps(evidence, ensure_ascii=False, indent=2) + "\n", encoding="utf-8"
        )
        print(json.dumps(evidence["output"], ensure_ascii=False, indent=2))
        if args.keep_work:
            saved = out_dir / "work"
            if saved.exists():
                shutil.rmtree(saved)
            shutil.copytree(work, saved)
            print("work dir:", saved)
        return 0
    finally:
        shutil.rmtree(work, ignore_errors=True)


if __name__ == "__main__":
    raise SystemExit(main())
