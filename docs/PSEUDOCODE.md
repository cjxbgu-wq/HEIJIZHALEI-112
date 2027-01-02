# 核心运行逻辑：原始基线 + 最小去卡密伪代码

> 本文件对应阶段一当前构建：只移除卡密/网络验证，保留原版 UI、Root 请求、自动更新、`crashReport` 与 `ProgressDialog`。内容按 **还原后的 Smali + JADX Java + AArch64 反汇编** 三方交叉核对；Java 仅作阅读视图，控制流以 Smali/DEX 为准。`★` 表示本阶段改动，未标记者保持原样。输入采样、异常清理和 UI 细节在必要时省略，但核心判断、调用顺序和返回值均保留。

---

## 0. 关键对象

```text
LicenseState (com.nvshen.chmp4.d，单例):
    remain: int            # 剩余时长（秒）
    expiredTime: long      # 毫秒时间戳（仅 Java UI 使用）
    now: int               # 服务器/native 用的时间基准
    token: String          # 激活令牌
    ns: int
    context: Context
    qBit: int              # 32 / 64 位资产选择，由 cameraserver 位数决定
    serviceName: String    # Video2CameraService 的随机别名
```

`d.B()` 返回该单例。`d.p()` 先复用 `"nservice"` 配置，没有则生成 `"A" + 8 位随机串`。

---

## 1. 进程启动与 Root 门

```text
MyApplication.onCreate():
    super.onCreate()
    a("Harvey")
    k2.o.b(application)
    # 原版静态块 NativeUtil.classesInit0(40) 已由 ★ 改为空操作

SplashActivity.onCreate():
    super.onCreate()
    if d.B().r() != null:                 # 同进程已有 Context
        startActivity(MainActivity)
        finish()
        return
    if READ_EXTERNAL_STORAGE 未授予:
        申请权限
        return
    init()

SplashActivity.init():
    # 读取 SharedPreferences("p").getString("p","")；若非空且路径存在，
    # 把该目录加入 PATH；若文件名不是 su，则调用 s2.b.i(name) 注册 root 程序。
    s2.b.K(callback)

SplashActivity.callback(b):
    if !b.M():                           # M()==false 表示没有 root 通道
        弹“无法获取 root / 输入 su 路径”对话框
        return
    if getenforce() == "Enforcing":
        setenforce 0
        if !("Permissive" in getenforce()):
            toast("run setenforce fail")
        else:
            setenforce 1
    startActivity(MainActivity)
    finish()
```

**这一段未改。** 去卡密不会自动去 Root 依赖；最终相机替换仍然必须在 root 环境下运行。

---

## 2. MainActivity 启动

```text
MainActivity.onCreate(savedInstanceState):
    z4 = (d.B().r() != null)             # 必须在 d.S(this) 之前读
    d.B().S(this)
    N()                                  # 检测 cameraserver，64 位则 d.B().R(64)
    super.onCreate(savedInstanceState)

    if !N(): return
    setContentView(...)
    k.c().b()                            # 绑定 Video2CameraService + 本地回调
    if !z4:
        R()                              # 从 assets 释放运行文件到 cache
        O(0)                             # ★ 本地授权，不再请求 /camera/device
    init bottom navigation...
    if z4: return
    M()                                  # 原版自动更新检查，未改

MainActivity.onResume():
    super.onResume()
    k.c().b()                            # 保留的 Binder 查询
    d.B().l("crashReport")               # 原版崩溃上报调用，未改
```

`R()` 的行为：

```text
R():
    qBit = d.B().q()                     # 32 或 64
    copy assets/sh        -> cache/sh
    copy assets/chmp4.sh  -> cache/chmp4.sh
    for name in ["CHMP4", "libCHMP4.so", "libshadowhook.so", "libhookProxy.so"]:
        Q(name, Build.VERSION.RELEASE, qBit)
            # 例如 CHMP4-1364 -> cache/CHMP4，libCHMP4-1364.so -> cache/libCHMP4.so
            # 找不到当前版本资产就把版本号逐级减 1，直到 13 左右命中
    chmod +x cache/sh
```

`O(0)` 的调用链与结果：

```text
O(0):
    d.i("...")                           # 原版 ProgressDialog 工厂，未改
    d.b0(callback)
        # ★ 见 §3；直接写本地 LicenseState，并回调 200
    callback 200 -> MainActivity.V -> runOnUiThread(b)
    b: d.a0(); if code != 200: d.M(); X(error)   # 200 时不走错误框
```

---

## 3. 卡密状态（原版）与离线替换

### 3.1 原版激活

```text
d.f(code, fVar):
    body = t() + "&code=" + code
    POST https://kkpo.top/camera/useTimeCode
    callback(code, body):
        if code == 200:
            j = JSON(body)
            if j.code == 200:
                remain = j.remain
                now = j.now
                token = j.token
                ns = j.ns
                expiredTime = j.expiredTime
                N()                      # 通知 p 表里的观察者
        fVar(code)
```

`d.Z()` 原本还要求 `expiredTime >= System.currentTimeMillis()` 且 `token.length() >= 10`，否则 Toast 后直接返回。

### 3.2 ★ 本阶段实际实现

```text
d.b0(eVar):                              # 启动时调用，原为 POST /camera/device
    remain      = 0x7fffffff             # INT_MAX
    now         = 0
    ns          = 0
    expiredTime = 4102444800000          # 2100-01-01 UTC，本机时区显示可能不同
    token       = "OFFLINE-BUILD-2027"
    N()
    eVar.a(200, "{}")

d.f(anyCode, fVar):                      # 设置页激活按钮
    同 b0 写同样的本地状态
    N()
    fVar.a(200)

d.Z():                                   # 无卡密启动注入
    先写同样的本地状态                  # ★ 删除原 expiry / token-length 两个门禁
    pgrep -f initchmp4 -L 9             # 杀旧守护入口
    cmd = format("%s%s/sh %s/chmp4.sh initchmp4 %d %d %s %s %s",
                 x(), cacheDir, cacheDir, remain, now, token, mp4Path, filter())
    s2.b.I(cmd).J(callback K)
    # K(): a0(); 成功 Toast；k.c().b() 重新绑定

d.v():                                   # 未改；返回 d.e，即上面写入的本地 expiredTime
    return this.e

d.i(msg):                                # 未改；原版 ProgressDialog 工厂
    create/show ProgressDialog
```

`remain/now/token` 仍是后续 `play` 命令和 native `verify_init` 的输入。这里不再请求 `kkpo.top`，也不依赖用户输入的卡密内容。

`m$q.onClick` 仍要求输入至少 7 个字符，然后调用 `d.f(code, callback)`。离线实现会接受任意满足长度检查的字符串；这是本阶段有意行为。

---

## 4. Java → Shell：实际启动链

```text
chmp4.sh initchmp4 remain now token mp4 filter:
    ensure CHMP4 exists && executable
    ensure libCHMP4.so / libshadowhook.so / libhookProxy.so exist in cache
    mkdir -p /data/camera
    fixedPolicy()
        magiskpolicy --live:
          allow cameraserver {shell_data_file system_data_root_file} dir/file
          allow system_server {vendor_persist_camera_prop} file
          allow cameraserver {default_android_service} service_manager
    cp cache/libCHMP4.so       /data/camera/
    cp cache/libshadowhook.so  /data/camera/
    cp cache/libhookProxy.so   /data/camera/
    chown -R cameraserver:cameraserver /data/camera
    kill $(pgrep cameraserver)           # 重启 camera 服务以注入
    kill -9 $(pgrep CHMP4)               # 清掉旧播放器
    sleep 5
    inject:
        CHMP4 inject -so /data/camera/libhookProxy.so -p $(pgrep cameraserver)
        if ! grep libCHMP4 /proc/$pid/maps: exit 10
    setenforce 0
    nohup CHMP4 play remain now deviceId token mp4 filter &
    setenforce 1
    daemonchmp4(injectcmd, playcmd) &
    exit 0
```

`daemonchmp4` 每 10 秒检查 `cameraserver` 的 `/proc/<pid>/maps`。若 `libCHMP4` 不在其中，就杀掉旧 CHMP4、重新 inject；若 hook 成功后再启动 `play`；若 `libCHMP4` 在但 CHMP4 不存在，则重启 `play`。日志写 `/data/local/tmp/h.log`。

`chmp4.sh` 的明文脚本在 [`runtime_arm64/decoded_chmp4.sh`](../dynamic/runtime_arm64/decoded_chmp4.sh)。本阶段保留 APK 中加密的 `assets/chmp4.sh`，由原版 `assets/sh` 在运行时解密，避免改变未涉及的安全/解密路径。

---

## 5. CHMP4 可执行文件：命令入口

`CHMP4` 是 ELF64 PIE。命令分派主要处理 `inject` 与 `play`，另有 `test` 等路径。

```text
main(argc, argv):
    if argv[1] == "play":
        # argv = [CHMP4, play, remain, now, deviceId, token, mp4, filter]
        remain, now, deviceId, token, mp4, filter = argv[2..7]
        url  = EncryptedString<32>("https://kkpo.top/camera/refresh")
        body = sprintf("c=%s&serialno=%s", token, deviceSerial)
        json = curlHttpPost(url, body)
            # ★ 替换为 std::string("{\"code\":200,...}")
        j = Json::parse(json)
        if j.code != 200: exit 101
        remain = j.remain
        now    = j.now
        rc     = j.rc
        salt   = j.salt
        allow  = j.allow

        before_run(); close_selinux()
        Player::getInstance()
        binder_init(null)               # 初始化 native Binder 侧
        restore_selinux()
        sleep(2)

        dev = deviceId + "-" + serial
        ret = verify_init(remain, now, dev, rc, salt)
        if ret == 0: exit 1000          # ★ 现在 ret = 1 XOR INT_MAX != 0

        if verify_status(100, 200) != 300: exit 101
        install_setCameraPreviewCb(callback_preview)
        install_setShowSizeCb(callback_size)
        Player::run()                   # 进入播放/回调循环
```

### 5.1 ★ 本地 `/camera/refresh` 替换

`curlHttpPost(out, url, body)` 的原实现进行 CURL POST。现在函数入口改为：

```asm
0x3848b8:  adr x1, 0x3848c0        ; 指向固定 JSON
0x3848bc:  b   0x383380            ; tail-call std::string(const char*)
0x3848c0:  {"code":200,"remain":2147483647,"now":0,"rc":"x","salt":"x","allow":"1"}
```

调用约定由原函数体确认：`x0` 是输出 `std::string*`，`x1` 是 URL，`x2` 是 POST body。因此这里不需要构造 `Curl`、不访问网络、不进行 DNS。

### 5.2 Binder 验证入口

`verify_init(remain, now, dev, rc, salt)` 生成 Parcel（整数 + C 字符串），执行 transaction 6，读回一个 32 位 int。返回值只用于“是否为 0”的判断，不要求等于固定值。

`verify_status(a, b)` 执行 transaction 2；`libCHMP4` 的 transaction 2 handler 只是 `return a + b`，所以 `(100,200) == 300`。

---

## 6. libCHMP4：transaction 6 的真实语义

原生入口包括 `binder_init`、`verify_init`、`verify_status` 以及 Camera hook。`onTransact` 在 `0x1eccc` 用跳转表处理 transaction 0..9。

```text
onTransact(transaction=6, in, out):
    remain = in.readInt32()
    now    = in.readInt32()
    s1     = in.readString()
    s2     = in.readString()
    s3     = in.readString()

    challenge = sprintf("%d-%d-%s", remain, now, s1)
    code, outBuf = license_helper(challenge, s2, s3)
    # 原 helper:
    #   SHA1(challenge) -> 与 s2 / s3 进入 OpenSSL
    #   内嵌 RSA 公钥，RSA_verify(...)，再 RSA_public_decrypt(..., s3, ...)
    #   从解密结果算出一个 24-bit code，并返回 outBuf（RSA 密文解密块）
    if code == 0:
        out.writeInt32(0); return

    initTime = time(NULL)
    g_timeBase = uint32(now + 0x63b05c80)   # 1672502400
    g_expire   = g_timeBase + remain
    lock(); copy 32 bytes(outBuf) -> g_token; unlock()
    out.writeInt32(code XOR remain)
```

最终状态：

- 原版在帧处理入口比较 `time(NULL) - initTime + g_timeBase` 与 `g_expire`，决定是否继续提供帧。
- 本阶段把该分支改为无条件进入有效路径（`0x1d5e4: b 0x1d634`）。
- helper 被替换为 `mov w0,#1; ret`；transaction 6 handler 跳过 RSA 结果缓冲的复制/释放（`0x1f12c: eor w20,w20,w22; b 0x1f148`），但保留时间记账和成功返回。
- 由于不再复制 helper 的 32 字节输出，`.bss` 中的 `g_token` 保持 0；帧处理里的单字节 XOR 掩码因此为 0（等价于不混淆）。

> 这是一处行为变化：原版 g_token 来自服务器签名/密文，现为确定性的 0。它不参与文件解密或播放器密钥派生；若后续真机发现帧格式异常，应优先检查这一处。

---

## 7. 播放端

```text
Player.run():
    循环等待/读取 CommandQueue
    按命令类型（入口比较 0..4 后走跳转表）分派到
    Player::onSetMp4File / onSetFilter / onSetStatus / doFFPlay 等处理路径
    用 av_gettime + usleep 控制节奏
```

`Player` 与 Camera Hook 之间通过 Binder 服务名 `Video2CameraService` 和本地回调对象交互。`libCHMP4` 收到帧/参数后写入 Camera 输出缓冲；具体 Hook 面见 [CAMERA_HOOK_LAYERS.md](CAMERA_HOOK_LAYERS.md)。

---

## 8. 本阶段改动与未改动的边界

| 位置 | 原行为 | 当前 |
|---|---|---|
| `d.b0` | `POST /camera/device` 并解析 token | ★ 本地状态 + 200 |
| `d.f` | `POST /camera/useTimeCode` 并解析卡密 | ★ 任意满足 UI 长度校验的 code → 本地成功 |
| `d.Z` | 到期/长度门禁 | ★ 直接进入 shell 启动 |
| `d.v` | 返回 `this.e`（到期时间） | **未改**；本地写入 2100-01-01 后显示该值 |
| `d.i` | 创建并显示 `ProgressDialog` | **未改** |
| `MainActivity.M` | 查询 `/camera/<pkg>.txt`，下载并 `pm install` | **未改** |
| `MainActivity.onResume` | `d.l("crashReport")` 上传 | **未改** |
| CHMP4 `curlHttpPost` 调用点 | POST `/camera/refresh` + JSON 解析 | ★ 固定 200 JSON，不建 CURL |
| libCHMP4 helper | RSA 验签 + 解密 32 字节 | ★ 直接返回 1 |
| libCHMP4 帧入口 | `remain` 秒后停止 | ★ 删除倒计时分支 |
| Root / SELinux / inject / hook | 保持 | **未改** |
| 32 位原生套件 | 保持 | **本阶段未打补丁**（见 [FEATURE_BACKLOG.md](FEATURE_BACKLOG.md)） |
