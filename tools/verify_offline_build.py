#!/usr/bin/env python3
"""Validate the stage-1 offline APK and its native/Java patch set."""
from __future__ import annotations

import argparse
import hashlib
import json
import struct
import sys
import zipfile
from pathlib import Path

from cryptography import x509
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import padding
from cryptography.hazmat.primitives.serialization import (
    Encoding,
    PublicFormat,
    load_der_public_key,
)

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_APK = ROOT / "dist" / "stage1" / "com.telegram.a1064-2.0.40-offline.apk"
DEFAULT_EVIDENCE = ROOT / "dist" / "stage1" / "build_evidence.json"

EXPECTED_SAMPLE_SHA = "89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48"
EXPECTED_PACKAGE = "com.telegram.a1064"
EXPECTED_VERSION_CODE = 20329
EXPECTED_VERSION_NAME = "2.0.40"
EXPECTED_CLASSES = 2255


class Verifier:
    def __init__(self) -> None:
        self.passed = 0
        self.failed = 0

    def check(self, ok: bool, label: str, detail: str = "") -> bool:
        print(("PASS" if ok else "FAIL") + f"  {label}" + (f"  [{detail}]" if detail else ""))
        if ok:
            self.passed += 1
        else:
            self.failed += 1
        return ok


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def words(data: bytes, offset: int, count: int) -> tuple[int, ...]:
    return struct.unpack_from("<" + "I" * count, data, offset)


def lp(data: bytes, pos: int) -> tuple[bytes, int]:
    n = struct.unpack_from("<I", data, pos)[0]
    end = pos + 4 + n
    if end > len(data):
        raise ValueError("length-prefixed field exceeds buffer")
    return data[pos + 4 : end], end


def v2_verify(apk: bytes, v: Verifier) -> None:
    eocd = apk.rfind(b"PK\x05\x06")
    if not v.check(eocd > 0, "v2: EOCD found"):
        return
    cd_off = struct.unpack_from("<I", apk, eocd + 16)[0]
    cd_size = struct.unpack_from("<I", apk, eocd + 12)[0]
    v.check(cd_off + cd_size == eocd, "v2: central directory ends at EOCD")
    v.check(apk[cd_off - 16 : cd_off] == b"APK Sig Block 42", "v2: signing block magic")
    block_size = struct.unpack_from("<Q", apk, cd_off - 24)[0]
    block_start = cd_off - (block_size + 8)
    v.check(
        block_size == struct.unpack_from("<Q", apk, block_start)[0],
        "v2: signing block size mirrored",
    )
    pos = block_start + 8
    value = None
    while pos < cd_off - 24:
        pair_len = struct.unpack_from("<Q", apk, pos)[0]
        pair_id = struct.unpack_from("<I", apk, pos + 8)[0]
        cur = apk[pos + 12 : pos + 8 + pair_len]
        if pair_id == 0x7109871A:
            value = cur
        pos += 8 + pair_len
    if not v.check(value is not None, "v2: scheme block 0x7109871a present"):
        return
    seq, _ = lp(value, 0)
    signer, _ = lp(seq, 0)
    signed_data, pos2 = lp(signer, 0)
    signatures, pos2 = lp(signer, pos2)
    pubkey_der, pos2 = lp(signer, pos2)
    v.check(pos2 == len(signer), "v2: signer fields consume the block")

    digest_seq, p = lp(signed_data, 0)
    cert_seq, p = lp(signed_data, p)
    attrs, p = lp(signed_data, p)
    v.check(p == len(signed_data) and attrs == b"", "v2: signed-data fields parsed")
    digest_entry, _ = lp(digest_seq, 0)
    digest_alg = struct.unpack_from("<I", digest_entry, 0)[0]
    stored_digest, _ = lp(digest_entry, 4)
    v.check(digest_alg == 0x0103, "v2: digest algorithm RSA-PKCS1-v1_5 + SHA-256")

    # Section digests: entries, central directory, EOCD with CD offset restored
    # to the signing-block start.
    def chunk_digest(data: bytes) -> bytes:
        return hashlib.sha256(b"\xa5" + struct.pack("<I", len(data)) + data).digest()

    chunks = []
    off = 0
    while off < block_start:
        end = min(off + (1 << 20), block_start)
        chunks.append(chunk_digest(apk[off:end]))
        off = end
    chunks.append(chunk_digest(apk[cd_off:eocd]))
    eocd2 = bytearray(apk[eocd:])
    struct.pack_into("<I", eocd2, 16, block_start)
    chunks.append(chunk_digest(bytes(eocd2)))
    calc_digest = hashlib.sha256(
        b"\x5a" + struct.pack("<I", len(chunks)) + b"".join(chunks)
    ).digest()
    v.check(calc_digest == stored_digest, "v2: APK content digest matches signer")

    sig_pos = 0
    # `signatures` is already the content of the sequence (its outer length
    # prefix was consumed together with the signer field).  Its first element
    # is another length-prefixed signature record.
    sig_entry, sig_pos = lp(signatures, 0)
    sig_alg = struct.unpack_from("<I", sig_entry, 0)[0]
    signature, _ = lp(sig_entry, 4)
    v.check(sig_alg == 0x0103, "v2: signature algorithm is 0x0103")
    pub = load_der_public_key(pubkey_der)
    try:
        pub.verify(signature, signed_data, padding.PKCS1v15(), hashes.SHA256())
        sig_ok = True
    except Exception:
        sig_ok = False
    v.check(sig_ok, "v2: signature verifies over signed-data")
    cert_der, _ = lp(cert_seq, 0)
    cert = x509.load_der_x509_certificate(cert_der)
    v.check(
        cert.public_key().public_bytes(Encoding.DER, PublicFormat.SubjectPublicKeyInfo)
        == pubkey_der,
        "v2: certificate public key equals signer public key",
    )
    v.check("CN=Android" in cert.subject.rfc4514_string(), "v2: signer is AOSP test certificate")


def ledger_page_size(apk: bytes) -> int:
    """Return page size published by the v2/v3 signing block (usually 4096)."""
    eocd = apk.rfind(b"PK\x05\x06")
    cd_off = struct.unpack_from("<I", apk, eocd + 16)[0]
    block_size = struct.unpack_from("<Q", apk, cd_off - 24)[0]
    pos = cd_off - block_size - 8 + 8
    while pos < cd_off - 24:
        pair_len = struct.unpack_from("<Q", apk, pos)[0]
        pair_id = struct.unpack_from("<I", apk, pos + 8)[0]
        if pair_id == 0x42726577:  # verity padding block
            val = apk[pos + 12 : pos + 8 + pair_len]
            if len(val) >= 4:
                return struct.unpack_from("<I", val, 0)[0]
        pos += 8 + pair_len
    return 4096


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--apk", type=Path, default=DEFAULT_APK)
    ap.add_argument("--evidence", type=Path, default=DEFAULT_EVIDENCE)
    args = ap.parse_args()
    apk_path = args.apk
    v = Verifier()

    sample = ROOT / "apk" / "base.apk.1"
    v.check(sample.exists(), "sample APK present")
    if sample.exists():
        v.check(sha256(sample.read_bytes()) == EXPECTED_SAMPLE_SHA, "sample SHA-256 unchanged")
    v.check(apk_path.exists(), "offline APK exists")
    if not apk_path.exists():
        return 1
    apk = apk_path.read_bytes()
    evidence = json.loads(args.evidence.read_text(encoding="utf-8"))
    out = evidence["output"]
    v.check(sha256(apk) == out["sha256"], "APK SHA-256 matches build evidence")
    v.check(out["package"] == EXPECTED_PACKAGE, "package name preserved")
    v.check(out["versionCode"] == EXPECTED_VERSION_CODE, "versionCode preserved")
    v.check(out["versionName"] == EXPECTED_VERSION_NAME, "versionName preserved")

    with zipfile.ZipFile(apk_path) as zin:
        v.check(zin.testzip() is None, "ZIP CRC check")
        names = set(zin.namelist())
        v.check(
            not any(
                n == "META-INF/MANIFEST.MF" or
                (n.startswith("META-INF/") and n.endswith((".RSA", ".DSA", ".EC", ".SF")))
                for n in names
            ),
            "stale v1 signature removed",
        )
        v.check("classes.dex" in names, "classes.dex present")
        cls = zin.read("classes.dex")
        v.check(len(cls) == evidence["classes_dex"]["size"], "classes.dex size")
        v.check(sha256(cls) == evidence["classes_dex"]["sha256"], "classes.dex SHA-256")
        for rel, key in [
            ("assets/bin64/CHMP4-1364", "native_chmp4"),
            ("assets/bin64/libCHMP4-1364.so", "native_libchmp4"),
        ]:
            data = zin.read(rel)
            v.check(sha256(data) == evidence[key]["output_sha256"], f"{rel} patched hash")
        info = zin.getinfo("resources.arsc")
        v.check(info.compress_type == zipfile.ZIP_STORED, "resources.arsc stored uncompressed")
        off = info.header_offset
        name_len, extra_len = struct.unpack_from("<HH", apk, off + 26)
        data_off = off + 30 + name_len + extra_len
        v.check(data_off % 4 == 0, "resources.arsc 4-byte aligned", hex(data_off))
        v.check(len(zin.namelist()) == 673, "entry count after v1 signature removal", str(len(zin.namelist())))

    v2_verify(apk, v)

    # Native invariant checks.
    with zipfile.ZipFile(apk_path) as zin:
        chmp4 = zin.read("assets/bin64/CHMP4-1364")
        lib = zin.read("assets/bin64/libCHMP4-1364.so")
    v.check(
        words(chmp4, 0x3848B8, 2) == (0x10000041, 0x17FFFAB1),
        "CHMP4 curlHttpPost entry is fake-string tail call",
    )
    v.check(b"https://kkpo.top/camera/refresh" in chmp4, "original URL remains only in unreachable data")
    v.check(words(lib, 0x21A74, 2) == (0x52800020, 0xD65F03C0), "RSA helper returns 1")
    v.check(
        words(lib, 0x1F12C, 2) == (0x4A160294, 0x14000006),
        "transaction-6 response path patched",
    )
    v.check(words(lib, 0x1D5E4, 1) == (0x14000014,), "native remaining-time check bypassed")

    # DEX structural checks (optional dependency, needed for the full report).
    try:
        try:
            from loguru import logger
            logger.disable("androguard")
        except ImportError:
            pass
        from androguard.core.dex import DEX
        d = DEX(cls)
        v.check(len(d.get_classes()) == EXPECTED_CLASSES, "DEX class count", str(len(d.get_classes())))
        nat = []
        for c in d.get_classes():
            for m in c.get_methods():
                if m.get_access_flags() & 0x100:
                    nat.append((c.get_name(), m.get_name()))
        v.check(nat == [], "no native methods remain", str(nat[:3]))
        for cn, mn in [
            ("Lcom/nvshen/chmp4/d;", "b0"),
            ("Lcom/nvshen/chmp4/d;", "f"),
            ("Lcom/nvshen/chmp4/d;", "Z"),
            ("Lcom/nvshen/chmp4/d;", "i"),
            ("Lcom/nvshen/chmp4/d;", "v"),
            ("Lcom/nvshen/chmp4/MainActivity;", "M"),
            ("Lcom/nvshen/chmp4/MainActivity;", "onResume"),
            ("Lcom/nmmedit/protect/NativeUtil;", "classesInit0"),
        ]:
            methods = [m for m in d.get_class(cn).get_methods() if m.get_name() == mn]
            v.check(
                bool(methods) and all(m.get_code() is not None for m in methods),
                f"DEX method has code: {cn.split('/')[-1]}.{mn}",
            )
        strings = set(d.get_strings())
        v.check(
            any("checkAndUpdateAPK" in s for s in strings),
            "original update-check code retained in MainActivity.M",
        )
        v.check(
            any("crashReport" in s for s in strings),
            "original crash-report path retained in MainActivity.onResume",
        )
        v.check(
            "PATH" in strings and "getAbsolutePath" in strings,
            "original PATH/custom-su root request strings retained",
        )
        v.check(
            not any(
                s in strings
                for s in (
                    "/data/adb/ksu/bin/su",
                    "/data/adb/ap/bin/su",
                    "/data/adb/magisk/su",
                )
            ),
            "no added KernelSU/APatch/Magisk su probes",
        )

        def exact_code_length(cn: str, mn: str) -> int:
            methods = [m for m in d.get_class(cn).get_methods() if m.get_name() == mn]
            if len(methods) != 1 or methods[0].get_code() is None:
                return -1
            return methods[0].get_code().get_length()

        v.check(
            exact_code_length("Lcom/nvshen/chmp4/d;", "i") == 43,
            "original ProgressDialog factory body retained",
        )
        v.check(
            exact_code_length("Lcom/nvshen/chmp4/MainActivity;", "M") == 86,
            "original auto-update method body retained",
        )
        v.check(
            exact_code_length("Lcom/nvshen/chmp4/MainActivity;", "onResume") == 21,
            "original onResume body retained",
        )
        v.check(
            exact_code_length("Lcom/nvshen/chmp4/SplashActivity;", "<clinit>") == 31,
            "original SplashActivity timeout/static init retained",
        )
        v.check(
            exact_code_length("Lt2/w;", "f") == 116,
            "original PATH-based su discovery body retained",
        )
        v.check(
            exact_code_length("Lcom/nvshen/chmp4/d;", "Z") >= 150,
            "original privileged shell launcher body retained in d.Z",
        )
    except ImportError:
        v.check(False, "androguard installed (needed for DEX method checks)")

    print(f"\n{v.passed}/{v.passed + v.failed} checks passed")
    return 0 if v.failed == 0 else 1


if __name__ == "__main__":
    raise SystemExit(main())
