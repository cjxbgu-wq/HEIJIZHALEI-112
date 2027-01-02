# Prebuilt APKs

| File | Version | Purpose |
|---|---|---|
| `Chmp4Offline-release.apk` | 20330 / `2.0.40-offline-src` | Built from this repository's clean source by GitHub Actions run [53121828387](https://github.com/cjxbgu-wq/HEIJIZHALEI-112/actions/runs/53121828387). Minimal local-video UI, no network permission. |
| `com.telegram.a1064-2.0.40-offline-original-ui-rootfix.apk` | 20329 / `2.0.40` | Original UI/feature set with the no-license patches plus KSU/APatch/Magisk su-path detection and 60 s root-prompt timeout. Built from the `reverse-analysis` toolchain. |

Both are release-signed with the sample's AOSP testkey, package `com.telegram.a1064`, arm64-v8a only.  
Neither APK has completed a new real-device run in this session because `adb devices` was empty throughout.

`original-ui-rootfix.evidence.json` is the byte-level build evidence for the second APK (`50/50` static checks).
