# 逆向资料归档分支

旧 `main` 中的反编译内容统一保存在分支：

**https://github.com/cjxbgu-wq/HEIJIZHALEI-112/tree/reverse-analysis**

包含：

- `apk/base.apk.1` 原始样本与全量解包；
- `decompiled/smali` 2,255 个类、JADX Java 阅读视图、NMMP 146 方法还原；
- `native` ELF 清单、mini-symbols、关键函数反汇编；
- `dynamic` 真机取回的运行时 SO 与明文 chmp4.sh；
- `docs/PSEUDOCODE.md`、`CAMERA_HOOK_LAYERS.md`、`FACE_RECOGNITION_BYPASS.md` 等原分析；
- 去卡密构建脚本与旧产物。

主分支 `main` 现在以真实 Android 工程（`app/`、Gradle、CI）为主体，不再包含反编译源码树或全量解包。

分支中的旧 APK 是修复 Root 之前的历史版本；真机请优先使用主分支 `prebuilt/` 的两个修复包。

