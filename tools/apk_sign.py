#!/usr/bin/env python3
"""Minimal APK Signature Scheme v2 signer using RSA PKCS#1 v1.5 / SHA-256."""
from __future__ import annotations

import hashlib
import struct
from pathlib import Path

from cryptography import x509
from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import padding


def _lp(data: bytes) -> bytes:
    return struct.pack("<I", len(data)) + data


def _lp_concat(items: list[bytes]) -> bytes:
    return _lp(b"".join(_lp(x) for x in items))


def find_eocd(apk: bytes) -> int:
    pos = apk.rfind(b"PK\x05\x06", max(0, len(apk) - 0xFFFF - 22))
    if pos < 0:
        raise ValueError("EOCD not found")
    return pos


def _chunk_digest(data: bytes) -> bytes:
    return hashlib.sha256(b"\xa5" + struct.pack("<I", len(data)) + data).digest()


def _v2_digest(apk: bytes, cd_start: int, eocd_off: int) -> bytes:
    parts = []
    pos = 0
    while pos < cd_start:
        end = min(pos + 1024 * 1024, cd_start)
        parts.append(_chunk_digest(apk[pos:end]))
        pos = end
    parts.append(_chunk_digest(apk[cd_start:eocd_off]))
    eocd = bytearray(apk[eocd_off:])
    struct.pack_into("<I", eocd, 16, cd_start)
    parts.append(_chunk_digest(bytes(eocd)))
    return hashlib.sha256(b"\x5a" + struct.pack("<I", len(parts)) + b"".join(parts)).digest()


def _signing_block(digest: bytes, key, cert) -> bytes:
    alg = 0x0103  # RSA PKCS#1 v1.5 with SHA-256
    digests = _lp_concat([struct.pack("<I", alg) + _lp(digest)])
    certificates = _lp_concat([cert.public_bytes(serialization.Encoding.DER)])
    signed_data = digests + certificates + _lp(b"")
    signature = key.sign(signed_data, padding.PKCS1v15(), hashes.SHA256())
    signatures = _lp_concat([struct.pack("<I", alg) + _lp(signature)])
    public_key = key.public_key().public_bytes(
        serialization.Encoding.DER, serialization.PublicFormat.SubjectPublicKeyInfo
    )
    signer = _lp(signed_data) + signatures + _lp(public_key)
    value = _lp_concat([signer])
    pairs = struct.pack("<QI", len(value) + 4, 0x7109871A) + value
    block_size = len(pairs) + 8 + 16
    return (
        struct.pack("<Q", block_size)
        + pairs
        + struct.pack("<Q", block_size)
        + b"APK Sig Block 42"
    )


def sign_apk(unsigned_apk: Path, out_apk: Path, key_path: Path, cert_path: Path):
    key = serialization.load_der_private_key(key_path.read_bytes(), password=None)
    cert = x509.load_pem_x509_certificate(cert_path.read_bytes())
    apk = bytearray(unsigned_apk.read_bytes())
    eocd_off = find_eocd(apk)
    cd_start = struct.unpack_from("<I", apk, eocd_off + 16)[0]
    cd_size = struct.unpack_from("<I", apk, eocd_off + 12)[0]
    if cd_start + cd_size != eocd_off:
        raise ValueError(
            f"unexpected ZIP layout cd={cd_start:#x}+{cd_size:#x} eocd={eocd_off:#x}"
        )
    digest = _v2_digest(apk, cd_start, eocd_off)
    block = _signing_block(digest, key, cert)
    out = bytearray(apk[:cd_start]) + block + bytearray(apk[cd_start:])
    struct.pack_into("<I", out, eocd_off + len(block) + 16, cd_start + len(block))
    out_apk.write_bytes(out)
    return digest, len(block)
