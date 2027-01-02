# 阶段一构建与验证报告

> **历史文档**：本报告记录的是 `dist/stage1/` 的旧 Smali 最小补丁重打包结果，不是当前 `app/` 源码工程通过 CI 构建的 APK。当前构建、状态与三阶段计划见仓库根目录 [README.md](../README.md) 与 [ROADMAP.md](ROADMAP.md)。

## 1. 环境

| 项目 | 值 |
|---|---|
| 日期（本机） | 2027-01-02 |
| 输入样本 | `apk/base.apk.1`，SHA-256 `89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48` |
| 包名 | `com.telegram.a1064` |
| versionName / versionCode | `2.0.40` / `20329` |
| 构建工具 | Python 3.13、Temurin JRE 17、smali 2.5.2 |
| 安装包 | `dist/stage1/com.telegram.a1064-2.0.40-offline.apk` |

## 2. 产物与哈希

| 项目 | 值 |
|---|---|
| APK 大小 | 20,695,097 字节 |
| APK SHA-256 | `96d12d48733af5211efdbdfa68140d8fa7418020ce3b3cd7ffaf703f0ed35184` |
| v2 content digest | `158d3cb513dada642fa3bed84b0e0699c52589689fd110156a8558291d9e8086` |
| classes.dex 大小 | 2,267,552 字节 |
| classes.dex SHA-256 | `6b272a72d0650ca4bcbf6d129a8ce5e68b45b7a4a8c487acda15355c34d46262` |
| CHMP4-1364 输出 SHA-256 | `771fc7af190df6393c0648adbbebf933c61a2e5fccec893a1abcf1d00f961a84` |
| libCHMP4-1364.so 输出 SHA-256 | `f1fc5491ee318cceda4e2dd2aa0c0c4f08fdaa8b6b53943ebf374e9c512061df` |

## 3. 已完成的静态验证

`python tools/verify_offline_build.py` → **55/55 checks passed**。

### 3.1 包与签名

- 输入样本哈希未变；
- 输出 APK SHA-256 与 `build_evidence.json` 一致；
- ZIP CRC 通过，673 个条目，旧 v1 签名已移除；
- `resources.arsc` 未压缩且 4 字节对齐；
- APK Signature Scheme v2 解析通过，RSA-PKCS1-v1_5/SHA-256 签名验证通过；
- signer 公钥与证书公钥一致，证书为 AOSP testkey（`CN=Android`）；
- 包名、versionName、versionCode 与原始样本一致。

### 3.2 DEX 与原生补丁

- DEX 2,255 个类，无剩余 native 方法；
- `NativeUtil.<clinit>` / `classesInit0` 为 Dalvik 空方法，146 个还原方法保持可执行；
- `d.b0`：本地授权状态并回调 200；
- `d.f`：本地授权状态并回调 200；
- `d.Z`：跳过 expiry/token 门禁，保留原 shell 启动体（代码长度 174 条指令）；
- `CHMP4-1364` 的 `curlHttpPost` 已改为固定 JSON 尾调用；
- `libCHMP4-1364.so` 的 RSA helper 返回 1；
- transaction 6 跳过 token 复制；
- 原生倒计时分支已放行。

### 3.3 原版行为保留检查

验证器新增并通过以下检查：

| 检查 | 结果 |
|---|---|
| DEX 含 `checkAndUpdateAPK` 自动更新代码字符串 | PASS |
| DEX 含 `crashReport` 崩溃上报调用字符串 | PASS |
| DEX 含原版 `PATH` 与 `getAbsolutePath` Root 请求字符串 | PASS |
| 不含后加的 `/data/adb/ksu/bin/su`、`/data/adb/ap/bin/su`、`/data/adb/magisk/su` 探测 | PASS |
| `d.i` ProgressDialog 工厂代码长度与原版一致（43） | PASS |
| `MainActivity.M` 自动更新代码长度与原版一致（86） | PASS |
| `MainActivity.onResume` 代码长度与原版一致（21） | PASS |
| `SplashActivity.<clinit>` 原版静态初始化（31） | PASS |
| `t2.w.f` 原版 PATH 探测（116） | PASS |
| `d.Z` 原版 shell 启动体保留（174 >= 150） | PASS |

额外用 baksmali 人工确认：

- `MainActivity` 中仍有 `checkAndUpdateAPK body/fail/success` 日志路径与 `crashReport` 调用；
- `d.i` 中仍有 `new-instance Landroid/app/ProgressDialog;`；
- `t2.w.f` 仍通过 `PATH` 枚举 `su`，未加入 KSU/APatch 专用路径；
- `SplashActivity` 未加入 60 秒等待常量。

## 4. 设备状态与未完成项

本轮设备检查：

```text
adb devices -l                    → 空
adb mdns services                 → 无服务
Windows PnP                       → Redmi K60 WPD/MTP，USB\VID_2717&PID_FF40
ADB Interface                     → 未枚举
```

因此本轮**没有**执行：

| 项目 | 状态 |
|---|---|
| `adb install -r` 安装当前 APK | 未执行 |
| Splash 原版 Root 请求与授权弹窗 | 未执行 |
| `MainActivity` 原版 UI/图标/布局检查 | 未执行 |
| 设置页离线激活与到期显示 | 未执行 |
| `chmp4.sh initchmp4` / `cameraserver` 注入 | 未执行 |
| Camera 帧替换、预览、拍照/JPEG | 未执行 |
| 原版 `ProgressDialog`、更新与崩溃上报设备行为 | 未执行 |
| 抓包确认 `/camera/device`、`/camera/useTimeCode`、`/camera/refresh` 无请求 | 未执行 |

> 前序旧构建在 OnePlus PKR110 / Android 16 上曾启动到 `ProgressDialog` 的 `BadTokenException`；该历史记录不代表当前构建已实测。当前构建已按要求恢复原版 `ProgressDialog`，因此该问题可能仍存在。

## 5. 已知风险与待确认

1. **`g_token=0`**：跳过 token 复制后，帧处理中的单字节 XOR 掩码为 0；需真机确认所有 Camera 输出路径。
2. **仅 arm64**：只处理 `bin64`；32 位套件仍含原验证逻辑。
3. **Root 依赖未改**：没有 root 无法完成注入；原版 Root 请求超时仍较短，用户需要及时授权。
4. **原版 `ProgressDialog` 可能崩溃**：阶段一按用户要求不改。
5. **自动更新与 `crashReport` 仍为原版**：未做 OS 级断网，不会删除这两个调用的网络行为；阶段二再按计划对齐。
6. **DEX 非字节稳定**：smali 重打包可能产生字节级差异，发布以当前提交产物与证据为准。

## 6. 下一步

设备进入 ADB 后按 [BUILD_AND_VERIFY.md](BUILD_AND_VERIFY.md) 第 4 节执行，并更新本报告。阶段一真机通过后，再按 [ROADMAP.md](ROADMAP.md) 进入阶段二。
