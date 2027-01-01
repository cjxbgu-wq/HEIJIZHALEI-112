# 构建、签名与复核

## 1. 依赖

- Python 3.10+（本机验证用 Python 3.13）
- Java 8+（本机用 Temurin JRE 17；`smali` 2.5.2 即可）
- Python 包：`cryptography`（签名/验签）、`androguard`（DEX 结构检查）
- 仓库已带：
  - `tools/vendor/smali-2.5.2.jar`
  - `keys/testkey.pk8`、`keys/testkey.x509.pem`（样本原签名 AOSP testkey）
  - 还原后的 `decompiled/smali/` 与原始 `apk/base.apk.1`

不需要 Android SDK、Gradle 或联网下载依赖。

```bash
python -m pip install cryptography androguard
```

## 2. 一条命令重建 APK

在仓库根目录执行：

```bash
python tools/build_offline_apk.py \
  --smali-jar tools/vendor/smali-2.5.2.jar \
  --out-dir dist/stage1
```

若 `java` 不在 PATH，或在 Windows 上想指定 JRE：

```powershell
python tools\build_offline_apk.py `
  --smali-jar tools\vendor\smali-2.5.2.jar `
  --java "C:\path\to\jdk-17\bin\java.exe" `
  --out-dir dist\stage1
```

脚本步骤：

1. 复制 `decompiled/smali` 到输出目录下的临时 `build-work/smali`；
2. 按方法名替换 3 个 Smali 文件（`NativeUtil`、`d`、`MainActivity`）；
3. 用 `smali-2.5.2` 组装 `classes.dex`；
4. 从 `native/apk_assets/` 读取原始 `bin64`，写入 AArch64 补丁；
5. 重新组装 APK ZIP：替换 `classes.dex` + 2 个 arm64 文件，移除旧 v1 签名；
6. 重新用样本相同的 AOSP testkey 做 APK Signature Scheme v2 签名；
7. 写 `dist/stage1/build_evidence.json`（输入/输出哈希、补丁字节、DEX 哈希、v2 digest）。

输出：

```text
dist/stage1/com.telegram.a1064-2.0.40-offline.apk       ← 可安装文件
dist/stage1/offline-unsigned.apk                        ← 签名前中间产物
dist/stage1/build_evidence.json
```

> 新增 `--keep-work` 可保留 `dist/stage1/work/`：完整打补丁后的 Smali、`classes.dex` 和 native overlay，便于复查。

### 关于文件哈希

`smali 2.5.2` 对同一份源码多次组装时，DEX 的调试信息/布局可能出现字节级差异（功能等价），所以 APK 不是 bit-for-bit reproducible。  
**请以当前提交的 `dist/stage1/build_evidence.json` 与 APK 为准**；校验脚本会核对两者一致，而不是拿另一个旧构建的哈希做比较。

## 3. 自检

```bash
python tools/verify_offline_build.py
```

检查项（本机 45/45 通过）：

- 样本 APK SHA-256 未变；
- 输出 ZIP CRC、673 个条目（旧 v1 三件套已移除）；
- `resources.arsc` 未压缩且 4 字节对齐；
- APK v2 signing block：
  - AES/签名算法 OID 为 `0x0103`（RSA-PKCS1-v1_5 + SHA-256）；
  - `signed_data` 的 RSA 签名通过；
  - 分块内容摘要与 `signed_data` 中的 digest 相同；
  - signer 公钥与证书公钥相同，证书为样本的 AOSP testkey；
- DEX 2,255 个类、无 native 方法；`d.b0/f/Z/i/v`、`MainActivity.M/onResume`、`NativeUtil.classesInit0` 均有 Dalvik code；
- Native 补丁字与 `build_evidence.json` 一致；
- 输出包名 `com.telegram.a1064`、versionName `2.0.40`、versionCode `20329`。

## 4. 安装到真机（设备连接后执行）

```bash
adb devices -l
adb install -r dist/stage1/com.telegram.a1064-2.0.40-offline.apk
```

签名证书与原始包相同，正常情况下可直接覆盖安装；若设备上已有别的 key 重签版本，系统会要求先卸载，届时备份好数据再处理。

启动：

```bash
adb shell am start -n com.telegram.a1064/com.nvshen.chmp4.SplashActivity
```

关键观测：

```bash
adb logcat -c
adb logcat -v time | grep -Ei "mp4Camera|BadToken|AndroidRuntime|CHMP4|HOOK"
```

期望路径：

1. 若手机 root 通道可用，通过 Root 门后进入 `MainActivity`；
2. 不再因 `ProgressDialog` 出现 `BadTokenException`；
3. 不弹出卡密服务器失败；
4. 设置页输入任意 7 个字符以上并激活，显示 2100 年到期；
5. `d.Z()` 启动 `chmp4.sh initchmp4`，再启动 `CHMP4 play`；
6. `CHMP4 play` 不再请求 `kkpo.top/camera/refresh`；
7. 注入成功后，Cameraserver 中加载 `libCHMP4.so`，Hook 接管 Camera 输出。

断开 root 通道时，Splash 的 su 路径提示属于原版 UI，不代表去卡密失败。

## 5. 本轮验证边界

- 构建/签名/静态检查全部通过：`45/45`。
- **真机安装、Root 注入和相机替换未在本轮执行**：ADB 当前无设备（`adb devices` 为空，PnP 无 Android 设备，LAN `5555` 不可达）。
- 32 位原生库未改，详见 [LICENSE_REMOVAL.md](LICENSE_REMOVAL.md) §7。
- 设备恢复后按 §4 补做，才能把“无卡密 APK 可用”从静态结论升级为运行结论。

