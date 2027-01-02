# 已授权 Root 仍提示“su 路径”的根因与修复

## 1. 原版的问题

原版 `t2.w.f()` 只遍历 `System.getenv("PATH")`，并在某目录找到 `su` 后返回字符串 `"su"`：

- 大多数 KernelSU / APatch / Magisk 安装并不会把自身目录放进普通 App 的 `PATH`；
- `MainActivity` 初始化时的 root 检测给 `t2.a` 的超时只有 **10 秒**，用户首次授权稍有延迟就被判失败；
- 原版 `SplashActivity.I()` 的手动 su 路径处理把**文件完整路径**追加进 PATH，而 `w.f()` 会在 PATH 项后再次拼接 `/su`；输入 `/data/adb/ksu/bin/su` 时实际检查的是 `/data/adb/ksu/bin/su/su`；
- 所有失败最终都进入“请输入 su 路径”对话框，看起来像“已经授权 Root 却仍不识别”。

## 2. 修复

### 2.1 精简源码（主分支）

`RootShell.java`：

- 先尝试手动覆盖路径，再尝试 `"su"`、环境 PATH 中的 `<dir>/su`；
- 再尝试：
  - `/data/adb/ksu/bin/su`
  - `/data/adb/ap/bin/su`
  - `/data/adb/magisk/su`
  - `/data/adb/apatch/su`
  - `/system/bin/su`、`/system/xbin/su`、`/sbin/su`、`/su/bin/su`
  - `/vendor/bin/su`、`/debug_ramdisk/su`、`/odm/bin/su`、`/product/bin/su`、`/data/local/bin/su`
  - 以及其他环境 PATH 项；
- 只有 `su -c id` 输出 `uid=0` 才接受该候选；
- 每次等待 60 秒；
- 支持界面手动输入 `su` 文件或目录。

### 2.2 原版 UI 的去卡密包

`reverse-analysis` 分支的 `tools/build_offline_apk.py` 同时修改：

- `t2.w.f()`：先找常见绝对路径，再扫描候选列表（含手动完整路径），PATH 命中时返回绝对路径；
- `SplashActivity.I()`：把手动路径的绝对路径也加入候选；
- `SplashActivity.<clinit>`：授权等待超时 `10s → 60s`；
- 保持 `d.b0/d.f/d.Z` 的离线状态逻辑不变。

静态检查 `50/50` 通过，产物见 `prebuilt/com.telegram.a1064-2.0.40-offline-original-ui-rootfix.apk`。

## 3. 仍可能失败的情况

1. Root 管理器授权其实未给到当前安装的包/UID（例如把旧包卸载重装后，管理器列表里是旧项）；
2. 管理器版本使用了不在上述候选中的 su 路径，且未把 `su` 放入 PATH；在界面填入实际路径即可；
3. 首次授权时用户未在 60 秒内点击允许；
4. `su` 需要特殊参数（非标准 `-c`）。

界面日志会打印实际尝试过的候选和 `su -c id` 的输出，用于进一步定位。

## 4. 本轮连接状态

2027-01-01 本轮多次执行 `adb devices -l` 均为空；Windows USB 设备列表也没有 Android 设备，`adb mdns` 也没有无线调试服务。因此本次修复通过了源码编译、Smali 组装和 v2 静态校验，但**未能在真机上复核**。之前测试没有在本轮留下新的手机侧文件。

