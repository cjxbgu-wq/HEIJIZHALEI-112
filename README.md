# HEIJIZHALEI-112 — `com.telegram.a1064` 2.0.40

**去卡密 APK 构建 · 相机 Native Hook 分析 · 可复现的逆向资料仓库**

![APK](https://img.shields.io/badge/APK-offline%20stage%201-2ea043)
![Package](https://img.shields.io/badge/package-com.telegram.a1064-1f6feb)
![ABI](https://img.shields.io/badge/native-arm64--v8-8957e5)
![Static checks](https://img.shields.io/badge/static%20checks-45%2F45-2ea043)
![Device](https://img.shields.io/badge/device%20run-pending%20ADB-ff9800)

> 样本：`base.apk.1` · 20,735,784 字节  
> SHA-256：`89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`  
> 包名：`com.telegram.a1064` · versionName `2.0.40` / versionCode `20329` · 内部命名空间 `com.nvshen.chmp4`

---

## 第一阶段已交付

**可直接安装的无卡密 arm64 APK：**

[`dist/stage1/com.telegram.a1064-2.0.40-offline.apk`](dist/stage1/com.telegram.a1064-2.0.40-offline.apk)

| 项目 | 值 |
|---|---|
| 大小 | 20,694,857 字节 |
| SHA-256 | `dcd783c105019576750a5d8304790172f157c357f961a0049da00c5c8aa08ee6` |
| v2 content digest | `6ab03b9688109eeb00ce5a803fd34de2bfbc0bd80b9ec1e1033a0c16ff2375fe` |
| 签名 | 与样本相同 AOSP testkey（`CN=Android`），仅 v2 |
| 静态校验 | `45/45 checks passed`（[`tools/verify_offline_build.py`](tools/verify_offline_build.py)） |
| 真机验证 | **待做**——本轮执行时 ADB 中无设备，详见 [TEST_REPORT.md](docs/TEST_REPORT.md) |

本阶段移除：

1. Java 的 `POST /camera/device`（启动登记）；
2. Java 的 `POST /camera/useTimeCode`（卡密激活）与 `d.Z()` 到期/token 门禁；
3. `CHMP4 play` 的 `POST /camera/refresh`（原生“心跳/刷新”）；
4. `libCHMP4.so` 的 RSA 许可验签与 32 字节 token 依赖；
5. `libCHMP4.so` 的 native 剩余时长倒计时；
6. APK 自动更新 `/camera/<package>.txt` 的调用、tombstone 上报 `crashReport` 的调用。

> 去卡密**不等于去 Root**。`inject cameraserver`、`magiskpolicy`、`setenforce` 仍需要 root。  
> 当前只覆盖 **arm64 64 位套件**；32 位 `assets/bin/*-1032*` 未改，列入下一阶段 P0。

**关键文件**

- 构建脚本：[`tools/build_offline_apk.py`](tools/build_offline_apk.py)
- 构建证据：[`dist/stage1/build_evidence.json`](dist/stage1/build_evidence.json)
- 改动清单与精确二进制补丁：[`docs/LICENSE_REMOVAL.md`](docs/LICENSE_REMOVAL.md)
- 构建/签名/安装验证：[`docs/BUILD_AND_VERIFY.md`](docs/BUILD_AND_VERIFY.md)
- 验证报告与未完成项：[`docs/TEST_REPORT.md`](docs/TEST_REPORT.md)
- 下一步加回功能：[`docs/FEATURE_BACKLOG.md`](docs/FEATURE_BACKLOG.md)

---

## 运行逻辑（精简版）

```text
MyApplication.onCreate
  └─ NMMP classesInit0（本构建改为空操作）
SplashActivity
  └─ root/shell 检查 → MainActivity
MainActivity.onCreate
  ├─ N → 判断 cameraserver 位数 → R(32/64)
  ├─ R()：释放 sh、chmp4.sh、CHMP4、libCHMP4.so、libshadowhook.so、libhookProxy.so
  ├─ O(0) → d.b0()  [本构建：写本地授权并回调 200，不联网]
  ├─ d.i()         [本构建：返回 null，规避 Android 16 BadTokenException]
  └─ M()           [本构建：空方法，关闭自动更新]
设置页激活
  └─ d.f(code)     [本构建：任意满足 UI 长度校验的 code → 本地成功]
设置页启动替换
  └─ d.Z() → sh chmp4.sh initchmp4 remain now token mp4 filter
        ├─ magiskpolicy / 复制库到 /data/camera / 重启 cameraserver
        ├─ CHMP4 inject -so /data/camera/libhookProxy.so -p <pid>
        ├─ CHMP4 play ...  [本构建：固定 JSON，不访问 /camera/refresh]
        └─ daemonchmp4：每 10 秒检查 maps，被重启后重注入
```

原生层：

```text
libhookProxy.so
  └─ dlopen libshadowhook.so + libCHMP4.so → main_hook()
        └─ initCameraHook @ 0x1784c → ShadowHook inline hooks
CHMP4 play
  └─ curlHttpPost（★ 固定 JSON）→ verify_init（Binder tx 6）
        └─ libCHMP4 helper（★ 返回 1）→ verify_status(100,200)==300
              └─ install camera callbacks → Player.run()
```

完整、逐方法校正的伪代码见 [`docs/PSEUDOCODE.md`](docs/PSEUDOCODE.md)；原生地址与 Binder 事务见 [`docs/NATIVE_CALL_CHAIN.md`](docs/NATIVE_CALL_CHAIN.md)。

---

## 相机 Hook 在哪一层？

**不是** Frida/Xposed、也不是 Java `Camera2` 包装，而是：

```text
root → kill/restart cameraserver → ptrace inject libhookProxy.so
    → ShadowHook inline hook in cameraserver（native C++ 层）
    → Camera3OutputStream / ANativeWindow / GraphicBuffer
    → 目标 App 从标准 Camera API 拿到已被替换的帧
```

- Camera1：`CameraHardwareInterface_setPreviewWindow/setParameters/stopPreview`、`CameraClient_dataCallback`
- Camera2：`Camera2Client_setParameters`
- Camera3：`Camera3Device_initializeCommonLocked/disconnect`、`Camera3OutputStream_returnBufferCheckedLocked`（及 `.13` 变体）
- Surface/Buffer：`ANativeWindow.queueBuffer/dequeueBuffer`、`GraphicBuffer.lock/lockYCbCr`
- 现代 Android 16 上最可能命中 Camera3/AHardwareBuffer/Surface 路径；**当前未取得真机命中日志，具体命中点仍待动态确认**。

详见 [`docs/CAMERA_HOOK_LAYERS.md`](docs/CAMERA_HOOK_LAYERS.md)。

## 人脸识别怎么“对抗”？

**没有专门的人脸识别对抗代码。** 该 APK 没有检测/关键点/活体/换脸/对抗样本算法；它的做法是把相机输入帧替换成本地视频：

```text
mp4 / URL → Player 解码 → cameraserver 中的 Hook → 目标 App 的 Camera 回调 → 人脸 SDK
```

因此：

- 普通 RGB 相机 + 人脸比对的 App *可能* 直接拿到替换帧；
- 效果取决于目标 App 的活体、深度、传感器一致性、挑战-响应与风控；
- **不能绕过** Android TEE/StrongBox 安全人脸解锁或带硬件证明的相机方案；
- 不能宣称“万能刷脸”。

详见 [`docs/FACE_RECOGNITION_BYPASS.md`](docs/FACE_RECOGNITION_BYPASS.md)。

---

## 复现构建

依赖：Python 3.10+、`cryptography`、`androguard`、Java 8+；仓库自带 `smali-2.5.2.jar` 和样本 AOSP testkey。

```bash
python -m pip install cryptography androguard
python tools/build_offline_apk.py \
  --smali-jar tools/vendor/smali-2.5.2.jar \
  --out-dir dist/stage1
python tools/verify_offline_build.py
```

也可指定 `--java "C:\path\to\jre\bin\java.exe"`。  
APK 签名会变但证书不变；不要把不同运行生成的 APK 哈希与当前提交的产物混用。  
`smali 2.5.2` 的 DEX 布局/调试信息顺序在多次运行间可能有字节级差异，因此本仓库**不宣称 bit-for-bit reproducible**；功能校验与签名验证以内置脚本为准。

安装（设备连接后）：

```bash
adb install -r dist/stage1/com.telegram.a1064-2.0.40-offline.apk
adb shell am start -n com.telegram.a1064/com.nvshen.chmp4.SplashActivity
```

完整说明见 [`docs/BUILD_AND_VERIFY.md`](docs/BUILD_AND_VERIFY.md)。

---

## 仓库结构

```text
apk/base.apk.1                 原始样本（未修改）
apk/full_unpack/               676 个 APK 条目的解包（Windows 大小写冲突另存）
decompiled/smali/              2,255 个还原后的 Smali 源文件
decompiled/jadx/               还原 DEX 的 Java 阅读视图（1,221 个 .java）
decompiled/nmmp/               还原后的 classes_restored.dex 与恢复表
native/apk_assets/             原始 native 套件（bin64/bin32）
native/disassembly/            关键函数反汇编
native/symbols/                dynsym/mini-symbol 表
dynamic/                       运行期取回的 SO、明文 chmp4.sh、运行时清单
docs/                          伪代码、Hook 层级、去卡密、验证、功能清单
tools/build_offline_apk.py     Java/Native/打包/签名一键构建
tools/verify_offline_build.py  标记与 APK v2 签名校验
dist/stage1/                   第一阶段 APK、证据
```

已有资料：

- [`docs/PSEUDOCODE.md`](docs/PSEUDOCODE.md) — 第一阶段校正伪代码
- [`docs/LICENSE_REMOVAL.md`](docs/LICENSE_REMOVAL.md) — Java/Native 改动、VA/指令/字节与边界
- [`docs/CAMERA_HOOK_LAYERS.md`](docs/CAMERA_HOOK_LAYERS.md) — 相机 Hook 分层
- [`docs/FACE_RECOGNITION_BYPASS.md`](docs/FACE_RECOGNITION_BYPASS.md) — 对人脸识别的真实作用范围
- [`docs/RECOVERY_VERIFICATION.md`](docs/RECOVERY_VERIFICATION.md) — 脱壳、NMMP、资源与真机取回记录
- [`docs/APK_ANALYSIS_REPORT.md`](docs/APK_ANALYSIS_REPORT.md) — 原 APK 全量分析报告
- [`docs/NATIVE_CALL_CHAIN.md`](docs/NATIVE_CALL_CHAIN.md) — Java→Shell→注入→ShadowHook 的原始调用链

> 远端主分支原有的 `卡拉咪相机-精简可重建Android工程.zip` 保留未动；本提交在其上追加第一阶段产物。

## 当前状态 / 下一步

已完成：样本还原基线、无卡密 APK 构建、v2 重签、45 项静态/签名校验、伪代码与 Hook/人脸分析。

待完成（按优先级）：

1. 设备连接后完成安装、Root 门、激活页、cameraserver 注入与 Camera 替换真机验证；
2. 确认 g_token=0 的帧处理行为；
3. 32 位 native 套件同等去卡密；
4. 按 [FEATURE_BACKLOG.md](docs/FEATURE_BACKLOG.md) 加回可开关功能。

