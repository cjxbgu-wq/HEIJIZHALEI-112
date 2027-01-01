# 第一阶段构建与验证报告

## 1. 本轮环境

| 项目 | 值 |
|---|---|
| 日期（本机） | 2027-01-01 |
| 输入样本 | `apk/base.apk.1`，SHA-256 `89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48` |
| 包名 | `com.telegram.a1064` |
| versionName / versionCode | `2.0.40` / `20329` |
| 设备（前序已验证，当前不在线） | OnePlus PKR110，Android 16 / API 36，arm64-v8a |
| 构建工具 | Python 3.13.12、Temurin JRE 17、smali 2.5.2 |
| 安装包 | `dist/stage1/com.telegram.a1064-2.0.40-offline.apk` |

## 2. 产物与哈希

| 项目 | 值 |
|---|---|
| APK 大小 | 20,694,857 字节 |
| APK SHA-256 | `dcd783c105019576750a5d8304790172f157c357f961a0049da00c5c8aa08ee6` |
| v2 content digest | `6ab03b9688109eeb00ce5a803fd34de2bfbc0bd80b9ec1e1033a0c16ff2375fe` |
| classes.dex SHA-256 | `535a54985ceefb0560e4560993001129cbd98f9ca4a0619b31c3c3fc5c08bf56` |
| CHMP4-1364 输出 SHA-256 | `771fc7af190df6393c0648adbbebf933c61a2e5fccec893a1abcf1d00f961a84` |
| libCHMP4-1364.so 输出 SHA-256 | `f1fc5491ee318cceda4e2dd2aa0c0c4f08fdaa8b6b53943ebf374e9c512061df` |

## 3. 已完成的静态验证

`python tools/verify_offline_build.py` → **45/45 checks passed**。

覆盖：

- 样本哈希；原包未修改；
- ZIP 完整性；673 个条目；旧 v1 签名移除；`resources.arsc` 未压缩且 4 字节对齐；
- APK Signature Scheme v2：
  - `0x7109871a` block 解析；
  - signed-data 的 RSA-PKCS1-v1_5/SHA-256 签名验证通过；
  - 内容分块 digest 与签名内 digest 一致；
  - signer 公钥 == 证书公钥；证书为样本 AOSP testkey（`CN=Android`）；
- DEX：2,255 个类；无剩余 native 方法；`d.b0 / d.f / d.Z / d.i / d.v`、`MainActivity.M / onResume`、`NativeUtil.classesInit0` 均为有代码的 Dalvik 方法；
- Native：
  - `CHMP4-1364` `0x3848b8` 已改为固定 JSON 的尾调用；
  - `libCHMP4-1364.so` `0x21a74` helper 返回 1；
  - transaction 6 成功路径跳过 token 复制（`0x1f12c`）；
  - 原生倒计时分支已改为无条件允许（`0x1d5e4`）；
- APK 中包名、versionName、versionCode 与原版一致。

额外静态确认：

- Java 调用链中 `/camera/device`、`/camera/useTimeCode`、`/camera/refresh`（native）、`/camera/<pkg>.txt`、`crashReport` 均已从主要执行路径移除；
- `MainActivity.onResume` 不再含 `crashReport` 字符串调用；
- `NativeUtil` 的 native 注册入口被替换为普通空方法，恢复出的 146 个方法保持 Dalvik 执行。

## 4. 设备状态与未完成项

本轮多次检查：

```text
adb devices -l                 → 空
adb mdns services             → 无设备
Get-PnpDevice (Android/ADB)   → 无设备
TCP 192.168.79.51:5555        → 不可达
TCP 192.168.79.6:5555         → 不可达
```

因此本轮**没有**重新完成：

| 项目 | 状态 |
|---|---|
| `adb install -r` 安装新 APK | 未执行 |
| Root 门、Splash/MainActivity 实际启动 | 未执行（前序版本曾启动到崩溃点；新包已静态修复 BadToken 来源） |
| 设置页激活、到期显示 | 未执行 |
| `chmp4.sh initchmp4` / cameraserver 注入 | 未执行 |
| Camera2/Camera3 帧替换、视频显示 | 未执行 |
| 人脸识别 App 接受/拒绝替换帧 | 未执行 |
| 抓包确认零网络连接 | 未执行 |

## 5. 风险与待确认

1. **g_token=0**：helper 输出不再复制到全局帧 XOR 掩码。多数路径等价于无混淆，但需在真机确认原播放器没有对非零掩码的隐藏依赖。
2. **32 位包未打补丁**：仅 arm64；目标设备为 arm64，但 APK 若运行在 32 位 cameraserver 上会回退到未修改的 bin32。
3. **Root 依赖未改**：没有 root 时，新包仍过不了 Splash 的 root 门，不能执行注入。
4. **DEX 非字节稳定**：smali 重打包会在不同运行间产生不同但功能一致的 DEX/APK 哈希；发布请以提交产物为准。
5. **本地补丁范围**：frida/ptrace 等反调试字符串/检测未改；32 位与某些 OEM cameraserver ABI 差异仍需真机适配。

## 6. 下一步验证命令

设备连接后运行 [BUILD_AND_VERIFY.md](BUILD_AND_VERIFY.md) 第 4 节；最低验收是：

1. 离线（飞行模式）进入 `MainActivity`；
2. 激活按钮任意 7+ 字符即显示 2100 到期；
3. 日志出现 `chmp4.sh initchmp4` 成功与 `CHMP4 play`；
4. `/proc/<cameraserver>/maps` 含 `libCHMP4`；
5. Camera2 测试 App 预览显示所选 mp4 的一帧；
6. 无 `/camera/refresh`、`/camera/useTimeCode` 外连。

