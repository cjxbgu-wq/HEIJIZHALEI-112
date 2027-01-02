# HEIJIZHALEI-112 — `com.telegram.a1064` 2.0.40 全源码构建工程

**当前状态：Java 层按原版反编译重建，native 层使用全源码相机引擎；仓库不再跟踪预编译 `.so` 或 `CHMP4` ELF，APK 由 CMake/NDK + Maven 依赖从源码构建。真机回归尚未完成。**

![Package](https://img.shields.io/badge/package-com.telegram.a1064-1f6feb)
![Version](https://img.shields.io/badge/version-2.0.40%20%2820329%29-8957e5)
![ABI](https://img.shields.io/badge/ABI-arm64--v8-8957e5)
![Build](https://img.shields.io/badge/GitHub%20Actions-assembleRelease-2ea043)
![Device](https://img.shields.io/badge/device%20run-pending-ff9800)

> 包名：`com.telegram.a1064` · versionCode `20329` · versionName `2.0.40`  
> 内部命名空间：`com.nvshen.chmp4`

## 重要说明

这个工程现在可以从 `app/src/main/cpp` 的 C++ 源码完整编译 native 层，仓库里不再保存 `libCHMP4.so`、`CHMP4` 可执行文件、`libnmmp.so`、`libshadowhook.so`、`libhookProxy.so` 等预编译产物。

但 native 引擎**不是原版 2.0.40 native 二进制的逐指令反编译**。原版 `CHMP4-1364` 是静态链接 FFmpeg 的 18MB ELF，`libCHMP4` 是依赖 Android 私有 Camera/Binder API 的闭源 C++ Hook 库；当前源码层采用同架构的开源源实现（参考 `huynambka/awesomeCAM`）加原版 Java 控制层的兼容适配，完成相同的“视频帧注入相机”目标。本项目不把该 native 引擎声称为原版 native 反编译。

## 构建架构

```text
app/src/main/java/                 原版 2.0.40 反编译还原的 Java 源码
app/src/main/cpp/hook_proxy.cpp    按原版 libhookProxy 反汇编还原的注入入口
app/src/main/cpp/engine/            全源码相机引擎
  hook.cpp                          cameraserver 注入与 Camera3/GraphicBuffer Hook
  video2camera_service.cpp          Binder 服务与共享内存帧通道
  awesomecam_player.cpp             FFmpeg/MediaCodec 视频播放器
  injector_helper 源文件             ptrace 注入器
app/src/main/res/                  原版资源与补齐的 values/ids.xml
app/src/main/resources/            OkHttp 公共后缀数据、Kotlin metadata
app/build.gradle                   Gradle/NDK/CMake/stable IDs 配置
```

CMake 目标：

| 目标 | 产物 | 来源 |
|---|---|---|
| `hookProxy` | `libhookProxy.so` | `app/src/main/cpp/hook_proxy.cpp` |
| `camhook` | `libCHMP4.so` | `app/src/main/cpp/engine/hook.cpp` 等 |
| `camplayer` | `assets/bin64/CHMP4` | `app/src/main/cpp/engine/awesomecam_player.cpp` |
| `caminjector` | `assets/bin64/injector_helper` | ptrace 注入器源码 |

第三方原生依赖：

- ShadowHook `1.0.10`：Maven `com.bytedance.android:shadowhook`；
- FFmpeg 7.1：Maven `io.github.yearsyan:ffmpeg-standard:7.1-beta.16`，Prefab 提供 `ffmpeg::ffmpeg`。

仓库不跟踪上述依赖的二进制。

## 与原版的静态对齐

- 包名、versionCode、versionName 一致；
- 资源表 2900 个名称/ID 与原版一致（6 个 AVD drawable 内部名由 AAPT2 规范化，ID 不变）；
- Manifest 权限与组件语义一致（compileSdk 36 与原版 31 不同）；
- 签名证书与原版相同（AOSP testkey），v2 验签通过；
- Java 层累计修复 228 个文件，编译 `0 errors`；
- Root 流程已修复 KernelSU/APatch/Magisk su 路径发现与 60 秒授权等待。

## 与原版的功能差异

- **native 引擎**：不再使用原版 `CHMP4`/`libCHMP4` 二进制，改为全源码引擎；
- **ABI**：当前只构建 `arm64-v8a`，不再提供 32 位套件；
- **minSdk**：从 25 提升到 28，因为源码播放器使用 `ASharedMemory`（API 26）和 `AMediaFormat`/`AMediaCodec` buffer-format API（API 28）；
- **Binder 控制层**：原版 `k` 的 `Video2CameraService` Binder 事务改为 `VideoEngine` 本地控制/状态；
- **视频源**：支持本地视频、RTMP/HTTP/RTSP 字符串交给 FFmpeg 播放器；
- **旋转/镜像**：本地视频启动前通过 FFmpeg `-vf` 预处理；RTMP 源当前不应用滤镜；
- **原版 `sh`/`chmp4.sh`**：已被源码构建的 `injector_helper` + `CHMP4` 启动流程替代。

## 构建

CI 依赖 JDK 17、Android SDK Platform 36、build-tools 35.0.0、NDK `27.0.12077973`、CMake `3.22.1`。工作流：

```text
.github/workflows/android.yml
```

推送到 `main` / `source-rewrite` / `native-source` 会执行 `:app:assembleRelease`。

本地：

```powershell
.\gradlew.bat :app:assembleRelease
```

```bash
./gradlew :app:assembleRelease
```

APK 输出：

```text
app/build/outputs/apk/release/app-release.apk
```

## 历史资料

完整逆向资料（旧 APK、Smali、JADX、旧 CHMP4 分析、native 反汇编、旧验证脚本）保存在归档分支：

```text
archive/full-tree-44fe40b
```

## 尚未完成

- 没有 ADB 设备，全源码 native 引擎尚未做真机注入/相机替换/旋转镜像/RTMP 回归；
- 新 native 引擎与原版 2.0.40 的内部行为不是逐条一致，尤其 Android 版本适配、SELinux 策略、Camera HAL 兼容性需要实测；
- `viewsize`、`heightPadding` 等原版显示参数尚未接入新引擎；
- 阶段二卡密/心跳服务器、阶段三更新/反检测对齐仍未开始。
