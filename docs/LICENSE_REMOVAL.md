# 去卡密改造记录（Stage 1）

## 1. 目标与范围

目标 APK：`com.telegram.a1064` 2.0.40（versionCode `20329`），内部代码 `com.nvshen.chmp4`。  
输入样本 SHA-256：`89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`。  
本阶段只移除**授权验证、远端刷新、更新覆盖、崩溃上报**；不改：

- Root 获取、`su` 路径输入；
- SELinux 策略调整；
- 对 `cameraserver` 的注入、Hook 注册；
- 视频播放器、滤镜、Camera 帧替换逻辑。

当前补丁覆盖 **arm64-v8a 64 位原生套件**（`assets/bin64/*-1364*`）。32 位套件未改，见 §7。

## 2. 被移除的远端逻辑

| 功能 | 入口 | 原请求 | 本阶段 |
|---|---|---|---|
| 设备登记/设备信息 | `d.b0(e)` | `POST https://kkpo.top/camera/device` | 本地写 LicenseState，回调 `200,"{}"` |
| 卡密校验 | `d.f(code,f)` | `POST https://kkpo.top/camera/useTimeCode` | 任意满足 UI 长度检查的 code，本地成功 |
| 到期/令牌门禁 | `d.Z()` | `expiredTime`、`token.length()` 检查 | 删除两个判断，启动前写本地状态 |
| 原生刷新/“心跳” | `CHMP4 curlHttpPost` in `play` | `POST https://kkpo.top/camera/refresh` | 不创建 CURL，固定返回 200 JSON |
| 原生 RSA 签名校验 | `libCHMP4` helper `0x21a74` | RSA_verify + RSA_public_decrypt | helper 直接 `return 1` |
| 原生剩余时长门禁 | `libCHMP4` `0x1d5e4` | 实际时间 - initTime + base > expiry → 停帧 | 无条件进入有效路径 |
| APK 自动更新 | `MainActivity.M()` | 请求 `/camera/<pkg>.txt`、下载、`pm install -t` | 方法改为空实现 |
| 崩溃上报 | `MainActivity.onResume()` | `d.l("crashReport")` → `chmp4.sh coreDumpReport` → `POST https://mp4vcam.xyz/camera/test` | 删除该调用 |
| Android 16 ProgressDialog | `d.i(msg)` | 创建并 `show()` ProgressDialog | 返回 null；调用方只把它当无返回值使用 |

> 注意：`d.O()`、`d.n()` 等通用网络辅助方法仍保留在 DEX 中，未做 OS 级断网。当前主要启动/激活/更新/上报调用点已经不再调用它们；后续如新增调用，需要重新审查。

## 3. Java / Smali 修改

基线 Smali：`decompiled/smali/`（2,255 个类，NMMP 146 个方法已还原）。  
构建脚本在临时副本上做**按方法替换**，不改原始基线文件。

| 方法 | 修改 |
|---|---|
| `Lcom/nmmedit/protect/NativeUtil;-><clinit>()V` | 删除 `System.loadLibrary("nmmp")` |
| `Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V` | 从 native 改为普通空方法；146 个恢复出的 Dalvik 方法保持生效 |
| `Lcom/nvshen/chmp4/d;->b0(Lcom/nvshen/chmp4/d$e;)V` | 写本地状态并回调 200 |
| `Lcom/nvshen/chmp4/d;->f(Ljava/lang/String;Lcom/nvshen/chmp4/d$f;)V` | 写本地状态并回调 200 |
| `Lcom/nvshen/chmp4/d;->Z()V` | 本地状态初始化；保留原 shell 启动体；删除到期/token 门禁 |
| `Lcom/nvshen/chmp4/d;->i(Ljava/lang/String;)Landroid/app/ProgressDialog;` | 返回 null |
| `Lcom/nvshen/chmp4/d;->v()J` | 常量 `0x3bb2cc3d800`（2100-01-01T00:00:00Z，毫秒） |
| `Lcom/nvshen/chmp4/MainActivity;->M()V` | 空方法 |
| `Lcom/nvshen/chmp4/MainActivity;->onResume()V` | 保留 `k.c().b()`，删除 `d.l("crashReport")` |

本地状态值：

```text
remain      = 0x7fffffff
now         = 0x0
ns          = 0
expiredTime = 0x3bb2cc3d800  (4102444800000)
token       = "OFFLINE-BUILD-2027"
```

本地状态由 `d.b0`、`d.f`、`d.Z` 三处**分别主动写入**；因此即使没进入过设置页，`Z()` 也不再依赖之前网络下发的字段。

## 4. CHMP4-1364 二进制补丁

输入 SHA-256：`fa378837282b8b5f8436e5e977cc2bf443c7c4953b5fae4b5b48eaf3d7e3dd37`。  
原始 URL 字符串仍存在于二进制数据/代码中（例如 `0x62e94` 附近），但正常 `play` 分支已经不会再把它交给 CURL。

`curlHttpPost` 入口 `0x3848b8`（行内均只列指令字；文件字节为小端）：

| VA | 原指令字 | 新指令字 | 新文件字节 | 含义 |
|---:|---:|---:|---|---|
| `0x3848b8` | `d10303ff` | `10000041` | `41000010` | `adr x1, 0x3848c0`，JSON 指针 |
| `0x3848bc` | `a9077bfd` | `17fffab1` | `b1faff17` | `b 0x383380` → `std::string(const char*)` |
| `0x3848c0` | 原 curl 函数体 | — | 见下 | 固定 JSON 载荷 |

固定 JSON（NUL 结尾）：

```json
{"code":200,"remain":2147483647,"now":0,"rc":"x","salt":"x","allow":"1"}
```

调用约定已从原函数入口确认：`x0` 是作为 sret 的 `std::string*`（由调用方传入），`x1` 为 URL，`x2` 为 body。替换后不执行 `curl_global_init`、不建 `Curl_easy`、不做 DNS。

## 5. libCHMP4-1364.so 二进制补丁

输入 SHA-256：`810f7f82b0033bc4c91f5f8afa534e75df60626dfabbd69a0a2630ddc23bb629`。

| VA | 原指令字 | 新指令字 | 新文件字节 | 含义 |
|---:|---:|---:|---|---|
| `0x21a74` | `a9ba7bfd` | `52800020` | `20008052` | `mov w0,#1` |
| `0x21a78` | `a9016ffc` | `d65f03c0` | `c0035fd6` | `ret` |
| `0x1f12c` | `f94037e0` | `4a160294` | `9402164a` | `eor w20,w20,w22` |
| `0x1f130` | `90000368` | `14000006` | `06000014` | `b 0x1f148`，跳过 32 字节 token 的复制与 `free` |
| `0x1d5e4` | `5400028a` | `14000014` | `14000014` | `b 0x1d634`，跳过原生倒计时拒绝路径 |

### 5.1 `0x21a74` 许可 helper

原 helper 从第三个参数做 Base64/RSA 解密并产生：

1. 一个 24-bit 返回码；
2. 通过第 4 个参数 `char**` 返回的解密块（32 字节被复制到全局 `g_token`）。

替换为 `return 1` 后，transaction 6 handler 仍可走成功路径。`0x1f12c` 处改为跳过对 `g_token` 的复制（避免解引用未初始化指针）；因此本构建中 `g_token`（`.bss` 起始 32 字节）保持全 0，帧处理里由首字节决定的 XOR 掩码为 0。

### 5.2 原 Binder 事务 6

`libCHMP4::l1l1l1::onTransact` 支持 transaction `0..9`（`0x1eccc` 的 jump table）。其中 transaction 6 在 `0x1ee54`：

```text
remain = readInt32
now    = readInt32
dev    = readString
rc     = readString
salt   = readString
challenge = sprintf("%d-%d-%s", remain, now, dev)
code      = license_helper(challenge, rc, salt, &out)
if code:
    g_initTime = time(NULL)
    g_timeBase = now + 1672502400
    g_expire   = g_timeBase + remain
    g_token[32] = out[0:32]
    reply.writeInt32(code XOR remain)
else:
    reply.writeInt32(0)
```

`0x1d5e4` 所属的帧处理函数会在每次处理前检查：

```text
elapsed = time(NULL) - g_initTime
if elapsed + g_timeBase <= g_expire: 允许
else: 清空缓冲并返回失败
```

本构建把这个比较分支改为无条件进入允许路径。`verify_status(100,200)` 仍是 transaction 2 的整数加法；其期望的 `300` 不受补丁影响。`verify_init` 在主流程中只判断“非 0”。

## 6. 签名与产物

- 移除旧 v1 `META-INF/*.SF/*.RSA/MANIFEST.MF`；
- 使用与原始样本相同的 **AOSP testkey**（`CN=Android, OU=Android, O=Android`）重新签 APK Signature Scheme v2；
- 未修改 `AndroidManifest.xml`、包名、versionCode、versionName；
- `resources.arsc` 保持 `STORED` 且 4 字节对齐；
- 输出 APK：`dist/stage1/com.telegram.a1064-2.0.40-offline.apk`
  - size：`20,694,857` 字节
  - SHA-256：`dcd783c105019576750a5d8304790172f157c357f961a0049da00c5c8aa08ee6`
  - v2 content digest：`6ab03b9688109eeb00ce5a803fd34de2bfbc0bd80b9ec1e1033a0c16ff2375fe`
  - `classes.dex` SHA-256：`535a54985ceefb0560e4560993001129cbd98f9ca4a0619b31c3c3fc5c08bf56`
  - `CHMP4-1364` 输出 SHA-256：`771fc7af190df6393c0648adbbebf933c61a2e5fccec893a1abcf1d00f961a84`
  - `libCHMP4-1364.so` 输出 SHA-256：`f1fc5491ee318cceda4e2dd2aa0c0c4f08fdaa8b6b53943ebf374e9c512061df`

完整字节级证据见 `dist/stage1/build_evidence.json`。  
**构建不是 bit-for-bit reproducible**：同一脚本连续运行会得到功能一致但 `classes.dex` 布局/调试信息顺序不同的 DEX，因此 APK 哈希会变。上面的哈希对应当前提交的 APK。校验脚本会核验该 APK 的 v2 签名/摘要、ZIP 对齐、DEX 结构、Native 字节和样本哈希；`45/45 checks passed`。

## 7. 已知边界

1. **仅 arm64**：本阶段只替换 `assets/bin64/CHMP4-1364` 与 `libCHMP4-1364.so`。`assets/bin/` 的 32 位版本仍含原始验证逻辑，APK 仍同时携带它们；在 32 位 cameraserver 设备上应用会选择 `bin32`，不属于本阶段的去卡密范围。当前目标设备（OnePlus PKR110 / Android 16 / arm64）使用 `bin64`。
2. **仍未去除 Root 依赖**：`chmp4.sh` 的 `kill cameraserver`、`inject`、`magiskpolicy`、`setenforce` 都要求 root。
3. **未做网络抓包**：设备 ADB 在构建校验阶段不可用，无法在本轮重新抓包确认零连接；静态补丁已阻断所有启动/激活/更新/上报调用点。
4. **未动态验证帧注入**：由于设备不可用，Camera Hook、活体识别和实际帧内容尚未在新 APK 上验证。
5. **`g_token` 全 0 的行为变化**：它使帧处理中的单字节 XOR 变为无操作；静态逻辑一致，但需要在真机上确认目标相机格式下不会出现依赖该值的旧帧/格式假设。

