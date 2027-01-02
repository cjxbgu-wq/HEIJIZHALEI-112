# 三阶段恢复与接入计划

本计划按用户要求执行：先按反编译源码重建可维护 Android 工程，真机测试通过后再接入卡密/心跳服务器，最后接入剩余反编译对齐项。**不再用 Smali 重打包 APK 作为当前交付，不再使用极简重写 App，也不在阶段一加入清理按钮等自创功能。**

## 1. 阶段一：按反编译源码重建工程（当前阶段）

### 1.1 目标

以 `com.telegram.a1064` 2.0.40 的反编译结果为基线，在 `main` 的 `app/` 下维护标准 Gradle Android Java 源码工程；native 运行时暂存于 `prebuilt/camera-runtime/`，当前不宣称已完成 native 反编译：

- UI、布局、图标、颜色、主题、字符串与 `res/` 资源保持原版；
- 核心功能、安装流程、SHELL 启动体与相机替换链路保持原版；Root 授权入口保留原版，修复 libsu 路径发现与授权等待；
- 资源 ID、Manifest 组件与权限、原生库和 assets 尽量与原版逐项对齐；
- 源码可编译、可维护，并由 CI 产出 release APK；
- 通过真机安装、启动、Root 授权与相机替换验证。

### 1.2 已完成

- Java 源码全量编译 `0 errors`；
- GitHub Actions `:app:assembleRelease` 成功，并上传 `Chmp4Source-rewrite-release` artifact；
- AAPT2 固定资源 ID 校验通过：`activity_main=0x7f0c001c`、`app_name=0x7f10001f`；
- APK 包名/versionCode/versionName/minSdk/targetSdk 与原版一致；
- 签名证书与原版相同（AOSP testkey），APK Signature Scheme v2 验证通过；
- 资源表 2900 个原始资源名全部存在，名称到 ID 映射一致；
- 补齐 84 个原始隐式 `id/*` 项，恢复 OkHttp 公共后缀数据、NOTICE 与 Kotlin builtins 资源；
- `main` 已移除旧 `apk/`、`decompiled/`、`dist/`、`dynamic/`、`manifest/`、`native/`、`tools/` 分析残留；完整快照保存在 `archive/full-tree-44fe40b`；
- 删除无用的 `libnmmp.so`、`libnmmvm.so`；相机运行时统一放到 `prebuilt/camera-runtime/`，不再混入 `app/src`；
- 32 位 `prebuilt/camera-runtime/assets/bin/*` 与原版逐字节一致；
- 修复 Root 授权后仍提示 su 路径的问题：覆盖 KernelSU/APatch/Magisk 常见 `su` 绝对路径、支持自定义 su 文件/目录、授权等待延长到 60 秒；
- 修复 JADX 丢失的异常传播、初始化、分支、HTTP/2/OkHttp 编解码、ZXing 编码解码、Camera2 图片保存和矩阵逻辑；
- 补齐 `LiveData` 公开 API 与 `SafeIterableMap.putIfAbsent`；
- 阶段一离线授权桩明确保留，等待阶段二替换。

### 1.3 待完成（阶段一出口条件）

1. native 源码还原：当前 `CHMP4`、`libCHMP4`、`libshadowhook`、`libhookProxy` 仍是预编译 ELF/SO，若要求“完整反编译工程”，必须单独完成 native 源码重建或迁移全源码 native 引擎；
2. ADB 识别手机（USB 调试或无线调试）；
3. `adb install -r` 安装当前 CI 源码构建 APK，并能启动 `SplashActivity`；
4. 确认原始 UI、图标、布局、三栏导航与设置页交互正常；
5. 确认权限授予后能发现 KernelSU/APatch/Magisk 的 `su` 并进入主界面，不再误弹 su 路径输入框；
6. 确认阶段一离线授权流程进入主界面，且不访问 `/camera/device`、`/camera/useTimeCode`；
7. 确认 `chmp4.sh initchmp4`、`CHMP4 play`、cameraserver 注入成功；
8. Camera 预览/拍照路径拿到替换帧，并验证 Camera2 预览矩阵与图片保存；
9. 回归扫码、裁剪、设置项、主题/Material 控件、网络与生命周期；
10. 对 `Material*`、`Loader`、HTTP/2 等仍有反编译近似实现的库类，按真机崩溃/行为补全；
11. 记录 logcat、进程 maps、APK 哈希并更新真机报告。

**当前状态**：Windows 只看到 Redmi K60 的 MTP 接口，`adb devices -l` 为空。上述真机项目尚未执行。

## 2. 阶段二：接入卡密/心跳服务器（阶段一真机通过后）

### 2.1 原则

- 以原始反编译逻辑和用户已有接入为来源；
- 不自创 UI、不自创协议、不使用未知替代服务器；
- 每个接入项保留原版入口、参数、回调与错误处理；
- 阶段二真实授权包与阶段一离线测试包分别记录提交、APK 哈希和测试结果。

### 2.2 范围

| 项目 | 原版入口/位置 | 阶段二动作 |
|---|---|---|
| 卡密校验服务器 | `d.f()` → `/camera/useTimeCode` | 按原版请求/响应格式接入可用服务，替换本地成功桩 |
| 心跳/到期服务 | `CHMP4 play` → `/camera/refresh`；native 时间/token 校验 | 恢复真实 `remain`/`token` 语义，移除离线放行补丁或改为真实校验 |
| 设备登记 | `d.b0()` → `/camera/device` | 按原版字段、时机、VPN 信息和回调接入 |
| 离线桩清理 | `d.C()`、`d.Z()`、`d.b0()`、`d.f()`、64 位资产补丁 | 仅替换为真实接入；不删除原有 UI 或 Root shell 流程 |

### 2.3 出口条件

- 卡密/心跳/登记请求地址、字段、签名、token、超时和重试路径均有记录；
- 真机日志证明原版流程真实发生；
- 到期、失效、网络失败等分支有测试记录；
- 阶段一离线测试包与阶段二真实接入包分别出哈希与报告。

## 3. 阶段三：接入剩余反编译对齐项（阶段二稳定后）

### 3.1 范围

| 项目 | 原版入口/位置 | 阶段三动作 |
|---|---|---|
| 自动更新 | `MainActivity.M()`、`/camera/<pkg>.txt` | 对齐更新检查、下载、安装与目标地址 |
| 崩溃上报 | `MainActivity.onResume()`、`crashReport` | 对齐接收端、字段、时机与错误处理 |
| 反检测/伪装 | 原版 DEX/CHMP4 中已有的反调试、环境检查、包名/显示伪装线索 | 先逐项审计真实实现、触发条件和接入方式，再按原版对齐；不凭空新增机制 |
| 32 位套件 | `prebuilt/camera-runtime/assets/bin/*-1032*` | 按 64 位同一验证语义对齐，保证 ABI 回退一致 |
| 其余接入项 | 用户已有接入、原版剩余调用链 | 逐项列清单、实现、验证并记录差异 |

> “反检测/伪装”目前只有字符串级线索（如 `frida`、`ptrace`、`/proc/self/maps`）及包名伪装；字符串存在不等于功能已完成，阶段三必须先审计再修改。

### 3.2 出口条件

- 每个接入项与原版反编译逐项对照，列出保留、替换、删除项；
- 真机日志证明对应流程；
- 阶段一/阶段二能力不回退；
- 更新、上报、反检测相关包分别记录哈希和测试报告。

## 4. 当前不做什么

- 不把清理功能放进 App；
- 不重写极简 UI 代替原版；
- 不绕过 Root 授权、不伪造 Root；只修复 su 路径发现和授权等待超时；
- 不在阶段一自创卡密服务器、心跳协议或反检测实现；
- 不删除原版更新/崩溃上报调用；它们的真实接入与完整验证属于阶段三。
