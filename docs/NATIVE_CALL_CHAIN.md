# 原生调用链：Java → Shell → 注入 → ShadowHook → 帧替换

本文件把 Java 侧调用点、明文字脚本、AArch64 符号/反汇编拼成一条可核对的链。所有地址均为 ELF 文件内虚拟地址（VA），对应 64 位套件 `assets/bin64/*-1364*`。

---

## 1. 启动到注入的时序

1. **`MyApplication.onCreate()`**  
   `NativeUtil.classesInit0(40)` 触发 NMMP 绑定 55 个类的 146 个 native 方法。
2. **`SplashActivity.onCreate()` / `I()` / `J(s2.b)`**  
   检查外部存储权限；从 `SharedPreferences("p")` 读取用户自定义 `su` 路径并加入 `PATH`；调用 `s2.b.K(callback)` 初始化 shell/root 环境。  
   `bVar.M()` 为 false 时弹“Unable to obtain root privileges / Please enter su path”；否则临时 `setenforce 0` 检查并确认能恢复 `Permit`/`Enforcing`，然后启动 `MainActivity`。
3. **`MainActivity.onCreate()`**  
   - `N()`：`file /system/bin/cameraserver`；若为 64-bit，调用 `d.B().R(64)`。
   - `R()`：把 `assets/sh`、`assets/chmp4.sh` 原样复制到 `cache/`；按 Android 版本回退查找并复制 `assets/bin64/CHMP4-1364`、`libCHMP4-1364.so`、`libshadowhook-1364.so`、`libhookProxy-1364.so` 到 cache，并命名为 `CHMP4`、`libCHMP4.so` 等短名；`chmod +x cache/sh`；执行 `whoami` 记录当前身份。
   - `O(0)`：`d.B().b0()` → POST `/camera/device`，带上 `d.t()` 采集的信息。
   - `M()`：请求 `/camera/<package>.txt` 检查更新；下载后用 `pm install -t` 安装。
4. **激活/校验：`d.f(code, fVar)`**  
   POST `/camera/useTimeCode`，表单为 `d.t() + "&code=" + code`。响应 JSON 字段：
   `code`、`remain`、`now`、`token`、`ns`、`expiredTime`、`error`。  
   成功条件：`code==200` 且 `token.length()>5`（或 `<10` 时判定为未激活/过期）。`Z()` 再次检查 `expiredTime >= System.currentTimeMillis()` 且 `token.length() >= 10`。
5. **`d.Z()` 执行替换**  
   `Z()` 先 `pgrep -f initchmp4 -L 9`，然后执行（`x()` 为前置环境变量）：

   ```sh
   <cache>/sh <cache>/chmp4.sh initchmp4 <remain> <now> <token> <mp4_or_url> <filterstr>
   ```

   `mp4_or_url` 来自 `d.f3487a`（`W(path)` 设置；未选时为 `"none"`）；`filterstr` 来自 `d.w()`：

   | rotate | filterstr 片段 |
   |---|---|
   | 1 | `,transpose=2` |
   | 2 | `,transpose=1` |

   | flip | filterstr 片段 |
   |---|---|
   | 1 | `,hflip` |
   | 2 | `,vflip` |

6. **`chmp4.sh initchmp4`**  
   复制三库到 `/data/camera` → `chown cameraserver:cameraserver` → 杀 `cameraserver` → `sleep 5` → `CHMP4 inject -so /data/camera/libhookProxy.so -p <pid>` → 检查 `/proc/<pid>/maps` 出现 `libCHMP4` → 临时关闭/恢复 SELinux → 后台 `CHMP4 play <remain> <now> <deviceId> <token> <mp4file> <filterstr>` → 启动 `daemonchmp4`。
7. **`daemonchmp4`**  
   每 10 秒检查 `cameraserver` maps 是否含 `libCHMP4`；若被重启则杀残留 `CHMP4`、重注入、重启 `play`。日志追加到 `/data/local/tmp/h.log`。

---

## 2. Java 侧 Binder 客户端（`k.java`）

`k.c()` 是单例。`b()` 获取 `android.os.ServiceManager.getService(d.B().p())`；在 `getService` 前后临时 `setenforce 0/1`（Android 16 上普通应用无权限时此步仅打印失败，不影响后续重试）。服务名 `p()`：

- 优先取 `HashMap("nservice")`；
- 其次读 `SharedPreferences("nservice").getString("s","")`；
- 都不存在则生成 `A` + 8 位随机 `[a-zA-Z0-9]` 并持久化。

拿到的 `IBinder` 会注册 `i`（`Binder` 子类）作为回调。`i.onTransact`：

| code | 读取 | 行为 |
|---:|---|---|
| 0 | `int`, `String` | `o.j(string)`：Toast 显示 `string` |
| 1 | `int width`, `int height` | 格式化为 `size:%dx%d`，`o.h(...)` 提示 |

`k` 的交易表（Java 侧实际写出的 Parcel）：

| transact | 调用者 | 写入 | 读取/判断 | 业务用途（由调用点确定） |
|---:|---|---|---|---|
| 0 | `e(IBinder)` | `writeStrongBinder(callback)` | 读 int；0=success | 注册播放器回调 |
| 1 | `d()` | int `1`, int `2` | 读 int；低 8 位为替换状态（3 归一化为 1），高 8 位为播放器状态，返回合并值 | 查询“是否已替换 / 播放器是否运行” |
| 2 | `g(str)` | int `1` + String | int==0 | 设置播放源（本地路径或 `rtmp/https/rtsp` URL） |
| 2 | `h(str)` | int `2` + String | int==0 | 设置滤镜/旋转镜像串（`filterstr`） |
| 2 | `k(startStop)` | int `3` + int `0/1` | int==0 | 停止/启动播放（`0` 停，`1` 启） |
| 3 | `j(i)` | int | int→字符串 | 查询状态/结果（`m.e` 中展示返回值） |
| 4 | `l()` | int `0` | int；≥0 为成功 | 状态/存活检查（`m.l` 中 `l()<0` 弹失败） |
| 5 | `i(i)` | int | int | 整型查询（具体语义未从 Java 调用点唯一确定） |

`m.r1()` 每 2 秒轮询 `k.c().d()`：`(iD & 255)` 判断替换状态，`(iD & 65280)` 判断播放器运行状态，并刷新两个按钮的可用状态。  
原生 `libCHMP4` 的 `l1l1l1::onTransact` 在 `0x1eccc` 对 `transaction code` 做 `cmp w1,#9` 后走 10 路跳转表（0..9），说明原生服务还可能有未被 Java 客户端使用的保留交易；本仓库未完全反推全部原生分支。

---

## 3. 网络与执行参数

`com.nvshen.chmp4.d` 中的硬编码与协议：

| 名称 | 值/路径 | 用途 |
|---|---|---|
| API 基址 | `https://kkpo.top`（数组两个相同元素，轮询 `URLINDEX`） | 设备注册、卡密校验 |
| 设备注册 | `POST /camera/device` | 表单 `d.t()`；`b0()` |
| 卡密校验 | `POST /camera/useTimeCode` | 表单 `d.t() + "&code=" + code` |
| 更新检查 | `/camera/<packageName>.txt?cur=<version>` | `MainActivity.M()`；返回版本与下载 URL 两行 |
| 崩溃上报 | `POST https://mp4vcam.xyz/camera/test` | `chmp4.sh::coreDumpReport`，tombstone 前 50 行，UA 带设备信息 |

`d.x()` 构造传给 `sh` 的前置环境变量：

- `http_proxy` / `https_proxy`（`C()` 在 2.0.40 中恒返回空串，实际上为禁用）；
- `policybin=supolicy`；
- `MYUA=chmp4-<deviceId>-<package>.<versionName>-<q()>`；
- `URLINDEX=<当前轮询索引>`。

`d.E()` 的 User-Agent 格式：`chmp4-<s()>-<package>.<versionName>-<q()>`。其中 `s()` 执行 `sh chmp4.sh getDeviceId`；`t()` 执行 `getDeviceInfo`；`q()` 初始 32，`MainActivity.N()` 在 64 位 cameraserver 上改为 64。

`d.O()` / `d.n()` 使用 `https://kkpo.top` 与表单编码；`d.C()` 返回空代表此版本未启用代理配置，虽然 `A()` 仍有完整的 `http/socks` 代理解析代码（可能为历史遗留）。

---

## 4. 原生注入与 Hook 面

### 4.1 `libhookProxy-1364.so` 的入口

[`autoRunFunc.asm`](../native/disassembly/libhookProxy-1364.autoRunFunc.asm) 的逻辑（`0x1014`，132 字节）：

1. `dlopen("/data/camera/libshadowhook.so", 2)`，失败（`dlerror()!=NULL`）返回 -1；
2. `dlopen("/data/camera/libCHMP4.so", 2)`，失败返回 -1；
3. `dlsym(handle, "main_hook")`，失败返回 -1；
4. `blr` 调用 `main_hook()`；成功返回 0。

这解释了为什么必须先由 `initchmp4` 把 `libCHMP4.so`、`libshadowhook.so` 放到 `/data/camera`，再注入 `libhookProxy.so`。

### 4.2 `libCHMP4-1364.so` 入口

- `main_hook` 导出符号位于 `0x1c9f0`，反汇编只有一条：

  ```asm
  0001c9f0: b #0x1784c        ; -> initCameraHook
  ```

- `initCameraHook` 从 `0x1784c` 开始，大小 4340 字节；`.gnu_debugdata` 符号可还原它及其子函数名。
- `l1l1l1::onTransact` 位于 `0x1eccc`（1640 字节）；`l1llll1lllll1ll::decode` 位于 `0x207e0`（532 字节）。
- `.gnu_debugdata` 中源文件证据：`CameraHook.cpp`（`_GLOBAL__sub_I_CameraHook.cpp`）与 `Vedio2CameraService.cpp`（`_GLOBAL__sub_I_Vedio2CameraService.cpp`，原拼写如此）。
- Binder 描述符字符串为 `Video2CameraService`（“Video”），而源码符号为 `Vedio2CameraService`（笔误），两者可对应。

### 4.3 Hook 注册面（来自 mini-symbols）

| 目标 | Hook 符号/函数 | 预期作用 |
|---|---|---|
| Camera1 硬件接口 | `CameraHardwareInterface_setPreviewWindow_hook` `0x198dc`、`CameraHardwareInterface_setParameters_hook` `0x1ae38`、`CameraHardwareInterface_stopPreview_hook` `0x1a620` | 捕获预览窗口、参数、停止事件，接管预览/参数流 |
| Camera2 客户端 | `Camera2Client_setParameters_hook` `0x1b598` | 修改/响应 Camera2 参数 |
| Camera3 设备 | `Camera3Device_initializeCommonLocked_hook` `0x1c620`、`Camera3Device_disconnect_hook` `0x1c928` | 在初始化/断开时挂接或清理帧替换状态 |
| Camera3 输出流 | `Camera3OutputStream_returnBufferCheckedLocked_hook` `0x1b970`、`...13_hook` `0x1be70` | 在返回 buffer 时替换图像内容 |
| 进程/UID | `CameraThreadState_getCallingUid_hook` `0x19094` | 记录/识别调用方 UID（常见于权限或来源判断） |
| Camera1 回调 | `CameraClient_dataCallback_hook` `0x193ac` | 处理 preview callback 帧数据 |
| ANativeWindow | `queueBuffer` `0x175c4`、`dequeueBuffer` `0x1777c` | 拦截 Surface 队列/出队帧 |
| GraphicBuffer | `GraphicBuffer_from` / `lock` / `unlock` / `lockYCbCr`（dynsym 导入） | 读写 YUV/RGBA 图形缓冲 |

`libCHMP4-1364.so` 的 `DT_NEEDED` 包括 `libcamera_client.so`、`libbinder.so`、`libui.so`、`libshadowhook.so`、`libyuv.so`、`libjpeg.so`、`libexif.so`、`libmediandk.so`、`libmedia.so`、`libssl.so`/`libcrypto.so`，与其视频解码 + 相机缓冲替换职责一致。

### 4.4 帧数据侧

- `getHookInfo`（`0x17180`）、`getCameraParam`（`0x1ead0`）、`setColorFormat`（`libCHMP4` 导出）说明 Hook 侧维护相机参数与颜色格式。
- `l1llll1lllll1ll::decode`（`0x207e0`）与 `FrameBuffer`/`Queue<BufferHolder>` 构造、`jpegDecode` 等符号表明播放器侧输出 JPEG/位图或 YUV 帧，存入队列后由 Hook 在 `returnBufferCheckedLocked`/`queueBuffer` 时写入目标 `GraphicBuffer`。
- `g_bufferWidth` / `g_bufferHeight` 是全局缓冲尺寸（dynsym 导出，`0x8e6e8`/`0x8e6ec`）。
- 完整的 C 伪代码未重建；以上是从符号、导入和调用关系可确认的路径，不把猜测当成逐条指令结论。

---

## 5. 保护与反调试迹象

对 APK 内 13 个 ELF 与 DEX 的字符串扫描：

| 文件 | 命中字符串 |
|---|---|
| `assets/bin64/CHMP4-1364` / `CHMP4-1032` | `frida`、`ptrace`、`/proc/self/maps` |
| `classes.dex` | `xposed`、`getenforce`、`maps` |
| `libnmmp.so`（ARM/x86） | `shadowhook`、`getenforce` |
| `libshadowhook.so` | `/proc/self/maps` |

这些是静态字符串级发现；未触发/验证反调试分支，也不宣称其检测能力。可以确认的主动保护/对抗行为是：

- NMMP dex-vm 虚拟化 146 个方法；
- `chmp4.sh` 十六进制 + 自定义分组加密，`sh` 内置跳转表与噪声调用；
- 运行时切换 `setenforce 0/1`、修改 `/sbin/su`（`toggleSu`）、`magiskpolicy --live` 放宽 SELinux；
- 注入 `cameraserver` 并守护重注入；
- AOSP testkey 签名与 v2/v3 校验，但这意味着任何人都能重新签名，不能作为可信发布凭证。

---

## 6. 反汇编文件索引

- [`libhookProxy-1364.autoRunFunc.asm`](../native/disassembly/libhookProxy-1364.autoRunFunc.asm) — 完整 132 字节
- [`libCHMP4-1364.main_hook.asm`](../native/disassembly/libCHMP4-1364.main_hook.asm) — `main_hook` + `initCameraHook` 前 `0x160` 字节
- [`libCHMP4-1364.onTransact.asm`](../native/disassembly/libCHMP4-1364.onTransact.asm) — `l1l1l1::onTransact` 完整 1640 字节
- [`libCHMP4-1364.decode.asm`](../native/disassembly/libCHMP4-1364.decode.asm) — `l1llll1lllll1ll::decode` 完整 532 字节
- [`libCHMP4-1364.mini_symbols.tsv`](../native/symbols/libCHMP4-1364.mini_symbols.tsv) — 363 个函数符号
- [`dynsym_functions.tsv`](../native/dynsym_functions.tsv) — 所有 ELF 的导出/导入函数（带地址）
