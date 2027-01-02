# HEIJIZHALEI-112 — `com.telegram.a1064` 2.0.40 Java 源码重建工程

**当前状态：Java 层已按反编译结果重建并通过 CI release 构建；native 层仍是预编译二进制，尚未还原为可编译源码。因此本项目当前只能称为“Java 源码重建工程”，不能称为“完整反编译工程”。**

![Package](https://img.shields.io/badge/package-com.telegram.a1064-1f6feb)
![Version](https://img.shields.io/badge/version-2.0.40%20%2820329%29-8957e5)
![Build](https://img.shields.io/badge/GitHub%20Actions-assembleRelease-2ea043)
![Device](https://img.shields.io/badge/device%20run-pending-ff9800)

> 输入样本：`com.telegram.a1064` 2.0.40  
> 包名：`com.telegram.a1064` · versionCode `20329` · versionName `2.0.40`  
> 内部命名空间：`com.nvshen.chmp4`

## 当前完成度

| 层 | 状态 |
|---|---|
| Java 源码 | 反编译还原、补齐缺漏并修复到全量编译 `0 errors` |
| 布局/资源 | 原版布局、图标、主题、字符串与 2900 个资源 ID 已对齐 |
| Manifest/权限/组件 | 与原版语义一致 |
| 签名 | 与原版相同的 AOSP testkey，APK v2 验签通过 |
| Root 流程 | 已修复 KernelSU/APatch/Magisk su 路径发现和 60 秒授权等待 |
| native `.so`/ELF | **未还原为源码，仍为预编译运行时** |

阶段一真机完整回归尚未结束；阶段二卡密/心跳服务器和阶段三更新、反检测/伪装均未开始。

## 仓库分层

```text
app/
  src/main/java/                 反编译还原并修复的 Java 源码
  src/main/res/                  布局、图标、主题、字符串、values/ids.xml
  src/main/resources/            公共后缀数据、Kotlin metadata 等 classpath 资源
  build.gradle                   源码/资源/prebuilt assets 打包配置
  stable-ids.txt                 原版资源 ID 固定表
prebuilt/camera-runtime/         相机替换用的预编译 ELF/SO 与原始脚本，不是源码
docs/ROADMAP.md                  三阶段计划与当前状态
keys/                            与原版相同的 testkey 签名
.github/workflows/android.yml    CI release 构建
```

`app/src/main` 中已经不再放 `jniLibs`、`assets/bin*` 或任何 `.so`/`CHMP4` 可执行文件。相机运行时由 `prebuilt/camera-runtime/assets` 通过 Gradle `sourceSets.main.assets` 打包进 APK。

仓库原始的分析树（旧 APK、Smali、JADX 阅读树、native 反汇编、旧验证脚本等）不再放在 `main`，完整快照保存在归档分支：

```text
archive/full-tree-44fe40b
```

## native 运行时边界

`prebuilt/camera-runtime/` 保存以下不可编译源码替代的运行载荷：

- `CHMP4-1364` / `CHMP4-1032`：静态链接 FFmpeg 等库的 ELF 可执行文件；
- `libCHMP4-*.so`：带 Android 私有 Camera/Binder 依赖的 C++ Hook 库；
- `libshadowhook-*.so`：ShadowHook 内联 Hook 运行时；
- `libhookProxy-*.so`：注入入口代理；
- `sh`、`chmp4.sh`：原始 shell 与替换脚本。

这些文件不是“解出来的反编译文件”。`CHMP4-1364` 与 `libCHMP4-1364.so` 还包含阶段一离线授权补丁（来自历史提交 `0b81365`）。校验值见 [`prebuilt/camera-runtime/SHA256SUMS`](prebuilt/camera-runtime/SHA256SUMS)。

当前不能直接删除它们：Java 侧的 `MainActivity.R()`、`d.Z()` 和 `chmp4.sh` 仍依赖这套运行时完成 cameraserver 注入和相机帧替换。删除后相机替换会直接失效。

已删除的二进制：`libnmmp.so`、`libnmmvm.so`。阶段一把 `NativeUtil.classesInit0()` 改为空操作后，没有任何 Java 代码加载这两个库，它们属于 NMMP 虚拟化残留，不是相机替换所需依赖。

## 构建

### GitHub Actions

推送到 `main` 会自动执行：

```text
.github/workflows/android.yml
```

步骤包括 JDK 17、Android SDK Platform 36、build-tools 35.0.0、`:app:assembleRelease`、AAPT2 固定资源 ID 校验和 APK artifact 上传。

### 本地

要求 JDK 17、Android SDK Platform 36、build-tools 35.0.0。

```powershell
.\gradlew.bat :app:assembleRelease
```

```bash
chmod +x gradlew
./gradlew :app:assembleRelease
```

产物：

```text
app/build/outputs/apk/release/app-release.apk
```

## Root 修复

当前源码已修复“已授权 Root 仍提示输入 su 路径”的问题：

- `t2/w.java` 优先探测 KernelSU/APatch/Magisk 常见绝对路径，如 `/data/adb/ksu/bin/su`、`/data/adb/ap/bin/su`、`/data/adb/magisk/su`；
- 也接受手动注册的 su 绝对路径；
- `SplashActivity.java` 支持手动填写 su 文件或目录，文件路径会把父目录加入 PATH；
- Root 授权等待从 10 秒改为 60 秒。

## 当前已知限制

- native 二进制尚未还原成可编译源码，这是当前最大的未完成项；
- `CHMP4-1364` 的 18MB FFmpeg 可执行文件没有可直接重建的源码，不能通过简单反编译得到可编译 C/C++；
- 项目没有携带一份完整的 native 构建链（NDK/CMake 目标、私有 Android Camera/Binder 头文件和源码）；
- 阶段一真机回归仍受 ADB 设备连接影响，尚未完成全流程验证；
- 阶段二、阶段三未开始。

如果要做到“仓库中完全没有 SO/ELF 且全部可编译”，需要单独完成 native 源码还原，或迁移到独立的全源码 native 相机引擎；后者会改变 2.0.40 的相机替换实现，不能称为原版反编译。
