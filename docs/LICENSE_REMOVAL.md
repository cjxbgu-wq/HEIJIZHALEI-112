# 阶段一改动记录：只去除卡密与网络验证

## 1. 目标与范围

目标 APK：`com.telegram.a1064` 2.0.40（versionCode `20329`），内部代码 `com.nvshen.chmp4`。  
输入样本：`apk/base.apk.1`（20,735,784 字节）  
输入 SHA-256：`89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`

阶段一**只**处理以下内容：

- `/camera/device` 设备登记；
- `/camera/useTimeCode` 卡密校验及到期/token 门禁；
- `/camera/refresh` 原生刷新/心跳；
- `libCHMP4` 中的 RSA 验签、token 复制和原生剩余时长门禁；
- 为使还原后的 Smali 可直接运行而关闭 NMMP native 初始化。

明确**不处理**：原始 UI/布局/图标、Root 获取、`su` 路径输入、SELinux、`cameraserver` 注入、视频播放、滤镜、相机 Hook、自动更新、崩溃上报、`ProgressDialog`。阶段二再按 [ROADMAP.md](ROADMAP.md) 接入剩余项。

当前只覆盖 **arm64-v8a 64 位原生套件**；32 位 `assets/bin/*-1032*` 未改。

## 2. 被移除的验证逻辑

| 功能 | 入口 | 原请求 | 当前行为 |
|---|---|---|---|
| 设备登记 | `d.b0(e)` | `POST https://kkpo.top/camera/device` | 本地写授权状态，回调 `200, "{}"` |
| 卡密校验 | `d.f(code, f)` | `POST https://kkpo.top/camera/useTimeCode` | 任意满足 UI 长度检查的 code 本地成功 |
| 到期/token 门禁 | `d.Z()` | 检查 `expiredTime` 与 `token.length()` | 启动前写本地状态，删除两个判断；原 shell 启动体保留 |
| 原生刷新/心跳 | `CHMP4 curlHttpPost`（`play` 调用） | `POST https://kkpo.top/camera/refresh` | 不创建 CURL，返回固定 200 JSON |
| RSA 卡密 helper | `libCHMP4` `0x21a74` | RSA 验签 + 解密 32 字节 | 直接 `return 1` |
| token 复制 | `libCHMP4` transaction 6 `0x1f12c` | 将 helper 输出复制到 `g_token` | 跳过复制/释放，保留成功路径时间记账 |
| 原生剩余时长门禁 | `libCHMP4` `0x1d5e4` | 超时后停止供帧 | 无条件进入允许路径 |

> 这里移除的是“授权/心跳验证”，不是 OS 级断网。原版自动更新、崩溃上报等非验证调用仍在；DEX 中的旧 URL/通用网络 helper 也未被删除。

## 3. Java / Smali 修改

基线：`decompiled/smali/`，2,255 个类，146 个 NMMP 方法已还原为 Dalvik。  
构建脚本在临时副本上按完整 `.method` 块替换，不改基线文件。

| 方法 | 修改 |
|---|---|
| `Lcom/nmmedit/protect/NativeUtil;-><clinit>()V` | 不再 `System.loadLibrary("nmmp")` |
| `Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V` | 改为普通空方法，使还原后的 146 个方法以 Dalvik 执行 |
| `Lcom/nvshen/chmp4/d;->b0(Lcom/nvshen/chmp4/d$e;)V` | 写本地状态并回调 200 |
| `Lcom/nvshen/chmp4/d;->f(Ljava/lang/String;Lcom/nvshen/chmp4/d$f;)V` | 写本地状态并回调 200 |
| `Lcom/nvshen/chmp4/d;->Z()V` | 写本地状态并跳过 expiry/token 门禁；`:cond_2e` 起的原 shell 启动体保留 |

本地状态值：

```text
remain      = 0x7fffffff
now         = 0x0
ns          = 0
expiredTime = 0x3bb2cc3d800  (4102444800000，2100-01-01T00:00:00Z)
token       = "OFFLINE-BUILD-2027"
```

`d.b0`、`d.f`、`d.Z` 三处分别主动写入本地状态，因此即使未进入设置页，`d.Z()` 也不依赖之前网络下发的字段。

### 3.1 明确未修改的方法

以下方法与行为保持原始反编译逻辑：

- `SplashActivity`（包括 `<clinit>`、`I()` 的 su 请求方式）；
- `t2.w.f()` 的 `PATH` 扫描与 su 返回；
- `d.i()` 的 `ProgressDialog` 工厂；
- `d.v()` 的到期时间计算；
- `MainActivity.M()` 的自动更新检查；
- `MainActivity.onResume()` 的 `crashReport` 调用；
- 其余 UI、布局、图标、资源和 camera pipeline。

构建脚本不再包含 `t2.w.f`、`SplashActivity`、`d.i`、`d.v`、`MainActivity.M`、`MainActivity.onResume` 的补丁。

## 4. CHMP4-1364 原生补丁

输入 SHA-256：`fa378837282b8b5f8436e5e977cc2bf443c7c4953b5fae4b5b48eaf3d7e3dd37`。

`curlHttpPost` 入口 `0x3848b8`：

| VA | 原指令字 | 新指令字 | 新文件字节 | 含义 |
|---:|---:|---:|---|---|
| `0x3848b8` | `d10303ff` | `10000041` | `41000010` | `adr x1, 0x3848c0`，固定 JSON 指针 |
| `0x3848bc` | `a9077bfd` | `17fffab1` | `b1faff17` | `b 0x383380`，构造 `std::string` |
| `0x3848c0` | 原 curl 函数体 | — | 见证据 | 固定 JSON 载荷 |

固定 JSON（NUL 结尾）：

```json
{"code":200,"remain":2147483647,"now":0,"rc":"x","salt":"x","allow":"1"}
```

替换后不执行 `curl_global_init`、不创建 `Curl_easy`、不做 DNS。原 URL 仍可能残留在不可达数据区，正常 `play` 路径不会传入 CURL。

## 5. libCHMP4-1364.so 原生补丁

输入 SHA-256：`810f7f82b0033bc4c91f5f8afa534e75df60626dfabbd69a0a2630ddc23bb629`。

| VA | 原指令字 | 新指令字 | 新文件字节 | 含义 |
|---:|---:|---:|---|---|
| `0x21a74` | `a9ba7bfd` | `52800020` | `20008052` | `mov w0,#1` |
| `0x21a78` | `a9016ffc` | `d65f03c0` | `c0035fd6` | `ret` |
| `0x1f12c` | `f94037e0` | `4a160294` | `9402164a` | `eor w20,w20,w22` |
| `0x1f130` | `90000368` | `14000006` | `06000014` | `b 0x1f148`，跳过 32 字节 token 复制/释放 |
| `0x1d5e4` | `5400028a` | `14000014` | `14000014` | `b 0x1d634`，跳过原生倒计时拒绝路径 |

原 helper 会从第三参数做 Base64/RSA 解密，返回 24-bit code 和 32 字节输出，transaction 6 再把输出复制到全局 `g_token`。当前实现：

- helper 返回 1；
- transaction 6 保留 `g_initTime/g_timeBase/g_expire` 时间记账和成功回复，但跳过 token 复制；
- 帧处理绕过时长比较，`g_token` 保持全 0，单字节 XOR 掩码为 0。

`verify_status(100,200)` 仍按原逻辑计算，期望 `300`；`verify_init` 只判断非 0，不受补丁影响。

## 6. 签名与当前产物

- 移除旧 v1 `META-INF/*.SF/*.RSA/MANIFEST.MF`；
- 使用与输入样本相同的 AOSP testkey 重新做 APK Signature Scheme v2；
- 未修改 `AndroidManifest.xml`、包名、versionCode、versionName；
- `resources.arsc` 保持 `STORED` 且 4 字节对齐；
- 输出 APK：`dist/stage1/com.telegram.a1064-2.0.40-offline.apk`
  - 大小：`20,695,097` 字节
  - SHA-256：`96d12d48733af5211efdbdfa68140d8fa7418020ce3b3cd7ffaf703f0ed35184`
  - v2 content digest：`158d3cb513dada642fa3bed84b0e0699c52589689fd110156a8558291d9e8086`
  - `classes.dex` SHA-256：`6b272a72d0650ca4bcbf6d129a8ce5e68b45b7a4a8c487acda15355c34d46262`
  - `classes.dex` 大小：`2,267,552` 字节
  - `CHMP4-1364` 输出 SHA-256：`771fc7af190df6393c0648adbbebf933c61a2e5fccec893a1abcf1d00f961a84`
  - `libCHMP4-1364.so` 输出 SHA-256：`f1fc5491ee318cceda4e2dd2aa0c0c4f08fdaa8b6b53943ebf374e9c512061df`

构建证据见 `dist/stage1/build_evidence.json`。`smali 2.5.2` 重新组装 DEX 可能出现字节布局差异，因此不宣称 bit-for-bit reproducible；以当前提交的 APK 与证据为准。当前验证器 `55/55 checks passed`。

## 7. 已知边界

1. **仅 arm64**：只替换 `assets/bin64/CHMP4-1364` 与 `libCHMP4-1364.so`；bin32 未改。
2. **未真机验证**：ADB 当前没有设备；UI、Root 授权、注入和帧替换尚未在本构建上运行。
3. **保留 Root 依赖**：`chmp4.sh` 的 `kill cameraserver`、`inject`、`magiskpolicy`、`setenforce` 仍要求 root。
4. **保留原版网络功能**：自动更新与 `crashReport` 未改；阶段一不承诺“零网络”，只移除卡密/心跳验证路径。
5. **`g_token=0`**：帧处理里的 XOR 掩码变为 0；静态逻辑一致，仍需真机确认视频帧格式。
6. **原版 `ProgressDialog` 行为保留**：Android 16 上可能复现原有的 `BadTokenException`；阶段一不擅自替换。
7. **阶段二未接入**：卡密/心跳服务器、更新、反检测/伪装等将在阶段一真机通过后按 [ROADMAP.md](ROADMAP.md) 对齐。
