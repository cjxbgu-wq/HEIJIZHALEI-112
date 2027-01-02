# HEIJIZHALEI-112 — `com.telegram.a1064` 2.0.40 原版相机恢复工程

**阶段一：按原始反编译恢复相机；仅移除卡密与网络验证逻辑。**

![APK](https://img.shields.io/badge/APK-stage%201%20offline-2ea043)
![Package](https://img.shields.io/badge/package-com.telegram.a1064-1f6feb)
![ABI](https://img.shields.io/badge/native-arm64--v8-8957e5)
![Static checks](https://img.shields.io/badge/static%20checks-55%2F55-2ea043)
![Device](https://img.shields.io/badge/device%20run-pending%20ADB-ff9800)

> 输入样本：`apk/base.apk.1` · 20,735,784 字节  
> SHA-256：`89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`  
> 包名：`com.telegram.a1064` · versionName `2.0.40` / versionCode `20329`  
> 内部命名空间：`com.nvshen.chmp4`

---

## 两阶段计划

| 阶段 | 目标 | 当前状态 |
|---|---|---|
| **阶段一** | 以原始反编译相机为准恢复仓库：原始 UI、布局、图标、资源、Root 请求方式、相机替换与核心功能全部保留；只去掉卡密验证与网络验证；然后做真机测试 | 原始树、最小补丁、APK 与静态校验已完成；**真机测试待 ADB 在线** |
| **阶段二** | 真机测试通过后，按原始反编译和已有接入继续对齐：卡密/心跳验证服务器、设备登记、更新、反检测/伪装及其余原版流程 | **未开始**。不在阶段一自创界面、功能或替代服务 |

阶段一的原则是“**不再自己创造**”：不使用极简重写 App，不在 App 内加入清理按钮，不改写 Root 探测，不缩短/延长 Root 授权等待，也不删除原版更新、崩溃上报或 `ProgressDialog` 行为。

---

## 当前交付 APK

[`dist/stage1/com.telegram.a1064-2.0.40-offline.apk`](dist/stage1/com.telegram.a1064-2.0.40-offline.apk)

| 项目 | 值 |
|---|---|
| 大小 | 20,695,097 字节 |
| SHA-256 | `96d12d48733af5211efdbdfa68140d8fa7418020ce3b3cd7ffaf703f0ed35184` |
| v2 content digest | `158d3cb513dada642fa3bed84b0e0699c52589689fd110156a8558291d9e8086` |
| 签名 | 与输入样本相同的 AOSP testkey（`CN=Android`），APK Signature Scheme v2 |
| 静态校验 | **55/55 checks passed**（[`tools/verify_offline_build.py`](tools/verify_offline_build.py)） |
| 真机安装/启动/注入验证 | **未执行**：ADB 当前没有设备，详见 [TEST_REPORT.md](docs/TEST_REPORT.md) |

### 仅移除的验证逻辑

1. Java `d.b0(e)` 的 `POST /camera/device` 设备登记；
2. Java `d.f(code, f)` 的 `POST /camera/useTimeCode` 卡密校验；
3. Java `d.Z()` 的到期时间/token 长度门禁（原 Root shell 启动体保留）；
4. `CHMP4 play` 的 `POST /camera/refresh` 原生刷新/心跳请求；
5. `libCHMP4` 的 RSA 卡密验签辅助函数及其 32 字节 token 复制；
6. `libCHMP4` 原生剩余时长倒计时门禁；
7. `NativeUtil.<clinit>()` / `classesInit0(I)` 的 NMMP native 初始化空操作化（反编译方法已全部还原为 Dalvik，属于重建所需的最小技术处理）。

### 明确未改动的原版行为

- 原始 `SplashActivity`、`t2.w.f()` 的 Root 请求方式与 `PATH` 探测；
- 原始 Root 授权等待时间（**不是**之前加入的 60 秒）；
- 原始 UI、布局、图标、颜色、`res/` 资源与 `MainActivity` 交互；
- 原始 `ProgressDialog` 工厂 `d.i()`；
- 原始到期时间计算 `d.v()`；
- 原始 `MainActivity.M()` 自动更新检查；
- 原始 `MainActivity.onResume()` 的 `crashReport` 调用；
- 相机替换、`chmp4.sh`、SELinux/`magiskpolicy`、`cameraserver` 注入、ShadowHook 与帧处理；
- **没有**清理按钮、**没有**自创极简界面、**没有** su 路径探测修复；
- 32 位 `assets/bin/CHMP4-1032` 与 `bin32` 原生库未修改。

> 阶段一移除的是“授权验证/心跳验证”，不是所有网络功能。自动更新与 `crashReport` 保持原版调用，因此仍可能出现原版更新/上报行为；它们的重新接入与对齐属于阶段二。

---

## 运行链路（当前构建）

```text
MyApplication.onCreate
  └─ NMMP classesInit0（本构建空操作，146 个还原方法直接以 Dalvik 运行）
SplashActivity
  └─ 原始 Root/su 请求与 PATH 检查
MainActivity.onCreate
  ├─ N()：检测 cameraserver 位数
  ├─ R()：释放 sh、chmp4.sh、CHMP4、libCHMP4.so、libshadowhook.so、libhookProxy.so
  ├─ O(0) → d.b0()  [本构建：本地授权状态并回调 200，不访问 /camera/device]
  ├─ d.i()         [原版 ProgressDialog，未改]
  └─ M()           [原版自动更新检查，未改]
MainActivity.onResume
  └─ 原版 crashReport 调用保留
设置页激活
  └─ d.f(code)     [本构建：任意通过 UI 长度校验的 code → 本地成功]
设置页启动替换
  └─ d.Z()：原版 shell 启动体
        └─ chmp4.sh initchmp4 → cameraserver 注入 → CHMP4 play
              └─ 本地固定 JSON（不访问 /camera/refresh）
                    └─ libCHMP4 验签 helper 返回 1 / 原生时长门禁放行
```

> 因为 `d.i()` 恢复为原版 `ProgressDialog`，Android 16 上原版可能出现的 `WindowManager$BadTokenException` 也按原样保留；阶段一不擅自修复。

---

## 相机替换在哪一层

不是 Frida/Xposed，也不是 Java Camera2 包装，而是：

```text
root → kill/restart cameraserver → ptrace 注入 libhookProxy.so
    → ShadowHook inline hook（cameraserver 原生层）
    → Camera3OutputStream / ANativeWindow / GraphicBuffer
    → 目标 App 的标准 Camera API 收到替换帧
```

原版还保留每 10 秒守护并重新注入的逻辑；阶段一未改 shell、SELinux、Hook 注册或播放器。  
详见 [CAMERA_HOOK_LAYERS.md](docs/CAMERA_HOOK_LAYERS.md)、[NATIVE_CALL_CHAIN.md](docs/NATIVE_CALL_CHAIN.md)、[PSEUDOCODE.md](docs/PSEUDOCODE.md)。

---

## 复现构建与校验

依赖：Python 3.10+、`cryptography`、`androguard`、Java 8+；仓库自带 `smali-2.5.2.jar` 和样本 AOSP testkey。

```bash
python -m pip install cryptography androguard
python tools/build_offline_apk.py \
  --smali-jar tools/vendor/smali-2.5.2.jar \
  --out-dir dist/stage1
python tools/verify_offline_build.py
```

Windows 可指定 JRE：

```powershell
python tools\build_offline_apk.py `
  --smali-jar tools\vendor\smali-2.5.2.jar `
  --java "C:\path\to\jre\bin\java.exe" `
  --out-dir dist\stage1
python tools\verify_offline_build.py
```

构建脚本只替换 `NativeUtil`、`com.nvshen.chmp4.d` 中的指定方法，并打两个 arm64 原生补丁；不再修改 `MainActivity`。  
`smali 2.5.2` 重新组装 DEX 可能出现字节布局差异，因此不宣称 bit-for-bit reproducible；以当前提交的 APK 与 `build_evidence.json` 为准，详细说明见 [BUILD_AND_VERIFY.md](docs/BUILD_AND_VERIFY.md)。

安装（设备恢复 ADB 后）：

```bash
adb install -r dist/stage1/com.telegram.a1064-2.0.40-offline.apk
adb shell am start -n com.telegram.a1064/com.nvshen.chmp4.SplashActivity
```

---

## 仓库结构

```text
apk/base.apk.1                  原始样本（未修改）
apk/full_unpack/                原始 APK 条目解包与大小写冲突副本
decompiled/smali/               2,255 个还原后的 Smali 源文件
decompiled/jadx/                Java 阅读视图
decompiled/nmmp/                还原后的 DEX 与 NMMP 恢复表
native/apk_assets/              原始 bin64/bin32 原生套件
native/disassembly/             关键函数反汇编
dynamic/                        运行期取回的 SO、明文 chmp4.sh 与运行时记录
docs/                           分析、改动清单、构建、验证与两阶段路线图
tools/build_offline_apk.py      重建脚本（只做最小验证补丁）
tools/verify_offline_build.py   55 项产物/签名/原版行为校验
dist/stage1/                    阶段一 APK 与构建证据
卡拉咪相机-精简可重建Android工程.zip   保留的旧工程压缩包（未纳入构建）
```

## 关键文档

- [ROADMAP.md](docs/ROADMAP.md) — 用户要求的两阶段恢复/对齐计划与当前状态
- [LICENSE_REMOVAL.md](docs/LICENSE_REMOVAL.md) — 本阶段精确改动、未改动清单与边界
- [BUILD_AND_VERIFY.md](docs/BUILD_AND_VERIFY.md) — 构建、签名、安装与验收步骤
- [TEST_REPORT.md](docs/TEST_REPORT.md) — 静态验证结果、设备状态与未完成项
- [PSEUDOCODE.md](docs/PSEUDOCODE.md) — 当前构建的逐方法伪代码
- [FEATURE_BACKLOG.md](docs/FEATURE_BACKLOG.md) — 阶段二对齐清单（不自行发明功能）
- [APK_ANALYSIS_REPORT.md](docs/APK_ANALYSIS_REPORT.md) — 原始 APK 全量分析
- [CAMERA_HOOK_LAYERS.md](docs/CAMERA_HOOK_LAYERS.md) — 相机 Hook 分层
- [FACE_RECOGNITION_BYPASS.md](docs/FACE_RECOGNITION_BYPASS.md) — 实际作用边界
- [RECOVERY_VERIFICATION.md](docs/RECOVERY_VERIFICATION.md) — 脱壳、NMMP 与真机取回记录

## 当前阻塞与下一步

- **当前阻塞**：Windows 只把 Redmi K60 识别为 MTP（`USB\VID_2717&PID_FF40`），ADB 中无设备，无法自动安装、截屏、抓日志或验证 Root 注入。
- 设备在线后：按 [BUILD_AND_VERIFY.md](docs/BUILD_AND_VERIFY.md) 第 4 节安装，验证原版 UI、Root 请求、离线激活、注入与相机替换。
- 阶段一真机通过后：按 [ROADMAP.md](docs/ROADMAP.md) 进入阶段二，接入卡密/心跳服务器、更新、反检测/伪装等剩余对齐项。
