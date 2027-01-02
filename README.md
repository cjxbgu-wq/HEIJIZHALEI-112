# HEIJIZHALEI-112 — `com.telegram.a1064` 2.0.40 源码重建工程

**当前状态：阶段一“源码重建”已完成到可构建、可静态对齐的状态；阶段一真机验证尚未完成，阶段二、阶段三未开始。**

![Package](https://img.shields.io/badge/package-com.telegram.a1064-1f6feb)
![Version](https://img.shields.io/badge/version-2.0.40%20%2820329%29-8957e5)
![Build](https://img.shields.io/badge/GitHub%20Actions-assembleRelease-2ea043)
![Device](https://img.shields.io/badge/device%20run-pending%20ADB-ff9800)

> 输入样本：`apk/base.apk.1`  
> SHA-256：`89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`  
> 包名：`com.telegram.a1064` · versionCode `20329` · versionName `2.0.40`  
> 内部命名空间：`com.nvshen.chmp4`

本工程不再用 Smali 重打包 APK 作为当前交付，而是把反编译还原出的 Java 源码放进标准 Gradle Android 工程，由源码编译 DEX、AAPT2 链接资源和 CI 产出 APK。旧的 `dist/stage1/` 重打包 APK 与相关脚本仅作为历史分析资料保留。

## 三阶段计划

| 阶段 | 内容 | 当前状态 |
|---|---|---|
| **阶段一** | 按反编译源码重建可维护 Android 工程：复刻 UI、布局、图标、核心功能、Root 请求和整套相机替换链路；通过真机测试 | 源码编译与 CI release 构建通过；资源/Manifest/原生库静态对齐完成；**真机验证待 ADB** |
| **阶段二** | 阶段一真机通过后，接入卡密/心跳验证服务器、设备登记与到期/token 流程 | **未开始**。当前仍是阶段一离线授权桩 |
| **阶段三** | 接入其余反编译对齐项：更新、崩溃上报、反检测/伪装、32 位套件语义、其余剩余流程 | **未开始**。以原版入口和用户提供的接入为准，不自创协议或 UI |

阶段原则：不自创界面，不加入清理按钮，不重写极简替代 App，不凭空设计验证服务器或反检测机制。

## 当前构建结果

最近一次 `source-rewrite` 构建由 GitHub Actions [`.github/workflows/android.yml`](.github/workflows/android.yml) 执行：

- `./gradlew :app:assembleRelease --no-daemon` 成功；
- AAPT2 固定资源 ID 校验成功：`activity_main = 0x7f0c001c`、`app_name = 0x7f10001f`；
- 产物上传为 artifact：`Chmp4Source-rewrite-release`；
- 本地 `local_javac.py` 全量编译：`0 errors`。

APK 静态核对结果：

| 项目 | 结果 |
|---|---|
| 包名 / versionCode / versionName | `com.telegram.a1064` / `20329` / `2.0.40`，与原版一致 |
| minSdk / targetSdk | `25` / `30`，与原版一致 |
| 签名证书 | 与原版相同的 AOSP testkey：SHA-256 `a40da80a59d170caa950cf15c18c454d47a39b26989d8b640ecd745ba71bf5dc` |
| Manifest 权限与组件 | 除编译 SDK 元数据和行号外，XML 树语义一致 |
| 资源表 | 原版 2900 个资源名全部存在；名称到 ID 的映射一致（6 个 AVD 内部 drawable 名由新版 AAPT2 规范化，ID 不变） |
| 原生库 | `lib/armeabi-v7a`、`lib/x86` 下 4 个库与原版逐字节一致 |
| 32 位 assets | `assets/bin/*` 4 个文件与原版逐字节一致 |
| 64 位 assets | `CHMP4-1364` 与 `libCHMP4-1364.so` 含阶段一离线授权补丁，详见下文 |

## 阶段一源码层修复记录

当前 `source-rewrite` 在主分支之前累计修复了 228 个 Java 文件、约 5000 行差异，重点包括：

- 恢复 JADX 丢失的 checked exception 传播/catch 结构、初始化、分支、`break`/`return`；
- 修复 OkHttp/Okio 网络层的 `IOException` 边界、连接计划、HTTP/1 与 HTTP/2 编解码、HPACK/Huffman；
- 修复 ZXing 的 Code39/Code93/Codabar/DataMatrix/PDF417、UPC/EAN 选择与 OneDReader 行扫描；
- 修复 Camera2 Fragment 的图片保存和预览矩阵变换；
- 补齐 `LiveData` 的 `observe`、`observeForever`、`postValue`、`getValue` 等公开 API，以及 `SafeIterableMap.putIfAbsent`；
- 修复 Root 发现：探测 KernelSU/APatch/Magisk 常见 `su` 绝对路径，接受手动填写的 su 文件或目录并正确加入 PATH，Root 授权等待由 10 秒改为 60 秒；
- 补齐缺失的 84 个原始隐式 `id/*` 资源项（`values/ids.xml`）；
- 恢复被构建遗漏的 OkHttp 公共后缀数据 `/okhttp3/internal/publicsuffix/a.gz`、NOTICE 和 Kotlin builtins 资源；
- 为阶段一 release 构建关闭 `lintVitalRelease` 的致命阻断，保留手动 lint 能力。原版资源的 style cycle、重复 ID 和 `targetSdk 30` 均未改动。

> 以上是源码级重建，不等于全部库类都恢复了完整运行时语义。部分未被主 App 布局直接使用的 AndroidX/Material 控件构造器、Loader 内部类仍有反编译近似实现；它们需要在真机回归中逐个确认，必要时按上游源码补全。

## 构建方式

### GitHub Actions

推送到 `main` 或 `source-rewrite` 会触发 release 构建并上传 APK artifact：

```text
.github/workflows/android.yml
```

CI 使用 JDK 17、Android SDK Platform 36、build-tools 35.0.0，执行 `:app:assembleRelease`，并用 AAPT2 检查固定资源 ID。

### 本地构建

要求：JDK 17、Android SDK Platform 36、build-tools 35.0.0。

Windows：

```powershell
.\gradlew.bat :app:assembleRelease
```

Linux/macOS：

```bash
chmod +x gradlew
./gradlew :app:assembleRelease
```

产物路径：

```text
app/build/outputs/apk/release/app-release.apk
```

签名配置位于 `app/build.gradle`，使用仓库内 `keys/testkey.p12`（与原版相同的 testkey）。

## 源码结构

```text
app/src/main/java/                      反编译还原并修复的 Java 源码
app/src/main/res/                       原始布局、图标、颜色、主题、字符串与补齐的 ids.xml
app/src/main/resources/                 公共后缀数据、Kotlin metadata 等 classpath 资源
app/src/main/assets/                    chmp4.sh、sh 与 32/64 位原生套件
app/src/main/jniLibs/                   libnmmp.so / libnmmvm.so
app/src/main/AndroidManifest.xml        包名、组件、权限与原始主题
app/build.gradle                        namespace、SDK、签名、stable IDs
app/stable-ids.txt                      原版资源 ID 固定表
```

核心业务入口：

- `com.nvshen.chmp4.SplashActivity`：Root 探测、PATH/su 处理、权限与启动；
- `com.nvshen.chmp4.MainActivity`：主界面、三栏导航、更新检查、替换启动；
- `com.nvshen.chmp4.d`：安装资源、Root shell、下载、授权状态与替换流程；
- `r2.a`：Camera2 相机 Fragment（预览、拍照、图片保存与矩阵）；
- `assets/chmp4.sh` 与 `assets/bin64/*`：cameraserver 注入与帧替换底层；
- `w3.h` / `x3.*`：OkHttp 平台与 TLS 适配；
- `m3.*` / `q3.*` / `r3.*` / `s3.*` / `t3.*`：Okio/OkHttp 网络栈。

## 阶段一离线授权桩（阶段二替换）

为满足阶段一“先跑通相机替换、不依赖现有卡密服务器”的要求，当前源码保留以下明确桩点：

- `d.C()` 返回空代理字符串；
- `d.Z()` 写入本地授权状态后执行原版 shell 启动体；
- `d.b0()` / `d.f()` 返回本地成功，不访问 `/camera/device`、`/camera/useTimeCode`；
- 64 位 `CHMP4-1364`、`libCHMP4-1364.so` 的阶段一离线授权补丁来自仓库历史提交 `0b81365`，不是本次编译新引入；
- `NativeUtil.classesInit0()` 为空操作，原 NMMP 虚拟化方法已经还原为普通 Java 字节码。

这些桩点将在阶段二替换为真实卡密/心跳服务器接入。`MainActivity` 的原版更新检查与 `crashReport` 调用目前仍保留，完整对齐与验证放在阶段三。

## 当前阻塞

Windows 目前只把 Redmi K60 识别为 MTP，ADB 设备为空。因此以下项目**尚未执行**：

- `adb install` 安装当前源码构建 APK；
- 启动 SplashActivity、授权页与主界面；
- 验证 Root 请求与路径探测；
- 验证离线授权进入主界面；
- 验证 `chmp4.sh initchmp4`、cameraserver 注入和相机替换帧；
- Camera2 预览/拍照保存、扫码、裁剪等实际交互；
- 记录 logcat、进程 maps 与最终包哈希。

设备恢复 ADB 后，阶段一必须完成上述真机回归，才能进入阶段二。

## 历史资料

仓库仍保留原始样本、反编译和逆向分析资料，便于逐项对照：

- `apk/`：原始 APK、解包与资源表；
- `decompiled/`：JADX 阅读视图、还原 DEX、Smali；
- `native/`、`dynamic/`：原生套件、反汇编与运行期取回资料；
- `dist/stage1/`：旧的 Smali 最小补丁阶段一 APK，仅作历史基线；
- `docs/`：原版分析、Hook 分层、路由与旧验证报告；
- [docs/ROADMAP.md](docs/ROADMAP.md)：当前三阶段计划与状态。

当前可维护源码以 `app/`、`.github/workflows/android.yml` 和本 README 为准。
