# 离线虚拟相机 · CHMP4 精简源码

基于 `com.telegram.a1064` 2.0.40（内部包 `com.nvshen.chmp4`）逆向结果重建的 **可编译 Android 源码工程**。  
本分支不再存放 2,255 个反编译类、整份 Smali 或 APK 全量解包树；源码位于 `app/`，真实构建由 GitHub Actions 完成。

[![Build clean source APK](https://github.com/cjxbgu-wq/HEIJIZHALEI-112/actions/workflows/android.yml/badge.svg)](https://github.com/cjxbgu-wq/HEIJIZHALEI-112/actions/workflows/android.yml)

## 两个可用 APK

| APK | 版本 | 大小 | SHA-256 | 说明 |
|---|---|---:|---|---|
| [`prebuilt/Chmp4Offline-release.apk`](prebuilt/Chmp4Offline-release.apk) | 20330 / `2.0.40-offline-src` | 9,767,643 | `2a803a66b4ffbefe529516e848fcb193bf626c3a38e2ce5c49afe2079371d956` | **本仓库源码的 CI 产物**；极简界面、无网络权限、Root 探测已重写 |
| [`prebuilt/com.telegram.a1064-2.0.40-offline-original-ui-rootfix.apk`](prebuilt/com.telegram.a1064-2.0.40-offline-original-ui-rootfix.apk) | 20329 / `2.0.40` | 20,695,211 | `71124c99c3421734aa411650eff45f93ff48d9c5de7dcc9705ffbf5a95ee774f` | 保留原始 UI/功能的去卡密包，追加 KSU/APatch/Magisk su 路径探测与 60 秒授权等待 |

两个 APK 都：

- 使用与原样本相同的 AOSP testkey 签名（可覆盖安装同签名旧包）；
- 包名为 `com.telegram.a1064`；
- 去除 Java 卡密服务器验证、原生 `/camera/refresh` 与 RSA 验签、自动更新、崩溃上报；
- 仅支持 **arm64-v8a** 原生套件（32 位路径未改）。

> 当前本机 `adb devices -l` 为空，USB/无线调试均未发现设备，所以这两个 APK 尚未在本轮完成真机安装验证；见 [TEST_AND_CLEANUP.md](docs/TEST_AND_CLEANUP.md)。

## Root “su 路径”问题

原版内置的 libsu 壳只看 `System.getenv("PATH")`，常见 root 管理器的 `su` 目录不在 App 的 PATH 中；首次授权弹窗等待只有 10 秒；手动输入的 su 路径还被错误地追加成 PATH 单项。结果就是“已经授权 Root，仍提示请输入 su 路径”。

本源码的 `RootShell.java` 已改为：

1. 依次探测已授权的 `su`、环境 PATH、`/data/adb/ksu/bin/su`、`/data/adb/ap/bin/su`、`/data/adb/magisk/su` 及常见目录；
2. 首次 Root 授权最多等待 **60 秒**，UI 明确提示“请在手机上允许”；
3. 支持在界面里填写 su 文件/目录作为手动覆盖；
4. 失败时在界面日志列出尝试过的路径与原始输出。

原版 UI 的 APK 也同步修复了这套探测逻辑，源码改动在 `reverse-analysis` 分支的 `tools/build_offline_apk.py` 中。

## 功能

- 选择本地视频 → 复制到应用缓存；
- 通过 root 启动 `CHMP4` 注入链：写入 `/data/camera` → 重启/注入 `cameraserver` → 启动 `CHMP4 play`；
- 每 10 秒检查并重新注入（守护进程）；
- 画面变换：水平/垂直镜像、90°/180°/270°；
- “停止并清理”会杀掉守护/播放进程、重启 cameraserver、删除 `/data/camera` 中的三份库文件和应用缓存；
- **不申请 INTERNET 权限**；源码中没有网络请求或卡密逻辑。

## 源码结构

```text
app/
  build.gradle
  src/main/
    AndroidManifest.xml
    java/com/nvshen/chmp4/
      MainActivity.java      # 极简 UI、选视频、启动/停止
      RootShell.java         # Root 探测、60s 等待、安全 su 调用
      VcamController.java    # 资产释放、视频复制、命令构造
    assets/
      vcam.sh                # 可读的 root 启动/清理脚本
      bin64/                 # 本阶段使用的预编译 native 引擎
        CHMP4-1364
        libCHMP4-1364.so
        libhookProxy-1364.so
        libshadowhook-1364.so
    res/values/strings.xml
gradle/, gradlew, gradlew.bat    # Gradle 8.11.1 wrapper
build.gradle, settings.gradle    # AGP 8.9.1
keys/                            # 样本 AOSP testkey（公开测试密钥）
prebuilt/                        # 两个可直接对比的 APK
tools/cleanup_phone.ps1          # 测试后清机脚本
docs/
```

`assets/bin64` 的 native 库来自对原样本的去卡密修改（仅 arm64）；它们的二进制源码未在原始 APK 中提供，因此作为**本工程依赖的预编译引擎**保留，而 Java/UI/Root/脚本与构建工程全部是可读源码。

## 构建

GitHub Actions（`.github/workflows/android.yml`）会在 push/main 时安装 JDK 17、Android SDK 36、build-tools 35.0.0，并执行：

```bash
./gradlew :app:assembleRelease --no-daemon --stacktrace
```

最近一次干净构建：run `53121828387`，所有步骤 `success`，产物即 `prebuilt/Chmp4Offline-release.apk`。

本地需要 Android SDK 36、JDK 17，然后：

```bash
./gradlew :app:assembleRelease
```

Release 使用 `keys/testkey.p12`（由样本 AOSP testkey 转换，口令 `android`）签名。

## 源码中的关键行为

`vcam.sh start <mp4> [filter]` 的实际顺序：

```text
停止旧 daemon / CHMP4
杀旧 cameraserver 并等待系统重启
magiskpolicy/supolicy（如可用）放宽 cameraserver 对 /data/camera 与服务的访问
复制 libCHMP4.so / libshadowhook.so / libhookProxy.so 到 /data/camera
CHMP4 inject -so /data/camera/libhookProxy.so -p <cameraserver pid>
检查 /proc/<pid>/maps 是否出现 libCHMP4
临时 setenforce 0 → CHMP4 play 2147483647 0 <android_id> OFFLINE-BUILD-2027 <mp4> <filter> → 恢复 SELinux
启动 daemon 每 10s 检查并重注入
```

`Stop` 删除的是 daemon/CHMP4/cameraserver 进程、`/data/camera/{libCHMP4,libshadowhook,libhookProxy}.so`；没有网络逻辑。

## 测试后清机

在真机测试结束、确认退出虚拟相机后：

```powershell
powershell -ExecutionPolicy Bypass -File tools\cleanup_phone.ps1 -Uninstall
```

脚本会停应用、清 logcat、尝试通过 `su` 停止守护/删除 `/data/camera` 库与 `/data/local/tmp` 旧日志，并卸载 `com.telegram.a1064`。如果 ADB shell 没有 Root 权限，请先在应用内点“停止并清理”，再从 Root 管理器手动撤销 `com.telegram.a1064` 的授权记录。详见 [TEST_AND_CLEANUP.md](docs/TEST_AND_CLEANUP.md)。

## 旧的逆向资料

反编译源码、完整解包、原样本 APK、Smali/JADX、DEX 还原、Hook 分析文档和旧的 deobfuscation 工具都在：

**分支 [`reverse-analysis`](https://github.com/cjxbgu-wq/HEIJIZHALEI-112/tree/reverse-analysis)**

主分支保持真正的 Android 项目结构；需要核对某条反编译结论时再查看该分支。

