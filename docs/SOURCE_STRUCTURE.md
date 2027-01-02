# 精简源码结构说明

## 1. 目标

`main` 只保留一个可以用 Android Studio / Gradle 直接打开的工程，不把反编译产物当作源码。旧的反编译证据保留在 `reverse-analysis` 分支。

## 2. 类职责

| 文件 | 职责 |
|---|---|
| `MainActivity.java` | 极简 UI：Root 状态、手动 su 路径、选视频、滤镜、启动、停止并清理、日志 |
| `RootShell.java` | 查找并验证 su；60 秒 Root 授权等待；用 `su -c` 运行命令；收集 stdout/stderr |
| `VcamController.java` | 把 `assets/bin64` 中的预编译 native 库和 `vcam.sh` 释放到 cache；把 SAF Uri 的复制到 `cache/chmp4/input.mp4`；构造启/停命令 |
| `assets/vcam.sh` | root 侧流程：策略、复制库、注入、启动 `CHMP4 play`、10 秒守护、SIGKILL/清理 |
| `assets/bin64` | 去卡密的 arm64 native 引擎（预编译；原 APK 中没有其 C/C++ 源） |

## 3. 运行数据流

```text
SAF picker
  └─ ContentResolver → cache/chmp4/input.mp4
MainActivity.start
  └─ VcamController.stage() → cache/chmp4/{CHMP4,libs,vcam.sh}
  └─ RootShell.run("cd cache/chmp4 && sh ./vcam.sh start ...")
        ├─ stop old daemon / CHMP4
        ├─ kill cameraserver; wait for init restart
        ├─ copy 3 libs to /data/camera; policy
        ├─ CHMP4 inject -so /data/camera/libhookProxy.so -p <pid>
        ├─ CHMP4 play 2147483647 0 <android_id> OFFLINE-BUILD-2027 <video> <filter>
        └─ sh vcam.sh daemon (every 10s)
```

停止时 `vcam.sh stop` 杀死 daemon、CHMP4、cameraserver，删除 `/data/camera` 中本项目的三个 `.so`；Java 再删 `cache/chmp4`。

## 4. Root 检测的边界

- `su` 路径只接受 **可执行** 的文件；常见目录与手动覆盖都会被加入候选。
- `su -c id` 必须输出 `uid=0` 才算成功，不把“进程成功启动”误判成 Root。
- 每次候选的等待时间为 60 秒。首次使用管理器通常只应出现一次授权弹窗。
- 若包被重装后 Root 管理器把它视为新 UID，可能需重新允许；这是管理器的行为，不是 su 路径扫描问题。
- Android 的 `su -c` 需要管理器支持标准参数；Magisk、KernelSU、APatch 都支持 `-c`。

## 5. 预编译 native 说明

原始 APK 只提供 ELF，不提供 C/C++ 工程。当前 `assets/bin64` 使用已删除网络/RSA/到期校验的补丁 ELF：

- `CHMP4-1364`：`curlHttpPost` 固定成功 JSON，native 到期分支已移除；
- `libCHMP4-1364.so`：RSA helper 返回成功、跳过 32 字节 token 复制、到期分支已移除；
- `libhookProxy-1364.so` / `libshadowhook-1364.so`：原始注入与 inline-hook 库。

因此这是一份**混合源码工程**：Java/UI/Root/脚本/构建是真正可读可改的源码；相机注入引擎因缺少厂商 C++ 源码而作为预编译依赖。没有把 Smali 伪装成 Java 源码。

## 6. 未复刻的原版功能

- 只有本地视频输入；没有 RTMP/HTTP 流和原版设置页的全面复刻；
- 没有原版的 Binder 状态 UI、二维码扫描器、自动更新、崩溃上报、设备信息收集；
- 没有 32 位 native 套件；
- 滤镜仅提供镜像与 90°/180°/270° 旋转；
- 这是一个简化的功能重建，而不是原商业 APK 的逐 UI 复刻。

