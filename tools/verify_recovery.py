#!/usr/bin/env python3
"""Verify the recovered DEX, smali, native assets, runtime copies and script.

Run from anywhere:  python tools/verify_recovery.py
Requires: androguard (only for the DEX structural checks).
"""
from __future__ import annotations

import hashlib
import json
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SAMPLE_SHA = "89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48"
DEX_SHA = "39159cc8400fcac16dafb3ecb072a60b1336cf55667ccdac09ff0723e4775c25"
SCRIPT_SHA = "440fdf3fc7db493184186e22b24870542de41a1c12721003828855f88a1f384d"
EXPECTED_RUNTIME = {
    "sh": ("assets/sh", "8c2cd5ee5323c8ef26ac1f4a91b9ee930a09c98bfacef829e6afe2615e2cfd6b"),
    "chmp4.sh": ("assets/chmp4.sh", "fb7646c5cf75492d761e8d14f0aa68b8c53418e4ce4f17d540fa65e3c742ceef"),
    "CHMP4": ("assets/bin64/CHMP4-1364", "fa378837282b8b5f8436e5e977cc2bf443c7c4953b5fae4b5b48eaf3d7e3dd37"),
    "libCHMP4.so": ("assets/bin64/libCHMP4-1364.so", "810f7f82b0033bc4c91f5f8afa534e75df60626dfabbd69a0a2630ddc23bb629"),
    "libhookProxy.so": ("assets/bin64/libhookProxy-1364.so", "3c50b98f22cd0a0cf8d2e18e3a16d20ef8ebfcd176828f89a3953d4e4fee60f3"),
    "libshadowhook.so": ("assets/bin64/libshadowhook-1364.so", "4dbdc52caaba7f7cca7ff15a34c5871df68b13bff0942a9d1f6a7abd5fb6cda0"),
}


def sha256(path: Path) -> str:
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def main() -> int:
    errors, checks = [], []

    def check(cond, label, detail=""):
        if cond:
            checks.append((True, label, detail))
        else:
            checks.append((False, label, detail))
            errors.append(f"{label}: {detail}")

    sample = ROOT / "apk" / "base.apk.1"
    check(sample.exists() and sha256(sample) == SAMPLE_SHA, "sample SHA-256", sha256(sample) if sample.exists() else "missing")

    def read_tsv(rel):
        lines = (ROOT / rel).read_text(encoding="utf-8").splitlines()
        return lines[0].split("\t"), [dict(zip(lines[0].split("\t"), line.split("\t"))) for line in lines[1:] if line]

    header, entries = read_tsv("manifest/apk_entries.tsv")
    with zipfile.ZipFile(sample) as z:
        check(z.testzip() is None, "APK zip integrity", "testzip=None")
        check(len(z.infolist()) == 676 == len(entries), "APK entry count", f"{len(z.infolist())} entries")
        unpack_files = [p for p in (ROOT / "apk" / "full_unpack").rglob("*") if p.is_file()]
        case_files = [p for p in (ROOT / "apk" / "case_collisions").rglob("*") if p.is_file()]
        check(len(unpack_files) == 651, "full_unpack file count", str(len(unpack_files)))
        check(len(case_files) == 25, "case_collisions file count", str(len(case_files)))
        names = {i.filename for i in z.infolist() if not i.is_dir()}
        unpack_names = {p.relative_to(ROOT / "apk" / "full_unpack").as_posix() for p in unpack_files}
        case_names = {p.relative_to(ROOT / "apk" / "case_collisions").as_posix() for p in case_files}
        check(names == unpack_names | case_names, "full_unpack + case_collisions match APK entries",
              f"full={len(unpack_names)} case_collisions={len(case_names)}")
        mismatched = 0
        for info in z.infolist():
            p = ROOT / "apk" / "full_unpack" / info.filename
            if info.filename not in unpack_names:
                p = ROOT / "apk" / "case_collisions" / info.filename
            if not p.exists() or p.read_bytes() != z.read(info.filename):
                mismatched += 1
        check(mismatched == 0, "all 676 unpacked entries are byte-identical", f"mismatched={mismatched}")
        runtime = json.loads((ROOT / "manifest" / "chain_evidence.json").read_text(encoding="utf-8"))
        for name, (asset_rel, digest) in EXPECTED_RUNTIME.items():
            p = ROOT / "dynamic" / "runtime_arm64" / name
            same = p.exists() and p.read_bytes() == z.read(asset_rel) and sha256(p) == digest
            check(same, f"runtime {name} == {asset_rel}", digest)

    # DEX structural checks
    try:
        from androguard.core.dex import DEX
    except Exception as exc:
        print("FATAL: androguard is required for DEX checks:", exc)
        return 2
    dex_path = ROOT / "decompiled" / "nmmp" / "classes_restored.dex"
    check(sha256(dex_path) == DEX_SHA, "restored DEX SHA-256", DEX_SHA)
    dex = DEX(dex_path.read_bytes())
    classes = list(dex.get_classes())
    check(len(classes) == 2255, "restored DEX class count", str(len(classes)))
    nm = json.loads((ROOT / "decompiled" / "nmmp" / "native_methods.json").read_text(encoding="utf-8"))
    check(len(nm) == 146, "NMMP native-method bindings", str(len(nm)))
    summary = json.loads((ROOT / "decompiled" / "nmmp" / "recovery_summary.json").read_text(encoding="utf-8"))
    check(summary.get("patched") == 146 and summary.get("verified_bodies") == 146,
          "unmmp recovery summary", f"patched={summary.get('patched')} verified={summary.get('verified_bodies')}")
    method_map = {}
    for c in classes:
        for m in c.get_methods():
            method_map.setdefault((c.get_name(), m.get_name(), m.get_descriptor().replace(" ", "")), []).append(m)
    missing = []
    for row in nm:
        key = ("L" + row["class"] + ";", row["name"], row["sig"].replace(" ", ""))
        ms = method_map.get(key, [])
        if not ms or any(m.get_code() is None for m in ms):
            missing.append(key)
    check(not missing, "all 146 restored methods have Dalvik code", f"missing={len(missing)}")
    remaining_native = []
    for c in classes:
        for m in c.get_methods():
            if m.get_access_flags() & 0x100:
                remaining_native.append((c.get_name(), m.get_name(), m.get_descriptor()))
    check(remaining_native == [("Lcom/nmmedit/protect/NativeUtil;", "classesInit0", "(I)V")],
          "remaining native methods (only NativeUtil.classesInit0)", str(remaining_native))
    smali_dir = ROOT / "decompiled" / "smali"
    smali_files = list(smali_dir.rglob("*.smali"))
    check(len(smali_files) == 2255, "smali file count", str(len(smali_files)))
    missing_smali = [c.get_name() for c in classes
                     if not (smali_dir / (c.get_name()[1:-1] + ".smali")).exists()]
    check(not missing_smali, "every DEX class has smali", f"missing={len(missing_smali)}")
    jadx_java = list((ROOT / "decompiled" / "jadx").rglob("*.java"))
    check(len(jadx_java) >= 1200, "JADX Java source files", str(len(jadx_java)))

    # Native inventory
    _, elf_rows = read_tsv("native/elf_inventory.tsv")
    check(len(elf_rows) == 13, "native ELF asset count", str(len(elf_rows)))
    for row in elf_rows:
        p = ROOT / "native" / "apk_assets" / row["path"]
        ok = p.exists() and p.read_bytes()[:4] == b"\x7fELF" and sha256(p) == row["sha256"]
        check(ok, f"ELF {row['path']}", row["sha256"][:16])
    for row in elf_rows:
        if row["path"].startswith("lib/"):
            check("libnmmvm.so" in row["needed"] or "libdl.so" in row["needed"], f"dynamic section {row['path']}", row["needed"][:60])

    # Script
    script = ROOT / "dynamic" / "runtime_arm64" / "decoded_chmp4.sh"
    sharp = sha256(script)
    text = script.read_text(encoding="utf-8", errors="replace")
    check(sharp == SCRIPT_SHA and len(script.read_bytes()) == 6686, "decoded chmp4.sh", sharp)
    for needle in ["getDeviceInfo()", "fixedPolicy()", "initchmp4()", "daemonchmp4()",
                   "libhookProxy.so", "inject -so", "$bin play", "https://mp4vcam.xyz/camera/test"]:
        check(needle in text, f"script marker {needle}", "")
    check((ROOT / "dynamic" / "runtime_arm64" / "chmp4.sh").stat().st_size == 13376,
          "encrypted chmp4.sh size", "13376")

    # Evidence / docs presence
    for rel in ["README.md", "docs/APK_ANALYSIS_REPORT.md", "docs/RECOVERY_VERIFICATION.md",
                "docs/NATIVE_CALL_CHAIN.md", "tools/decode_chmp4_emu.py"]:
        check((ROOT / rel).exists(), f"present {rel}", "")

    for ok, label, detail in checks:
        print(("PASS" if ok else "FAIL") + f"  {label}" + (f"  [{detail}]" if detail else ""))
    print(f"\n{sum(1 for x in checks if x[0])}/{len(checks)} checks passed")
    if errors:
        print("FAILURES:")
        for e in errors:
            print(" -", e)
        return 1
    print("ALL CHECKS PASSED")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
