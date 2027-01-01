# APK 分析报告：`com.telegram.a1064` 2.0.40

> 中文名（界面）：`video virtual camera`  
> 内部命名空间：`com.nvshen.chmp4`  
> 样本：`base.apk.1` · 20,735,784 字节 · SHA-256 `89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`  
> 验证设备：OnePlus PKR110（Android 16 / API 36，arm64-v8a）  
> 配套： [README](../README.md) · [恢复校验](RECOVERY_VERIFICATION.md) · [原生调用链](NATIVE_CALL_CHAIN.md)

---

## 1. 一句话结论

这是一款**需要 Root、面向虚拟摄像头替换的安卓工具**：Java 层负责卡密激活、设备采集、UI 与远端更新；`chmp4.sh` 负责临时关闭 SELinux、向 `cameraserver` 注入 `libhookProxy.so`、启动 `CHMP4 play` 并守护重注入；`libCHMP4.so` 通过 ShadowHook 挂钩 Camera1/Camera2/Camera3/ANativeWindow，把播放器解码出的帧写入相机输出缓冲。  
APK 只有 **1 个真实 DEX**，但该 DEX 有 **146 个方法被 NMMP dex-vm 虚拟化**；加密的核心文本资产是 **`assets/chmp4.sh`**（16 字节分组自定义加密），不是 SO。

---

## 2. 样本身份与保护层

| 项目 | 值 |
|---|---|
| 包名 | `com.telegram.a1064`（伪装成 Telegram 包名，和 Telegram 官方 `org.telegram.messenger` 不同） |
| versionName / versionCode | `2.0.40` / `20329` |
| min / target / compileSdk | 25 / 30 / 31 |
| 入口 Application | `com.nvshen.chmp4.MyApplication` |
| 入口 Activity | `com.nvshen.chmp4.SplashActivity`（exported，LAUNCHER） |
| 其余 Activity | `com.nvshen.chmp4.MainActivity`（非导出，singleTop，竖屏）、`com.journeyapps.barcodescanner.CaptureActivity` |
| 签名 | AOSP testkey（CN=Android, O=Android, OU=Android）；v1 + v2 + v3 + padding pair |
| 权限 | INTERNET、ACCESS_NETWORK_STATE、CAMERA、ACCESS_FINE_LOCATION、READ_MEDIA_VIDEO、READ/WRITE_EXTERNAL_STORAGE、SYSTEM_ALERT_WINDOW |
| No. of DEX / ELF | 1 DEX（2255 类） / 13 ELF |

保护结构不是单层壳，而是三层：

1. **NMMP dex-vm**：把业务方法转为 `libnmmp.so`/`libnmmvm.so` 中的 native 虚拟化方法；DEX 内保留 `NativeUtil.classesInit0`。
2. **CHMP4 套件**：`assets/bin*/CHMP4-*` 与 `libCHMP4`、`libshadowhook`、`libhookProxy` 是应用自身的注入/播放/相机 Hook 引擎；它们不是 DEX 壳。
3. **加密脚本 + 运行期安全操作**：`assets/sh` 解密 `assets/chmp4.sh`；脚本用 `setenforce 0`、`magiskpolicy --live`、`/sbin/su` 包装、注入 `cameraserver` 等 root 侧操作。

NMMP 还原结果：**55 个类，146/146 方法** 已恢复为 Dalvik code；唯一剩余 `native` 是 `NativeUtil.classesInit0(I)V` 这个纯注册入口。因此没有“尚未还原的虚拟化业务方法”。完整统计见 [恢复校验](RECOVERY_VERIFICATION.md)。

---

## 3. 启动与初始化逻辑

### 3.1 `MyApplication.onCreate`

- NMMP 静态块 `NativeUtil.classesInit0(40)` 触发类/方法注册。
- 设置应用私有字段 `b = "Harvey"`（仅标记字符串）。
- `k2/o.b(this)` 初始化应用级工具；
- 还原后的代码显示没有其他业务逻辑；初始化失败会直接抛出 `NoSuchMethodError`/`UnsatisfiedLinkError`（当 NMMP 库被移除时可见）。

### 3.2 `SplashActivity`

- 读取 `READ_EXTERNAL_STORAGE`；无权限时先请求。
- `I()`：
  - 从 `getPreferences(0)` 的 `"p"` 读取用户指定的 `su` 路径；存在时把它加入 `PATH`，并在文件名非 `su` 时执行 `s2.b.i(file.getName())`（支持类似 `nvsu` 的包装名）。
  - `s2.b.K(callback)` 调用 root/shell 库；回调 `J()` 中若 `bVar.M()` 为 false，则弹出 **“Unable to obtain root privileges / Please enter su path”** 对话框。
  - root 可用时，临时 `setenforce 0` 检查 `getenforce`，并切换回 `setenforce 1` 验证；失败时 Toast 提示“run setenforce fail, this phone may not support!”；随后进入 `MainActivity`。
- 权限/初始化期间调用 `Runtime.exit(0)` 重启 Activity（`K()`）。

### 3.3 `MainActivity`

- `N()`：通过 `s2.b` 执行 `file /system/bin/cameraserver`；若输出含 `64-bit`，调用 `d.B().R(64)` 将后续版本/位数参数切到 64。
- `onCreate`：
  - 绑定 `d.B().S(this)`；
  - 加载底部三栏：`home`（`r2.g`，索引页）、`preview`（`r2.a`，预览/说明页）、`settings`（`m`，设置与操作页）；
  - 首次进入（`d.B().r()==null`）时执行 `R()` 解包与 `O(0)` 初始化网络；
  - 若 `N()` 将 `R()` 设置到 64 位，则 `Q()` 会优先尝试 `bin64/CHMP4-1664` 之类文件名并逐级回退，直到命中 `bin64/CHMP4-1364`（本样本实际结果）。
- `R()` 解包顺序：
  - `sh`、`chmp4.sh` 原样复制到 `cache/`；
  - 依次尝试 `assets/bin64/CHMP4-<androidVer><abi位>`、`libCHMP4.so`、`libshadowhook.so`、`libhookProxy.so`；Android 版本从 16 递减，ABI 位由 `q()` 决定（MainActivity 检测到 64 位 cameraserver 后为 64）；找不到时 `Q()` 递归版本号递减；
  - `chmod +x cache/sh`；执行 `whoami` 并写日志。
- `O(i)` / `M()`：请求 `/camera/device` 与 `/camera/<pkg>.txt` 做初始化和更新检查；下载 APK 时 `ProgressDialog` 显示进度，完成后执行 `pm install -t <apk>`。
- `onResume` 调用 `k.c().b()`（重新取 Binder 服务）和 `d.B().l("crashReport")`（触发脚本上报 tombstone）。
- `onPause` 直接 `finish()`。

---

## 4. 界面与功能地图

### 4.1 三栏结构

- **home**：首页/说明页（`r2.g`）。
- **preview**：预览页（`r2.a`），用于展示界面/视频来源。
- **settings**：设置与操作页（`com.nvshen.chmp4.m`，`SettingsFragment`）。

### 4.2 设置页 `m`

`m.java` 的核心行为（行号基于 [decompiled/jadx/com/nvshen/chmp4/m.java](../decompiled/jadx/com/nvshen/chmp4/m.java)）：

| 功能 | 代码/资源证据 |
|---|---|
| 本地 MP4 列表 | `d.m()` 执行 `find /sdcard/DCIM/ -iname "*.mp4"` 与 `find /sdcard/Movies/ -iname "*.mp4"` |
| 手动 MP4 路径 | 弹窗输入后 `d.j(path)` 执行 `chmp4.sh testmp4 <path>`；返回非 0 时提示文件不存在/格式错误 |
| 远程源 | 接受 `rtmp://`、`https://`、`rtsp://` 开头 URL，要求 `k.d() & 255` 显示已替换后才允许播放；传给 `k.c().g(url)` |
| 启动/停止播放 | `k.c().k(1)` / `k.c().k(0)`；结果为空时提示 `camera connect fail` |
| 替换/恢复正常相机 | `k.c().d()` 轮询；`d.Z()` 调 `initchmp4`；`d.Q()` 调 `resetCamera` |
| 分辨率/格式 | 选择列表写入 `CHMP4WIDTH`、`CHMP4HEIGHT`、`CHMP4PREVIEWFORMAT=yuv420sp`，并用 `h(filter)` 通知 Binder |
| 旋转 | 旋转 1: `transpose=2`；2: `transpose=1`；0: 不处理 |
| 水平/垂直镜像 | `hflip` / `vflip`（0/1/2 状态循环） |
| 悬浮窗开关 | 请求 `SYSTEM_ALERT_WINDOW`；主界面 `A1()` 添加悬浮视图 `r2.d`，`B1()` 移除 |
| 激活状态/到期时间 | 每 2 秒 `r1()` 刷新；`w1()` 将 `expiredTime` 格式化 `yyyy-MM-dd HH:mm`，过期红色、有效绿色；未激活显示 `inactivated` |
| 设备 ID 二维码 | `x1()` 用 ZXing 生成 128×128 QR，内容为 `d.s()` 返回的设备 ID |
| 根状态 | 调用 `k.c().l()`；`m` 中 `l()<0` 弹失败 |
| 强制停止/关闭悬浮窗等 | 多个 `n2.e.a<Button>` 处理器，配合 `m` 的弹窗确认 |

设置页也调用 `k.c().l()` 来检测 root 状态并用 `checkSu` 的结果（252/251）设置一个 Switch；这对应 shell 脚本中 `nvsu` 存在性检测与 `/sbin/su` 包装切换。

### 4.3 悬浮控制窗

`m.y1()` 弹出的悬浮菜单（字符串资源）包括：

- **do you want to play now?**（仅当画面卡住时使用）
- **do you want to force stop play now?**（强制停止播放）
- **horizontal flip / vertical flip / rotate 90°**
- **switch between replacement camera and original camera**
- **close floating window**

这些按钮最终落到 Binder 的 `g()/h()/k()/i()/j()` 或 `d.Z()` 重置流程。

---

## 5. 激活、卡密与设备绑定逻辑

### 5.1 服务器

- 基址常量：`https://kkpo.top`（数组两项相同，按 `f3501o % 2` 轮询；`f3501o` 在失败时递增）。
- 设备注册：`POST /camera/device`，表单为 `d.t()`。
- 卡密兑换：`POST /camera/useTimeCode`，表单为 `d.t() + "&code=" + code`。
- 服务器响应 JSON（`d.java` 的 `H`/`L` 处理）：

| 字段 | 类型 | 用途 |
|---|---|---|
| `code` | int | 业务状态码，200 成功 |
| `remain` | int | 剩余时长/点数（原字段名） |
| `now` | int | 服务器时间戳 |
| `token` | String | 授权串，传给 `initchmp4` |
| `ns` | int | 服务端参数（原字段名，未在 Java 侧展开解释） |
| `expiredTime` | long | 到期时间；`d.Z()` 与 `System.currentTimeMillis()` 比较 |
| `error` | String | 失败原因（默认 `unknow`） |

Java 侧只在 `token.length()>5` 时更新 `remain`，并在 `Z()` 要求 `token.length()>=10`、未过期，否则 Toast `the cdkey expired or not activated`。实际有效期/扣减逻辑在服务端与原生播放侧，客户端仅保存并在每次播放时携带 `remain/now/token`。

### 5.2 设备信息采集（`getDeviceInfo`）

脚本采集并拼入表单/User-Agent 的字段：

```text
v=1
cpu, release, brand, model, kernel, versionName
androidId, serialno, iccid, imsi, spn, branch, sdkInt
gsmiemi, mac, btmac
imei1, imei2
deviceId, loc, cs
```

- `imei1/imei2`：`getIMEISlot 0/1`，临时 `setenforce 0` 后 `service call iphonesubinfo 4/3` 读取（SDK≥30 用 4，否则 3），再用 `awk/sed` 清理。
- `loc`：`dumpsys location` 的最后已知位置字段。
- `cs`：`file /system/bin/cameraserver` 的 5th 字段（架构信息）。
- `deviceId`：`settings get secure android_id`。

这说明卡密是**设备绑定**的，且应用会把高敏感设备标识（IMEI/IMSI/ICCID/序列号/MAC/Android ID/位置）上传到 `kkpo.top`。代码中未见“不上传”或仅本地校验的分支。

### 5.3 自动更新

- `MainActivity.M()`：GET `/camera/<packageName>.txt?cur=<versionName>`。
- 返回两行：第 1 行新版本号，第 2 行下载 URL（必须以 `http` 开头）。
- 下载到应用可写目录后，通过 shell 执行 `pm install -t <apkpath>`；没有可见的签名/哈希校验，安装走系统包管理器校验。

---

## 6. 核心替换链路

### 6.1 Java → Shell

`d.Z()` 的完整逻辑：

1. 检查 `expiredTime < System.currentTimeMillis()` 与 `token.length() < 10`。
2. 读取 cache 路径 `cache/`，准备 `remain/now/token/mp4file/filterstr`。
3. 执行 `pgrep -f initchmp4 -L 9` 清理旧进程。
4. 调用 `x()` 构造环境变量前缀（可选代理、`policybin=supolicy`、`MYUA`、`URLINDEX`）。
5. 执行：

```sh
sh cache/chmp4.sh initchmp4 <remain> <now> <token> <path_or_url> <filterstr>
```

6. shell 输出经 `s2.b.f` 回调，最终 `a0()` 关闭 loading；`eVar.a()==0` 时 Toast `replace camera success` 并 `k.c().b()` 刷新 Binder，否则提示 `replace camera failed:<code>`。

其他相关命令：

| Java 方法 | 执行命令 |
|---|---|
| `s()` | `cache/sh cache/chmp4.sh getDeviceId` |
| `t()` | `cache/sh cache/chmp4.sh getDeviceInfo` |
| `j(str)` | `cache/sh cache/chmp4.sh testmp4 <str>` |
| `l(str)` | `cache/sh cache/chmp4.sh <str>`（例如 `checkSu`） |
| `Q()` | `cache/sh cache/chmp4.sh resetCamera` |
| `Z()` | `cache/sh cache/chmp4.sh initchmp4 ...` |

### 6.2 Shell 脚本侧（明文脚本已恢复）

完整明文见 [`decoded_chmp4.sh`](../dynamic/runtime_arm64/decoded_chmp4.sh)，关键行：

| 行号 | 内容 |
|---:|---|
| 1–8 | `CURRENT_DIR=$(pwd)`、取 `fname/remain/now/token/mp4file/filterstr`、`chmod +x $CURRENT_DIR/CHMP4` |
| 10–34 | `getIMEISlot`/`getDeviceId`：SELinux 开关、IMEI、android_id |
| 35–47 | `fixedPolicy`：`magiskpolicy --live` 放宽 cameraserver/system_server 的规则 |
| 48–73 | `getDeviceInfo`：设备标识与位置采集 |
| 74–78 | `resetCamera`：杀 CHMP4/cameraserver/initchmp4 |
| 79–100 | `checkSu`/`toggleSu`：检查 `nvsu`，写 `/sbin/su` 包装 |
| 150–224 | `initchmp4`：复制库到 `/data/camera`、杀 cameraserver、注入、启动 `CHMP4 play`、启动守护 |
| 109–149 | `daemonchmp4`：10 秒循环检查 `/proc/$cmpid/maps` 的 `libCHMP4`，必要时重注入/重启 play |
| 225–233 | `coreDumpReport`：上传 tombstone 前 50 行到 `https://mp4vcam.xyz/camera/test` |

`initchmp4` 中的实际命令：

```sh
chown root:root "$CURRENT_DIR/CHMP4"
chmod 700 "$CURRENT_DIR/CHMP4"
# 检查三库；fixedPolicy；复制到 /data/camera
cp -rf $CURRENT_DIR/libCHMP4.so $camerasodir/libCHMP4.so
cp -rf $CURRENT_DIR/libshadowhook.so $camerasodir/libshadowhook.so
cp -rf $CURRENT_DIR/libhookProxy.so $camerasodir/libhookProxy.so
chown -R cameraserver:cameraserver $camerasodir
kill $(pgrep cameraserver)
sleep 5
injectcmd="$bin inject -so $camerasodir/libhookProxy.so -p "
$injectcmd $cmpid >>/data/local/tmp/h.log 2>&1
# 检查 maps 中出现 libCHMP4
setenforce 0   # 仅在 Enforcing 时
nohup $bin play $remain $now $deviceId $token $mp4file $filterstr >>/data/local/tmp/h.log 2>&1 &
daemonchmp4 "$injectcmd" "$playcmd" &
```

### 6.3 注入与 Hook

- `libhookProxy.so: autoRunFunc`：
  1. `dlopen("/data/camera/libshadowhook.so", RTLD_NOW)`
  2. `dlopen("/data/camera/libCHMP4.so", RTLD_NOW)`
  3. `dlsym(handle, "main_hook")`
  4. 调用 `main_hook()`
- `main_hook`（`0x1c9f0`）实际是 `b initCameraHook`（`0x1784c`）。
- `initCameraHook` 用 ShadowHook 挂钩的符号包括：
  - `CameraHardwareInterface_setPreviewWindow` / `setParameters` / `stopPreview`
  - `Camera2Client_setParameters`
  - `Camera3Device_initializeCommonLocked` / `disconnect`
  - `Camera3OutputStream_returnBufferCheckedLocked`（两个变体）
  - `CameraThreadState_getCallingUid`
  - `CameraClient_dataCallback`
  - `ANativeWindow::queueBuffer` / `dequeueBuffer`
- `libCHMP4` 还导入 `GraphicBuffer::from/lock/unlock/lockYCbCr`、`libyuv`、`libjpeg`、`CameraParameters` 等，并在 `CameraHook.cpp` / `Vedio2CameraService.cpp` 中实现 Hook 与 Binder 服务。

更细的 Binder 交易表和反汇编索引见 [原生调用链](NATIVE_CALL_CHAIN.md)。

### 6.4 帧替换路径（由符号与调用关系确认）

1. `CHMP4 play` 侧读取本地 MP4 或网络流，视频解码得到帧（相关库/导入：`libmediandk`/`MediaCodec`、`libjpeg`/`libyuv`、`libmedia`、`libssl` 等）。
2. 播放器把帧交给 `libCHMP4` 的 `l1llll1lllll1ll::decode` / `FrameBuffer` / `Queue<BufferHolder>` 等缓冲管理路径。
3. Camera Hook 在 `CameraHardwareInterface`、`Camera2Client`、`Camera3Device`、`Camera3OutputStream` 或 `ANativeWindow` 的返回/入队点截获相机帧缓冲。
4. 通过 `GraphicBuffer::lock/lockYCbCr` + `libyuv` 把虚拟帧写入目标 YUV/RGBA 缓冲，再由原相机路径返回给预览/拍照/编码消费者。
5. 应用侧通过 Binder 客户端 `k` 和回调 `i` 控制播放、切换原/虚拟相机、查询尺寸与状态。

对帧格式（YUV420sp/NV12、RGBA、JPEG）的精确逐指令分支未在本次交付中完整反编译，但 `CHMP4PREVIEWFORMAT=yuv420sp`、`libyuv`/`libjpeg` 导入、`setColorFormat`/`decode` 符号与 Hook 面都指向该路径。

---

## 7. 网络、隐私与安全特征

### 7.1 明确的远端端点

| 端点 | 方法 | 触发点 | 数据 |
|---|---|---|---|
| `https://kkpo.top/camera/device` | POST 表单 | `d.b0()` → `d.O()` | 设备信息 `d.t()`（含 IMEI/IMSI/Android ID/位置等） |
| `https://kkpo.top/camera/useTimeCode` | POST 表单 | `d.f(code)` → `d.O()` | 同上 + `code` 卡密 |
| `/camera/<packageName>.txt?cur=<version>` | GET | `MainActivity.M()` | 当前版本号 |
| `https://mp4vcam.xyz/camera/test` | POST 文本 | `chmp4.sh::coreDumpReport` | tombstone 前 50 行 + 设备信息 User-Agent |

- `network_security_config` 信任 `system` 和 `@raw/local` 自定义 CA，并对 `xnxj.xyz` 放开明文流量。
- `C()` 返回空字符串，代理配置实际未启用（历史遗留的 `http/socks` 解析仍在 `A()` 中）。
- 包名/显示名与内部 `com.nvshen.chmp4` 不一致，提示该 APK 可能经过改名/伪装发布；AOSP testkey 说明签名可被公开重签。

### 7.2 隐私风险

- **设备标识采集**：IMEI、IMSI、ICCID、Android ID、序列号、Wi-Fi MAC、蓝牙 MAC、位置。
- **系统级修改**：临时 `setenforce 0`、`magiskpolicy --live`、写 `/sbin/su`、杀/注入 `cameraserver`、守护循环。
- **更新链**：下载后直接 `pm install -t`，未见应用层签名校验/版本哈希校验；信任 HTTPS 服务器，但若服务器或设备网络不可信，存在更新劫持面。
- **崩溃上报**：自动上传 tombstone（可能含进程内存片段/路径/模块地址）到 `mp4vcam.xyz`。
- **权限面**：请求位置、相机、悬浮窗、读写存储、媒体视频读取；与虚拟摄像头功能部分相关，但位置与 IMEI/IMSI 采集明显超出最小必要。

### 7.3 保护与弱点

| 保护 | 说明 | 局限/弱点 |
|---|---|---|
| NMMP dex-vm | 146 个方法虚拟化，55 个类 | 可通过 Unicorn 语义还原（本仓库 146/146） |
| 自定义脚本加密 | `sh` + hex + 16 字节分组 | 算法内嵌于 `sh`，可通过 Unicorn 直接调用 `0x30bc` |
| ShadowHook 注入 | `libhookProxy` 加载 `libCHMP4` + `main_hook` | 依赖 root；`/data/camera` 路径固定，易观测 |
| SELinux 操作 | 运行期 `setenforce 0/1`、`magiskpolicy` | 强依赖设备策略；Android 16 上部分命令无权限时直接失败 |
| 守护循环 | `daemonchmp4` 检查 `/proc/<pid>/maps` | 10 秒轮询 + `/data/local/tmp/h.log` 明文日志 |
| AOSP testkey 签名 | v2/v3 完整 | 公开测试密钥，不提供发布级身份保证 |
| 字符串/反调试迹象 | CHMP4 含 `frida`/`ptrace`/`/proc/self/maps` 字符串 | 仅在字符串级确认，未验证实际检测逻辑 |

---

## 8. Android 16 真机表现

- 原包（未修改）在 OnePlus PKR110 / Android 16 上能完成壳/NMMP 加载并进入 `MainActivity`；启动约 19 秒后在 `MainActivity.X` 的 `ProgressDialog.show()` 处崩溃：

  ```text
  android.view.WindowManager$BadTokenException: Unable to add window -- token ... is not valid; is your activity running?
      at android.app.Dialog.show(Dialog.java:370)
      at com.nvshen.chmp4.MainActivity.X(Native Method)
      at com.nvshen.chmp4.MainActivity.L(Unknown Source:0)
      at com.nvshen.chmp4.MainActivity$b.run(Native Method)
  ```

- 说明：这是 Android 16 上由后台回调/失效 Activity token 引发的 UI 兼容性问题，不是 APK 无法装载或 NMMP 还原失败。
- 应用 `targetSdk=30`、`compileSdk=31`，使用了较旧的 Dialog/BottomNavigation/存储权限模型；在 Android 16 上 `SYSTEM_ALERT_WINDOW`、通知、媒体权限、`setenforce`、`magiskpolicy`、`/sbin` 只读挂载等行为都更严格。
- 动态提取使用独立克隆包 `com.telegram.a1064.audit`（改包名 + 还原 DEX + 提取钩子），从设备拉取到 6 个运行时文件；详见 [恢复校验](RECOVERY_VERIFICATION.md#6-真机动态核验)。克隆包已卸载，原包仍在设备上且哈希未变。

---

## 9. 产品特色小结

1. **本地视频替换**：从 DCIM/Movies 扫描 MP4，或手动输入绝对路径；原生播放器负责解码。
2. **远程流注入**：接受 `rtmp://`、`https://`、`rtsp://` 流地址，把远程视频作为虚拟相机源。
3. **完整相机 Hook 面**：覆盖 Camera1/Camera2/Camera3 的参数、预览、返回缓冲与 Surface 队列，目标是兼容不同 Android 厂商相机路径。
4. **Root + SELinux 自适应**：脚本按 `getenforce` 开关安全策略，用 `magiskpolicy --live` 放宽 cameraserver 规则，支持 `nvsu` 包装。
5. **自恢复**：`daemonchmp4` 每 10 秒检测 `cameraserver` 中是否仍加载 `libCHMP4`，掉线自动重注入并重启播放器。
6. **卡密/设备绑定/到期**：远端 `/camera/useTimeCode` 返回 token/remain/now/expiredTime，客户端只做形态与到期检查，真正授权由服务端与原生播放共同参与。
7. **悬浮控制窗**：播放/强制停止、旋转、水平/垂直镜像、虚拟/真实相机切换、关闭窗口，操作均有独立 Toast/确认提示。
8. **二维码设备 ID**：`x1()` 使用 ZXing 把设备 ID 生成 128×128 QR，便于卡密购买/绑定流程。
9. **自动更新与崩溃上报**：检查 `/camera/<pkg>.txt` 后 `pm install -t`；每 10 秒守护之外，在 `onResume` 触发 tombstone 上传到 `mp4vcam.xyz`。
10. **多层虚拟化与加密**：NMMP dex-vm + 自定义脚本加密 + ShadowHook，提高静态分析成本，但没有把 SO 本身加密。

---

## 10. 交付清单

| 交付 | 位置 |
|---|---|
| 原始样本 | [`apk/base.apk.1`](../apk/base.apk.1) |
| 676 条目全量解包 | [`apk/full_unpack/`](../apk/full_unpack) |
| 可读 Manifest / 解码资源 | [`apk/AndroidManifest.readable.xml`](../apk/AndroidManifest.readable.xml)、[`apk/decoded_resources/`](../apk/decoded_resources) |
| 还原 DEX + NMMP 映射/方法体/统计 | [`decompiled/nmmp/`](../decompiled/nmmp) |
| 完整 Java 反编译 | [`decompiled/jadx/`](../decompiled/jadx) |
| 完整 Smali（2255 个类） | [`decompiled/smali/`](../decompiled/smali) |
| 13 个 ELF + 符号/反汇编 | [`native/`](../native) |
| 运行时 64 位文件 + 解密脚本 | [`dynamic/runtime_arm64/`](../dynamic/runtime_arm64) |
| 设备上已安装 NMMP 库 | [`dynamic/installed_lib_arm/`](../dynamic/installed_lib_arm) |
| 哈希/方法表/条目表 | [`manifest/`](../manifest) |
| 一键校验脚本 | [`tools/verify_recovery.py`](../tools/verify_recovery.py) |
| 解密器 | [`tools/decode_chmp4_emu.py`](../tools/decode_chmp4_emu.py) |

---

## 11. 限制与未验证项

- 未对 `kkpo.top` 或 `mp4vcam.xyz` 发起任何请求；卡密服务端逻辑、实际有效期和远端返回不在样本内。
- 原生层未输出完整 C 伪代码；`libCHMP4` 的 `onTransact` 全部 10 个分支、`decode` 的完整算法细节未逐条重建。本报告只使用可核对的符号、导入、字符串和 Java 调用点，未把推测写成事实。
- `CHMP4` 中 `frida`/`ptrace`/`/proc/self/maps` 仅做字符串扫描，未做反调试触发测试。
- 真机运行时选择 64 位套件；32 位 `CHMP4-1032` 路径未执行，但已完整提取和解析。
- 原包在 Android 16 上的 `BadTokenException` 是实际观察到的应用缺陷；不同厂商系统/旧版本 Android 的行为可能不同。
- NMMP 还原后的 JADX Java 输出存在 4 个反编译告警/错误；完整 Smali 与 DEX 均已校验，Java 仅作为阅读视图。

详细的可复核数据见 [恢复校验](RECOVERY_VERIFICATION.md) 与 [`manifest/chain_evidence.json`](../manifest/chain_evidence.json)。
