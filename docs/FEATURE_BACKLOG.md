# 下一阶段功能清单（去卡密之后）

本阶段先把“启动不依赖卡密服务器”做稳定；下面是相对于完整原版被移除、冻结或尚未覆盖的能力，按优先级列出，便于下一步逐项加回。

## 0. 当前保留的功能

- Root/SELinux 路径与 su 路径设置；
- 从本地 mp4 或 URL 播放，FFmpeg/MediaCodec 解码；
- 视频旋转、镜像、滤镜字符串传递；
- Camera1/2/3/ANativeWindow 注入与帧替换；
- 每 10 秒检查 cameraserver、被重启后自动重注入；
- Camera 状态查询/控制 Binder（`Video2CameraService`）；
- 基础设置页和其他原始 UI。

## 1. P0：发布前必须补齐

| 项目 | 现状 | 加回方案 | 验收 |
|---|---|---|---|
| 32 位 native 去卡密 | 只改 arm64，bin32 仍为原版 | 按 64 位同一语义为 `CHMP4-1032` / `libCHMP4-1032.so` 打补丁（helper、refresh、expiry、token copy），重新构建 | 32 位模拟器/设备无 `/camera/refresh`、无 RSA 依赖 |
| 真机全链路 | 构建与静态检查通过；设备脱机 | 接入 root 手机，执行 `BUILD_AND_VERIFY.md` §4；抓 `logcat` + `/data/local/tmp/h.log` | 能注入、能选择视频、目标相机看到替换帧 |
| 帧数据 Xor/g_token | 改成 0，未动态验证 | 真机检查 JPEG/YUV 帧是否正常；如果目标 App 依赖非零 XOR 密钥，改为本地确定的 32 字节并同步生产端 | 至少 Camera2 预览、JPEG 回调、拍照 3 种路径可用 |
| 无卡密后首次启动 | 新包用同版本号覆盖原包；未有真实安装记录 | 在 Android 16 真机验证 `adb install -r`、Root 门、`BadTokenException` 已消失 | 安装、Splash、MainActivity、设置页激活均通过 |

## 2. P1：原版功能恢复（可开关）

| 功能 | 原入口 | 建议实现 |
|---|---|---|
| APK 自动更新 | `MainActivity.M()` + `/camera/<pkg>.txt` | 改为 GitHub Release/自建地址；强制校验签名证书与版本号，默认关闭开关；绝不能覆盖本地已改签构建 |
| 崩溃上报 | `MainActivity.onResume()` → `chmp4.sh coreDumpReport` | 加显式同意开关；本地收集 tombstone 前 50 行；去掉 IMEI/位置等设备标识或做哈希化 |
| 远端设备登记/遥测 | `d.b0()` `/camera/device` | 仅做匿名设备统计，用户可见开关；不能重新变成启动卡点 |
| 进度提示 | `d.i()` ProgressDialog | 在 Activity 生命周期安全时用 DialogFragment / 通知替代；AsyncTask 回调后再 dismiss |
| 授权状态 UI | 设置页“激活/到期” | 离线默认已激活；后续做离线许可证导入/导出（Ed25519/本机签名），不依赖远端 |
| 恢复网络重试/代理 | `d.O()`、`d.n()` | 若未来接入自己的服务，统一网络策略、超时、代理开关；不要留下无提示的上传 |

## 3. P2：兼容性与工程化

| 项目 | 说明 |
|---|---|
| 32 位/ x86 / 不同 Android 版本资产选择 | `MainActivity.Q()` 的版本回退逻辑目前以 Release 主版本号向下找 `CHMP4-1x64` 命名；后续补动态测试矩阵 |
| Camera Hook 命中日志 | 在 `initCameraHook` 注册点输出符号解析成功/失败；便于确认 Android 16 实际命中 Camera3OutputStream 还是 ANativeWindow |
| 构建可复现性 | 研究 `smali 2.5.2` DEX 布局变化，或在发布链中对 DEX 做稳定排序；当前以哈希记录产物，不宣称 bit-reproducible |
| 自动化测试 | `tools/verify_offline_build.py` 已覆盖静态项；后续加 Android emulator/root 集成测试脚本 |
| 代码清理 | 将 `d.O/d.n/d.A` 里仍残留的远端 URL 与未用 helper 标为 dead code，或抽到“online 模块”默认关闭 |
| 32 位 `sh`/脚本 | 当前 64 位和 32 位共用脚本；需确认 `CHMP4-1032 play` 的传参与 hook 行为 |

## 4. 建议的下一步顺序

1. 接入真机，按 `BUILD_AND_VERIFY.md` §4 验证 arm64 新包能启动、无卡密、无 BadToken；
2. 跑通 root 注入 + Camera2 测试 App 的预览替换；
3. 验证 g_token=0 是否影响帧格式；如需要，按 static helper 的真实输出设计本地恒定 32 字节密钥；
4. 为 32 位套件打同样的补丁并复测；
5. 再加回“更新检查、崩溃上报、激活 UI”等可开关功能（不要重新绑到原远端服务器）；
6. 最后再写功能清单对应的实现与测试。

## 5. 非目标

- 不恢复旧服务器 `/camera/useTimeCode`、`/camera/refresh` 或 RSA 卡密离线伪造；
- 不添加绕过 Android TEE/StrongBox 系统人脸解锁的承诺；
- 不把 32 位未补丁状态当作“已完成”。

