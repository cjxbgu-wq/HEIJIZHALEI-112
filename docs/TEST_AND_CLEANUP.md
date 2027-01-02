# 验证状态与清机说明

## 1. 已完成

- GitHub Actions `Build clean source APK`：run `53121828387`，`Build release` 与上传 artifact 均 `success`；
- 精简源码 release APK：`com.telegram.a1064` / 20330 / `2.0.40-offline-src`；
  - 无 `INTERNET` 权限；
  - 仅 `MainActivity` 一个组件；
  - 9,767,643 字节；
  - SHA-256 `2a803a66b4ffbefe529516e848fcb193bf626c3a38e2ce5c49afe2079371d956`；
- 原版 UI 修复包：`50/50` 静态检查，SHA-256 `71124c99c3421734aa411650eff45f93ff48d9c5de7dcc9705ffbf5a95ee774f`；
- 两个包均使用样本 AOSP testkey，可覆盖原签名包的更新安装。

## 2. ADB 当前状态

本轮多次检查：

```text
adb devices -l                 → 空
Get-PnpDevice (Android/ADB)    → 无设备
adb mdns services              → 无无线调试服务
```

因此在当前执行环境中无法安装、授权、启动、注入或做相机/人脸实测。本轮没有在手机上安装任何新包，也没有新增设备端测试文件。不能把“CI 编译成功”写成“真机功能已通过”。

## 3. 设备恢复后的验证

```bash
adb devices -l
adb install -r prebuilt/com.telegram.a1064-2.0.40-offline-original-ui-rootfix.apk
adb shell am start -n com.telegram.a1064/com.nvshen.chmp4.SplashActivity
adb logcat -c
adb logcat -v time | grep -Ei "mp4Camera|BadToken|AndroidRuntime|CHMP4|HOOK"
```

精简版同理，使用 `prebuilt/Chmp4Offline-release.apk`，启动 Activity 为 `com.nvshen.chmp4.MainActivity`。

预期：

1. Root 管理器出现 `com.telegram.a1064` 授权，允许后界面显示实际 su 路径；
2. 不再因为 10 秒超时弹出 su 路径提示；
3. 选择视频 → 启动后 `libCHMP4` 出现在 cameraserver maps；
4. 任一相机 App 的预览拿到替换视频。

## 4. 不留痕迹的清理

优先在 App 内点“停止并清理”（精简源码版有该按钮），再执行：

```powershell
powershell -ExecutionPolicy Bypass -File tools\cleanup_phone.ps1 -Uninstall
```

清理范围：

- 停止并杀掉 daemon、CHMP4、cameraserver 重启；
- 删除 `/data/camera/libCHMP4.so`、`libshadowhook.so`、`libhookProxy.so`；
- 删除 `/data/local/tmp/h.log` 与旧 vcam 临时文件；
- 清空 logcat；
- 卸载 `com.telegram.a1064`；
- 最后在 Root 管理器里移除 `com.telegram.a1064` 的授权/日志（不同管理器无法统一自动清除）。

如果 ADB shell 没有 `su` 权限，脚本会提示先在 App 内“停止并清理”；卸载 App 后其 cache/data 会随系统卸载一起删除，但 `/data/camera` 下的库需要 App 的 root 清理或手动 root shell 删除。

## 5. 当前限制

- 仅 arm64-v8a；32 位 native 未改；
- 精简版只支持本地视频，未复刻原版 RTMP/URL/设置页全部功能；
- 简化版不会自动连接任何服务器，不需要卡密；
- 本次没有实测 Root 弹窗、相机注入或人脸识别目标 App；
- 真实机器的 Root 管理器授权列表和系统日志不是本仓库可远程验证的范围，清机脚本只能在设备可访问时执行。

