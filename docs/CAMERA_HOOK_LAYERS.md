# 相机 Hook 层级：从 App 到 cameraserver

## 1. 一句话结论

它不是 Java `Camera2` 包装 Hook，也不是 Frida/Xposed Hook。  
它通过 root 向 **`cameraserver` 进程注入 `libCHMP4.so`**，在 Native Camera Service 内部用 ShadowHook 做 inline hook，拦截 Camera1/Camera2/Camera3 与 Surface/GraphicBuffer 路径，再把播放器的视频帧写进相机输出缓冲。

## 2. 分层图

```text
┌────────────────────────────────────────────────────────────┐
│ 普通 App：Camera1 / Camera2 / CameraX / ML Kit / 人脸 SDK │
│   └─ 只调用 Android 标准 Camera API                        │
├────────────────────────────────────────────────────────────┤
│ Binder：ICameraService / ICameraDevice / ICameraDeviceSession│
├────────────────────────────────────────────────────────────┤
│ cameraserver（native C++）                                  │
│   ├─ Camera1: CameraClient → CameraHardwareInterface       │
│   ├─ Camera2: Camera2Client → Camera3Device                │
│   ├─ Camera3: Camera3Device → Camera3OutputStream          │
│   └─ Buffer: ANativeWindow / GraphicBuffer                 │
│                    ▲                                        │
│                    │ ShadowHook inline hook                 │
│   libCHMP4-1364.so（注入 cameraserver，main_hook）         │
│                    ▲                                        │
│   CHMP4 play ──(Binder Video2CameraService / 回调)──┘      │
│   ├─ FFmpeg 解码 mp4/URL                                    │
│   ├─ MediaCodec / libjpeg / libyuv                          │
└────────────────────────────────────────────────────────────┘
             ▲
             │ root: kill/restart cameraserver + inject ptrace
             │ chmp4.sh / CHMP4 inject / libhookProxy
        App 进程 & shell
```

## 3. 注入启动链（实际文件与符号）

1. `MainActivity.R()` 把 `assets/bin64/` 四个文件复制到 App cache：`CHMP4`、`libCHMP4.so`、`libshadowhook.so`、`libhookProxy.so`。
2. `d.Z()` 执行 `chmp4.sh initchmp4`。
3. 脚本把 `libCHMP4.so`、`libshadowhook.so`、`libhookProxy.so` 复制到 `/data/camera/`，`chown cameraserver:cameraserver`，杀掉并重启 `cameraserver`。
4. `CHMP4 inject -so /data/camera/libhookProxy.so -p <cameraserver pid>` 注入。
5. `libhookProxy-1364.so` 的 `autoRunFunc`：

   ```text
   dlopen("/data/camera/libshadowhook.so")
   dlopen("/data/camera/libCHMP4.so")
   fn = dlsym(libCHMP4, "main_hook")
   fn()
   ```

6. `libCHMP4-1364.so`：
   - `main_hook` @ `0x1c9f0`：`b initCameraHook`
   - `initCameraHook` @ `0x1784c`，size `4340`：注册 ShadowHook 的各个 inline hook。
7. `CHMP4 play` 启动本地 Binder 服务 `Video2CameraService`，并运行 `Player`。
8. `daemonchmp4` 每 10 秒检查 `cameraserver` 的 `/proc/<pid>/maps` 是否含 `libCHMP4`，被系统重启后重新注入。

## 4. Hook 面

以下地址均为 `libCHMP4-1364.so` 中 VA，64 位套件。

| 层级 | Hook 符号 | 地址 | 作用 |
|---|---|---:|---|
| Camera1 硬件接口 | `CameraHardwareInterface_setPreviewWindow_hook` | `0x198dc` | 捕获/接管预览目标 |
| Camera1 硬件接口 | `CameraHardwareInterface_setParameters_hook` | `0x1ae38` | 修改或响应相机参数 |
| Camera1 硬件接口 | `CameraHardwareInterface_stopPreview_hook` | `0x1a620` | 停止预览时清理/切换状态 |
| Camera1 回调 | `CameraClient_dataCallback_hook` | `0x193ac` | 拦截 preview callback 数据 |
| Camera2 客户端 | `Camera2Client_setParameters_hook` | `0x1b598` | 修改 Camera2 参数路径 |
| Camera3 设备 | `Camera3Device_initializeCommonLocked_hook` | `0x1c620` | Camera3 初始化时挂接 |
| Camera3 设备 | `Camera3Device_disconnect_hook` | `0x1c928` | 断开时释放现场 |
| Camera3 输出流 | `Camera3OutputStream_returnBufferCheckedLocked_hook` | `0x1b970` | 在返回 buffer 时写帧（主要候选路径） |
| Camera3 输出流 | `Camera3OutputStream_returnBufferCheckedLocked13_hook` | `0x1be70` | Android 13 时代接口变体 |
| 调用方 UID | `CameraThreadState_getCallingUid_hook` | `0x19094` | 判断调用进程 UID |
| Surface 队列 | `ANativeWindow::queueBuffer` | `0x175c4` | 入队缓冲拦截 |
| Surface 队列 | `ANativeWindow::dequeueBuffer` | `0x1777c` | 出队缓冲拦截 |
| Buffer | `GraphicBuffer::from` / `lock` / `unlock` / `lockYCbCr` | 导入符号 | 将 RGBA/YUV 写入图形缓冲 |

帧格式/转换相关导入：`libyuv`（`I420ToRAW`、`I420ToNV12`、`I420ToNV21`、`I420Scale`）、`libjpeg`、`libmediandk`、`MediaCodec`。

## 5. Android 16 / OnePlus 上的现实命中点

- Java 与原生符号已确认“注册了 Camera1/2/3/ANativeWindow 多层 Hook”。
- 运行在 Android 16 的 `cameraserver` 上时，现代相机框架主要走 **Camera3 → Camera3Device → Camera3OutputStream → ANativeWindow** 链路；Camera1 的 `CameraHardwareInterface` 路径在部分设备/兼容层才可能被命中。
- 本阶段未能取得真机 `cameraserver` 运行日志（设备 ADB 在构建验证时已脱机），因此**不能把某个具体命中函数当成已动态验证的事实**。从静态符号看，最可能的帧替换点是：
  1. `Camera3OutputStream_returnBufferCheckedLocked*`
  2. `ANativeWindow::queueBuffer`
  3. 在 `GraphicBuffer::lock/lockYCbCr` 读写时完成最终覆盖

## 6. 受影响的 App 范围

所有从系统 `cameraserver` 的 Camera API 获取预览/拍照/回调解码数据的 App（Camera1、Camera2、CameraX、多数 ML Kit/厂商人脸 SDK 的相机输入）都可能拿到注入帧。  
不受影响：绕过 `cameraserver` 的硬件私有通道、TEE/StrongBox 安全相机、带硬件证明的受保护相机流。

