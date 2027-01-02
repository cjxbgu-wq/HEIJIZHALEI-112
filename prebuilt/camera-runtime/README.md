# Prebuilt camera runtime

这个目录不是反编译源码，也不属于 `app/src` 的 Java/资源源码树。它保存当前版本相机替换链路仍需要的预编译 native 运行时，构建时由 `app/build.gradle` 显式并入 APK 的 `assets/`。

## 内容

| 文件 | 作用 |
|---|---|
| `assets/bin64/CHMP4-1364`、`assets/bin/CHMP4-1032` | 原有注入、Binder 服务和媒体播放可执行文件 |
| `assets/bin64/libCHMP4-1364.so`、`assets/bin/libCHMP4-1032.so` | 注入 cameraserver 的相机 Hook 库 |
| `assets/bin64/libshadowhook-1364.so`、`assets/bin/libshadowhook-1032.so` | ShadowHook 内联 Hook 运行时 |
| `assets/bin64/libhookProxy-1364.so`、`assets/bin/libhookProxy-1032.so` | 注入后的入口代理 |
| `assets/sh` | 原始 shell 可执行文件 |
| `assets/chmp4.sh` | 原始替换/注入脚本 |

## 来源与状态

- 这些文件来自原始 `com.telegram.a1064` 2.0.40 APK 的运行时载荷；
- `CHMP4-1364`、`libCHMP4-1364.so` 带有阶段一离线授权补丁，来自仓库历史提交 `0b81365`，不是本次新编译生成；
- 其余二进制与原始 APK 对应文件逐字节一致，校验值见 [`SHA256SUMS`](SHA256SUMS)；
- `CHMP4-1364` 是静态链接 FFmpeg 等库的 18MB ELF 可执行文件；`libCHMP4` 是带 Android 私有 Camera/Binder 依赖的 C++ Hook 库。当前没有把它们还原成可重新编译的 native 源码。

## 为什么不能直接删除

Java 侧的 `MainActivity.R()`、`d.Z()` 和 `assets/chmp4.sh` 仍按原版流程复制并执行这些文件；直接删除会让相机替换功能失效。当前阶段保留它们是为了保持原版相机替换链路可用，不代表 native 反编译已经完成。

## 后续

如果要求仓库中完全没有 `.so`/ELF 二进制，需要单独进行 native 源码还原，或迁移到一套完整开源的 native 相机引擎；后者会改变 2.0.40 的相机替换实现，不能称为原版反编译。完整逆向资料保留在归档分支 `archive/full-tree-44fe40b`。
