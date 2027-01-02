# 构建、签名与复核

> **历史文档**：以下步骤针对 `dist/stage1/` 的旧 Smali 重打包脚本。当前源码工程使用 Gradle 与 GitHub Actions 构建，步骤见仓库根目录 [README.md](../README.md)。

## 1. 依赖

- Python 3.10+（本机验证用 Python 3.13）
- Java 8+（本机用 Temurin JRE 17；`smali` 2.5.2 即可）
- Python 包：`cryptography`（签名/验签）、`androguard`（DEX 结构检查）
- 仓库已带：
  - `tools/vendor/smali-2.5.2.jar`
  - `keys/testkey.pk8`、`keys/testkey.x509.pem`
  - 还原后的 `decompiled/smali/` 与原始 `apk/base.apk.1`
  - 原始 arm64 native 资产 `native/apk_assets/assets/bin64/`

不需要 Android SDK、Gradle 或联网下载依赖。

```bash
python -m pip install cryptography androguard
```

## 2. 重建 APK

在仓库根目录执行：

```bash
python tools/build_offline_apk.py \
  --smali-jar tools/vendor/smali-2.5.2.jar \
  --out-dir dist/stage1
```

Windows 指定 JRE：

```powershell
python tools\build_offline_apk.py `
  --smali-jar tools\vendor\smali-2.5.2.jar `
  --java "C:\path\to\jre\bin\java.exe" `
  --out-dir dist\stage1
```

脚本步骤：

1. 复制 `decompiled/smali` 到输出目录下的 `build-work/smali`；
2. 只替换 `NativeUtil` 与 `com/nvshen/chmp4/d.smali` 中的最小方法块（`NativeUtil.<clinit>`、`classesInit0`、`d.b0`、`d.f`、`d.Z`）；
3. 用 `smali-2.5.2` 组装 `classes.dex`；
4. 从 `native/apk_assets/` 读取原始 `bin64`，写入 `CHMP4-1364` 与 `libCHMP4-1364.so` 的补丁；
5. 重新组装 APK ZIP：替换 `classes.dex` 与 2 个 arm64 文件，移除旧 v1 签名；
6. 用输入样本相同的 AOSP testkey 做 APK Signature Scheme v2 签名；
7. 写 `dist/stage1/build_evidence.json`。

**脚本不修改 `MainActivity`、`SplashActivity`、`t2.w`、`d.i`、`d.v`、布局、图标或资源。**

输出：

```text
dist/stage1/com.telegram.a1064-2.0.40-offline.apk   ← 可安装文件
dist/stage1/offline-unsigned.apk                    ← 签名前中间产物
dist/stage1/build_evidence.json
```

新增 `--keep-work` 可保留 `dist/stage1/work/`：补丁后的 Smali、`classes.dex` 与 native overlay，便于复查。

### 关于文件哈希

`smali 2.5.2` 对同一份源码多次组装时，DEX 的调试信息/布局可能出现字节级差异（功能等价），所以 APK 不是 bit-for-bit reproducible。  
**以当前提交的 `dist/stage1/build_evidence.json` 与 APK 为准**；校验脚本核对两者一致，而不是拿另一个旧构建的哈希做比较。

## 3. 自检

```bash
python tools/verify_offline_build.py
```

当前结果：**55/55 checks passed**。

检查项：

- 输入样本 `apk/base.apk.1` 存在且 SHA-256 未变；
- 输出 APK 的 SHA-256、包名 `com.telegram.a1064`、versionName `2.0.40`、versionCode `20329`；
- ZIP CRC、673 个条目（旧 v1 三件套已移除）；
- `resources.arsc` 未压缩且 4 字节对齐；
- APK Signature Scheme v2：
  - signing block 与 `0x7109871a` 签名块解析；
  - RSA-PKCS1-v1_5 + SHA-256 签名验证；
  - 分块内容 digest 与签名内 digest 一致；
  - signer/证书公钥一致，证书为 AOSP testkey（`CN=Android`）；
- DEX 2,255 个类、无 native 方法；
- `d.b0/f/Z/i/v`、`MainActivity.M/onResume`、`NativeUtil.classesInit0` 均有 Dalvik code；
- 原生补丁字与 `build_evidence.json` 一致：
  - `CHMP4-1364` `0x3848b8` 固定 JSON 尾调用；
  - `libCHMP4-1364.so` `0x21a74` helper 返回 1；
  - transaction 6 跳过 token 复制（`0x1f12c`）；
  - 原生倒计时分支放行（`0x1d5e4`）；
- **原版行为保留检查**：
  - DEX 中存在自动更新 `checkAndUpdateAPK` 字符串；
  - 存在 `crashReport` 调用字符串；
  - 存在原版 `PATH` / `getAbsolutePath` Root 请求字符串；
  - 不存在新增的 `/data/adb/ksu/bin/su`、`/data/adb/ap/bin/su`、`/data/adb/magisk/su` 探测路径；
  - `d.i`（ProgressDialog）、`MainActivity.M`（更新）、`onResume`（崩溃上报）、`SplashActivity.<clinit>`（原超时）、`t2.w.f`（原 PATH 探测）的指令长度与当前原版基线一致；
  - `d.Z` 仍保留完整 shell 启动体（代码长度 `>= 150` 条指令）。

## 4. 安装到真机（设备连接后执行）

```bash
adb devices -l
adb install -r dist/stage1/com.telegram.a1064-2.0.40-offline.apk
```

签名证书与原始包相同，正常情况下可直接覆盖安装；若设备上已有别的 key 重签版本，系统会要求先卸载，届时备份数据再处理。

启动：

```bash
adb shell am start -n com.telegram.a1064/com.nvshen.chmp4.SplashActivity
```

观测命令：

```bash
adb logcat -c
adb logcat -v time | grep -Ei "mp4Camera|BadToken|AndroidRuntime|CHMP4|HOOK|checkAndUpdateAPK|crashReport"
```

阶段一验收要点：

1. 原版 UI、图标、布局与交互出现，不是极简重写界面；
2. 原版 Root 请求与 su 路径输入行为出现（超时、`PATH` 探测均为原版）；
3. 不因 `/camera/device` 或 `/camera/useTimeCode` 阻断启动；
4. 设置页输入任意满足长度检查的卡密可激活，显示状态来自本地 `expiredTime`；
5. `d.Z()` 启动 `chmp4.sh initchmp4`，再启动 `CHMP4 play`；
6. `CHMP4 play` 不请求 `/camera/refresh`；
7. 注入成功后，`cameraserver` maps 中出现 `libCHMP4`/`libhookProxy`，相机输出被替换；
8. 记录原版 `ProgressDialog`、自动更新与 `crashReport` 的实际表现，不在阶段一擅自改动；
9. 保存 logcat、maps、截图与当前 APK 哈希。

## 5. 本轮验证边界

- 构建/签名/静态检查：`55/55` 通过；
- **真机安装、Root 注入和相机替换未在本轮执行**：ADB 当前无设备；
  - `adb devices -l` 为空；
  - Windows PnP 只看到 `Redmi K60` 的 WPD/MTP 接口（`USB\VID_2717&PID_FF40`）；
  - 无线调试 mDNS 无服务；
- 32 位原生库未改，详见 [LICENSE_REMOVAL.md](LICENSE_REMOVAL.md) §7；
- 阶段二（卡密/心跳服务器、更新、反检测/伪装等）未开始，见 [ROADMAP.md](ROADMAP.md)。
