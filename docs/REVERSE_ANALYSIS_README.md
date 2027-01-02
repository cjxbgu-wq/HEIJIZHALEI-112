> 历史资料：这是加入 Stage 1 之前的逆向仓库首页，链接已按 `docs/` 位置修正。当前项目首页见 [README.md](../README.md)。

# com.telegram.a1064 2.0.40 APK 逆向工程

**Video Virtual Camera · NMMP DEX-VM 还原 · CHMP4 cameraserver 注入链 · Android 16 真机核验**

![APK](https://img.shields.io/badge/APK-2.0.40%20%2F%2020329-1f6feb)
![DEX](https://img.shields.io/badge/DEX-2255%20classes-00599c)
![NMMP](https://img.shields.io/badge/NMMP-146%2F146%20restored-2ea043)
![Native](https://img.shields.io/badge/ELF-13%2F13%20parsed-8957e5)
![Runtime](https://img.shields.io/badge/runtime%20SO-6%2F6%20matched-2ea043)
![Device](https://img.shields.io/badge/device-OnePlus%20PKR110%20%2F%20Android%2016-ff9800)

> 样本：`base.apk.1`，20,735,784 字节  
> SHA-256：`89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48`  
> 包名：`com.telegram.a1064` · 内部命名空间：`com.nvshen.chmp4` · 显示名：`video virtual camera`

本项目是**离线、可复核的整理仓库**：保留 APK 全量解包文件、完整 Java/Smali 反编译、146 个 NMMP 还原方法、13 个 ELF 的结构清单/核心函数反汇编、真机运行时 SO 与解密后的 `chmp4.sh`，并附一键校验脚本与中文报告。原安装包未被修改，动态验证用克隆包已从设备卸载。

---

## 结论先行

| 问题 | 结论 | 证据 |
|---|---|---|
| 有几个 DEX？ | **只有 1 个**真实 `classes.dex`，APK 中没有第二个隐藏 DEX | [解包清单](../apk/unpack_manifest.json) / [DEX 索引](../manifest/apk_entries.tsv) |
| 壳是什么？ | **NMMP dex-vm** 把 55 个类的 146 个方法移入 `libnmmp.so`；**CHMP4** 是商品自身的注入/播放引擎，不是外层 DEX 壳 | [恢复摘要](../decompiled/nmmp/recovery_summary.json) / [恢复方法表](../manifest/recovered_methods.tsv) |
| 146 个方法是否全部还原？ | **146/146** 有 Dalvik code，还原后仅剩 `NativeUtil.classesInit0(I)V` 一个 native 注册入口 | [DEX](../decompiled/nmmp/classes_restored.dex) / [校验脚本](../tools/verify_recovery.py) |
| SO 是否加密？ | 13 个 ELF（含 `assets/sh`、两套 CHMP4/ShadowHook/代理库、NMMP 4 库）均可直接解析；**未发现加密 SO 容器** | [ELF 清单](../native/elf_inventory.tsv) |
| 真正加密的资产？ | `assets/chmp4.sh`：13,376 个十六进制字符 → 6,688 字节密文 → **6,686 字节明文脚本** | [明文脚本](../dynamic/runtime_arm64/decoded_chmp4.sh) / [解密器](../tools/decode_chmp4_emu.py) |
| 运行时选择了哪套 SO？ | 64 位 cameraserver 路径：`CHMP4-1364` + `libCHMP4-1364.so` + 两套 64 位 hook 库；与 APK 资产逐字节一致 | [运行时清单](../dynamic/runtime_manifest.tsv) |
| 真机表现？ | Android 16 可启动到 `MainActivity`，但原包在 `ProgressDialog` 处触发 `BadTokenException`；这是应用自身兼容性缺陷 | [崩溃摘录](../dynamic/evidence/logcat_original_crash_excerpt.txt) |
| 核心功能？ | 激活卡密校验、设备绑定、选本地 MP4 / RTMP-HTTPS-RTSP 源，root/SELinux 开关后注入 `cameraserver`，用 ShadowHook 替换相机预览与拍照帧 | [分析报告](../docs/APK_ANALYSIS_REPORT.md) / [原生调用链](../docs/NATIVE_CALL_CHAIN.md) |

---

## 全链路总览

```mermaid
flowchart TD
    A["MyApplication.onCreate<br/>NMMP classesInit0"] --> B["SplashActivity<br/>权限 / su 路径检测"]
    B --> C["MainActivity<br/>三栏 UI：home / preview / settings"]
    C --> D["R(): 解包 assets 到 cache<br/>sh + chmp4.sh + 64 位 CHMP4 套件"]
    D --> E["d.b0() / d.f(code)<br/>POST https://kkpo.top/camera/device<br/>/camera/useTimeCode"]
    E --> F["JSON: code, remain, now, token, ns, expiredTime"]
    F --> G["d.Z(): 检查 token / 到期时间"]
    G --> H["sh cache/sh cache/chmp4.sh initchmp4 ..."]
    H --> I["chmp4.sh<br/>关 SELinux → magiskpolicy → 杀 cameraserver<br/>→ 复制 /data/camera → CHMP4 inject → CHMP4 play"]
    I --> J["cameraserver 进程<br/>libhookProxy.so → dlopen libCHMP4.so → main_hook"]
    J --> K["libCHMP4: initCameraHook<br/>ShadowHook CameraHardware/Camera2/Camera3/ANativeWindow"]
    I --> L["k.c() Binder 客户端<br/>服务名来自 SharedPreferences(nservice)"]
    L <--> M["Video2CameraService<br/>l1l1l1::onTransact"]
    M <--> N["CHMP4 播放器<br/>解码 MP4/H264 → 帧缓冲"]
    K --> O["相机预览 / 取证帧被虚拟帧替换"]
    I --> P["10 秒守护 daemonchmp4<br/>cameraserver 重启后自动重注入"]
```

---

## 仓库结构

```text
.
├── README.md
├── apk/
│   ├── base.apk.1                     # 原始样本（未修改）
│   ├── AndroidManifest.readable.xml
│   ├── decoded_resources/             # JADX 解码资源（manifest/res/assets）
│   ├── full_unpack/                   # 651 个文件（Windows 大小写唯一）
│   ├── case_collisions/               # 25 个与同目录文件仅大小写不同的条目
│   ├── case_collision_map.tsv         # 大小写冲突映射
│   └── unpack_manifest.json
├── decompiled/
│   ├── jadx/                          # 还原 DEX 的完整 Java 源码（1221 个 .java）
│   ├── smali/                         # 还原 DEX 的完整 Smali（2255 个 .smali）
│   └── nmmp/                          # classes_restored.dex、映射、方法体、统计
├── native/
│   ├── apk_assets/                    # 13 个 ELF（原 APK 内路径）
│   ├── disassembly/                   # main_hook / onTransact / decode / autoRunFunc
│   ├── symbols/                       # mini-debugdata 全量函数符号
│   ├── elf_inventory.tsv
│   └── dynsym_functions.tsv
├── dynamic/
│   ├── runtime_arm64/                 # 真机拉取的 6 个运行时文件 + 解密脚本
│   ├── installed_lib_arm/             # 设备上已安装的 libnmmp / libnmmvm
│   ├── runtime_manifest.tsv
│   └── evidence/
├── manifest/                          # 恢复方法表、APK 条目、哈希、链路证据
├── docs/
│   ├── APK_ANALYSIS_REPORT.md         # 完整逻辑与特色分析
│   ├── RECOVERY_VERIFICATION.md       # 解包/还原/动态核验方法与数据
│   └── NATIVE_CALL_CHAIN.md           # Binder、Shell、ShadowHook 调用链
└── tools/
    ├── verify_recovery.py             # 一键校验
    └── decode_chmp4_emu.py            # Unicorn 还原 chmp4.sh 解密器
```

---

## 核心产物入口

| 产物 | 说明 |
|---|---|
| [classes_restored.dex](../decompiled/nmmp/classes_restored.dex) | 2,267,960 字节，2255 个类，146/146 方法还原；SHA-256 `39159cc8…e4775c25` |
| [恢复方法表](../manifest/recovered_methods.tsv) | 55 个类、146 个 `(class, method, signature, entry, thunk, resolver)` 绑定 |
| [chmp4.sh 明文](../dynamic/runtime_arm64/decoded_chmp4.sh) | 6,686 字节，含 SELinux、设备信息采集、注入、播放、守护、崩溃上报全流程 |
| [运行时清单](../dynamic/runtime_manifest.tsv) | 6 个运行时文件与 APK 资产一一对应，全部 `byte_identical=true` |
| [libCHMP4 main_hook 反汇编](../native/disassembly/libCHMP4-1364.main_hook.asm) | `main_hook → initCameraHook` 的实际入口与 hook 注册前序 |
| [Binder onTransact 反汇编](../native/disassembly/libCHMP4-1364.onTransact.asm) | 原生端交易分发（0..9），与 Java `k.java` 的 0..5 对应 |
| [libhookProxy autoRunFunc 反汇编](../native/disassembly/libhookProxy-1364.autoRunFunc.asm) | 注入后如何加载 `/data/camera/libCHMP4.so` 并调用 `main_hook` |
| [完整分析报告](../docs/APK_ANALYSIS_REPORT.md) | 逐层逻辑、API、Binder 协议、功能特色、隐私/安全发现 |
| [恢复验证说明](../docs/RECOVERY_VERIFICATION.md) | 每一步命令、数量、哈希、限制与复核方式 |

---

## 反编译重点

### 1. Java 层核心类

- [`com.nvshen.chmp4.d`](../decompiled/jadx/com/nvshen/chmp4/d.java)：全局单例与网络层；`https://kkpo.top`、`/camera/device`、`/camera/useTimeCode`、token/expiry 解析、执行 `sh chmp4.sh`。
- [`com.nvshen.chmp4.SplashActivity`](../decompiled/jadx/com/nvshen/chmp4/SplashActivity.java)：权限、su 路径、等待 shell/root 回调。
- [`com.nvshen.chmp4.MainActivity`](../decompiled/jadx/com/nvshen/chmp4/MainActivity.java)：三栏 UI、解包资产、检测 `cameraserver` 位数、自动更新。
- [`com.nvshen.chmp4.k`](../decompiled/jadx/com/nvshen/chmp4/k.java)：Binder 客户端，`transact 0..5`。
- [`com.nvshen.chmp4.i`](../decompiled/jadx/com/nvshen/chmp4/i.java)：播放器回调 Binder（字符串 toast / 分辨率回调）。
- [`com.nvshen.chmp4.m`](../decompiled/jadx/com/nvshen/chmp4/m.java)：设置页，激活、播放/停止、悬浮窗动作、旋转/镜像/分辨率、二维码。

### 2. 原生层符号

`libCHMP4-1364.so` 的 `.gnu_debugdata` 仍保留 363 个函数符号（`CameraHook.cpp`、`Vedio2CameraService.cpp`），包括：

- `main_hook @ 0x1c9f0 → b initCameraHook @ 0x1784c`
- `CameraHardwareInterface_setParameters_hook`、`CameraHardwareInterface_setPreviewWindow_hook`、`CameraHardwareInterface_stopPreview_hook`
- `Camera2Client_setParameters_hook`
- `Camera3Device_initializeCommonLocked_hook`、`Camera3Device_disconnect_hook`
- `Camera3OutputStream_returnBufferCheckedLocked_hook` 与 `...13_hook`
- `CameraClient_dataCallback_hook`、`CameraThreadState_getCallingUid_hook`
- `ANativeWindow queueBuffer / dequeueBuffer`
- `l1l1l1::onTransact (0x1eccc)` 与 `l1llll1lllll1ll::decode (0x207e0)`

完整函数表见 [mini symbols](../native/symbols/libCHMP4-1364.mini_symbols.tsv) 与 [dynsym functions](../native/dynsym_functions.tsv)。

---

## 快速校验

```powershell
cd "C:\Users\admin\Desktop\安卓相机源码\com.telegram.a1064-2.0.40-reverse"
python tools\verify_recovery.py
```

校验项覆盖：样本哈希、ZIP 完整性、676 条目全量解包、2255 个 Smali 文件、2255 个 DEX 类、146/146 方法 code、剩余 native 方法仅 `classesInit0`、13 个 ELF 的哈希与 ELF 头、6 个运行时文件的逐字节一致、明文脚本 SHA-256 与关键函数标记、文档/工具存在性。

> **Windows 大小写冲突说明**：APK 的 676 个文件中有 25 对路径仅大小写不同（如 `res/AA.xml` 与 `res/aA.xml`）。在 Windows 上 `full_unpack/` 只能保留每对中的一个，另外 25 个精确保留于 `case_collisions/`；两处并集恰好恢复 676 个条目且逐字节一致。`apk/base.apk.1` 与 `case_collision_map.tsv` 可复核完整映射。

重新计算 `chmp4.sh`：

```powershell
python tools\decode_chmp4_emu.py `
  --sh dynamic\runtime_arm64\sh `
  --input dynamic\runtime_arm64\chmp4.sh `
  --output dynamic\runtime_arm64\decoded_chmp4.sh
```

依赖：Python 3、`androguard`、`pyelftools`、`unicorn`、`capstone`（`pip install pyelftools unicorn capstone androguard`）。`decode_chmp4_emu.py` 直接调用 `sh` 内部真实解码函数偏移 `0x30bc`，不重写密码算法。

---

## 动态核验摘要

- 设备：OnePlus PKR110，Android 16 / API 36，`arm64-v8a`，构建 `PKR110_16.0.2.400(CN01)`。
- 原包已安装版本 2.0.40；ADB 拉取的安装包与样本 SHA-256 完全一致；旧版 32 位 ABI 目录包含 `libnmmp.so`、`libnmmvm.so`。
- 原包直接启动后进入 `MainActivity`，随即在 `MainActivity.X` 的 `ProgressDialog` 触发 `BadTokenException`（Android 16 兼容性问题）。
- 为读取运行时释放文件，使用**独立包名克隆副本**并在应用自身复制逻辑后调用只读复制钩子，将 cache 输出到外部 files 目录；获取后已卸载克隆包。未改动原包，未调用任何提权 App。
- 运行时实际选择 **64 位** `CHMP4-1364` 套件（尽管 APK 的 `primaryCpuAbi` 为 `armeabi-v7a`），6 个文件与静态资产逐字节一致。

---

## 边界说明

1. **原生层为符号级 + 反汇编级分析**，不是完整 C 伪代码还原；`onTransact` 各分支的原生 payload 语义仅重建了与 Java 客户端对应的部分。
2. `CHMP4` 可执行文件中存在 `frida`、`ptrace`、`/proc/self/maps` 字符串，属于**静态字符串级发现**，未做反调试行为的动态触发验证。
3. 32 位 `assets/bin/CHMP4-1032` 路径未在真机执行；运行时由 `N()` 检测到 64 位 `cameraserver` 后选择了 64 位套件。
4. 原包在 Android 16 的启动崩溃点属应用自身 `Dialog` 使用问题；`chmp4.sh` 的 `magiskpolicy`、`nvsu`、`setenforce` 依赖 root 环境，本仓库未执行破坏性命令。
5. 本仓库是样本分析与保护机制研究产物；没有对第三方服务器发起激活、绕过或攻击请求。

详细分析见 [APK_ANALYSIS_REPORT.md](../docs/APK_ANALYSIS_REPORT.md)。
