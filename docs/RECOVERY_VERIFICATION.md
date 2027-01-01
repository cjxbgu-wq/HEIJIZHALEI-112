# 恢复与校验记录

本文件说明每个“已恢复/已解密/已验证”结论的来源、数量、哈希和可重复步骤。核心复核入口是 [`tools/verify_recovery.py`](../tools/verify_recovery.py)。

---

## 1. 样本与环境

| 项目 | 值 |
|---|---|
| 样本 | `base.apk.1` |
| 大小 | 20,735,784 字节 |
| SHA-256 | `89694a641f75eeca71a8e947bb515ebe9c686a3a4af84d758b8105155833fa48` |
| 设备安装包 | `/data/app/.../com.telegram.a1064/base.apk`，哈希与样本一致 |
| 设备 | OnePlus PKR110，Android 16 / API 36，`arm64-v8a`，`PKR110_16.0.2.400(CN01)` |
| JDK/JRE | Temurin JRE `17.0.21.1+2` |
| JADX | `1.5.6` |
| NMMP 还原 | `poping520/unmmp`（2027-01-01 拉取的 `main` 快照） |
| Python | `3.13.12`；`androguard 4.1.4`、`unicorn 2.1.4`、`capstone 5.0.9`、`pyelftools 0.33` |
| 其他 | `jadx.bat`；unmmp 自带 `baksmali-2.5.2.jar` / `smali-2.5.2.jar` |

解包与反编译过程均在本地隔离目录进行；原始 APK 及设备上的原安装包未做修改。

---

## 2. APK 全量解包

```text
ZIP 条目：676
解压总大小：41,243,051 字节
压缩总大小：20,651,989 字节
testzip：None
```

内容摘要：

| 类别 | 数量 |
|---|---:|
| `.dex` | 1（`classes.dex`，2,200,220 字节，DEX 035） |
| `.so`（`lib/` 与 `assets/bin*`） | 10 |
| ELF 可执行文件（`assets/sh`、`assets/bin*/CHMP4-*`） | 3 |
| 其余资源、XML、资产 | 662 |

676 个条目已全部无损保留：由于 Windows 文件系统大小写不敏感，其中 25 对路径仅大小写不同（如 `res/AA.xml` / `res/aA.xml`）；`apk/full_unpack/` 保存 651 个大小写唯一文件，`apk/case_collisions/` 保存另外 25 个精确大小写条目，两者并集与 APK 的 676 个条目逐字节一致。映射见 [`apk/case_collision_map.tsv`](../apk/case_collision_map.tsv)，文件清单与逐文件 SHA-256 见 [`manifest/apk_entries.tsv`](../manifest/apk_entries.tsv)。JADX 解码的资源和可读 Manifest 位于 [`apk/decoded_resources/`](../apk/decoded_resources) 与 [`apk/AndroidManifest.readable.xml`](../apk/AndroidManifest.readable.xml)。

签名结构：

- 证书：AOSP testkey（`CN=Android, O=Android, OU=Android`），证书 SHA-256 `a40da80a59d170caa950cf15c18c454d47a39b26989d8b640ecd745ba71bf5dc`
- Signing Block：v2（`0x7109871a`，1,844 字节载荷）、v3（`0xf05368c0`，1,856 字节载荷）、padding 对（`0x42726577`，340 字节）
- v1：`META-INF/ANDROID.RSA`、`ANDROID.SF`、`MANIFEST.MF`

> 结论：这不是一个“DEX 文件本身加密、运行时整体解密加载”的传统壳。APK 只有一个可见 DEX，但该 DEX 的部分方法被 NMMP dex-vm 虚拟化；真正的文本加密资产是 `assets/chmp4.sh`。

---

## 3. NMMP dex-vm 还原

NMMP 把 55 个类中的 146 个方法从 DEX 移到 `libnmmp.so` / `libnmmvm.so`；DEX 中仅保留 `native` 声明和 `NativeUtil.classesInit0(...)` 静态调用。APK 的 `lib/armeabi-v7a` 与 `lib/x86` 均含这两库（设备按 `armeabi-v7a` 安装）。

### 3.1 还原步骤

```powershell
python unmmp.py base.apk.1 -o unmmp_out --prefer-abi armeabi-v7a
```

`unmmp` 使用 Unicorn 模拟执行目标解释器与 resolver，恢复每个 native 方法的 Dalvik 语义和符号引用，然后重写 DEX：

```text
[*] ABI: armeabi-v7a
[*] registrar com/nmmedit/protect/NativeUtil.classesInit0: 55 calls
[*] native bindings validated: 146
[*] blobs captured: 146/146 (1 resolvers)
[*] semantic probes: 109 initial names, 147 numerical/special cases
[*] semantic opcode map: 256 values / 192 names
[*] decoded/lifted: 146/146
[*] classes.dex patched methods: 146
[*] classes assembled into 1 dex file(s)
[*] restored dex files: 1; patched: 146
```

[`recovery_summary.json`](../decompiled/nmmp/recovery_summary.json) 记录 `methods=146`、`blobs=146`、`decoded=146`、`patched=146`、`verified_bodies=146`。

### 3.2 还原后 DEX 统计

| 项目 | 值 |
|---|---|
| 文件 | [`classes_restored.dex`](../decompiled/nmmp/classes_restored.dex) |
| 大小 | 2,267,960 字节 |
| SHA-256 | `39159cc8400fcac16dafb3ecb072a60b1336cf55667ccdac09ff0723e4775c25` |
| 类数量 | 2,255（与原始 DEX 一致） |
| 方法总数 | 16,695 |
| 无 code 方法 | 855（接口/抽象/库桩方法；其中应用业务接口 4 个：`d$e/f/g/h`） |
| 剩余 native 方法 | **1 个**：`Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V` |
| 146 个已绑定方法中有 code | 146 / 146 |

按类统计（前 10）：

| 类 | 还原方法数 |
|---|---:|
| `com.nvshen.chmp4.d` | 44 |
| `com.nvshen.chmp4.m` | 13 |
| `com.nvshen.chmp4.MainActivity` | 13 |
| `com.nvshen.chmp4.k` | 12 |
| `com.nvshen.chmp4.SplashActivity` | 6 |
| `com.nvshen.chmp4.MainActivity$c` | 3 |
| `com.nvshen.chmp4.AutoFitTextureView` | 2 |
| `com.nvshen.chmp4.m$b` | 2 |
| `com.nvshen.chmp4.MyApplication` | 2 |
| `com.nvshen.chmp4.d$c` | 2 |

完整 146 行见 [`manifest/recovered_methods.tsv`](../manifest/recovered_methods.tsv)，55 个类计数见 [`manifest/recovered_classes.tsv`](../manifest/recovered_classes.tsv)。

### 3.3 反编译与 Smali

- 对还原 DEX 运行 JADX 1.5.6：生成 1,221 个 Java 文件，位于 [`decompiled/jadx/`](../decompiled/jadx)。
- `unmmp` 重写后的 DEX 再经 `baksmali-2.5.2.jar` 反汇编成功（exit 0），生成 **2,255 个 Smali 文件**，位于 [`decompiled/smali/`](../decompiled/smali)。
- JADX 会内联部分匿名类（如 `d$a/b/c` 等），因此 Java 文件数少于类数；所有 2,255 个 DEX 类都有对应 Smali 文件，校验脚本逐一检查。
- JADX 在还原 DEX 上仍报告 4 个反编译错误（CLI 日志 `ERROR - finished with errors, count: 4`）。因此 **Smali 作为权威字节码视图**，Java 作为阅读视图；DEX 结构、方法数量、code 存在性和方法体校验均通过，四个错误不代表有未恢复方法或损坏类。

---

## 4. 13 个 ELF 的完整性

清单：[`native/elf_inventory.tsv`](../native/elf_inventory.tsv)。全部 ELF 的 ELF 头、Program Header、Section Header、`.dynamic`、`.dynsym` 均可由 pyelftools 解析；未发现“缺节 / 缺 dynamic / 需要解密才可解析”的 SO。

| 路径（在 APK 内） | 架构 | 文件大小 | 说明 |
|---|---|---:|---|
| `assets/sh` | ARM32 PIE | 75,420 | 读取并解密 `chmp4.sh` 的包装 ELF |
| `assets/chmp4.sh` | 文本十六进制 | 13,376 | 加密脚本（6688 字节密文） |
| `assets/bin/CHMP4-1032` | ARM32 PIE 可执行 | 17,822,228 | 32 位注入/播放器，含 FFmpeg 等静态代码 |
| `assets/bin/libCHMP4-1032.so` | ARM32 | 428,060 | 32 位相机 Hook + Binder 服务 |
| `assets/bin/libhookProxy-1032.so` | ARM32 | 15,016 | 注入入口代理 |
| `assets/bin/libshadowhook-1032.so` | ARM32 | 74,692 | ShadowHook |
| `assets/bin64/CHMP4-1364` | AArch64 PIE 可执行 | 18,243,184 | 64 位注入/播放器（本机运行时实际使用） |
| `assets/bin64/libCHMP4-1364.so` | AArch64 | 567,104 | 64 位相机 Hook + Binder 服务 |
| `assets/bin64/libhookProxy-1364.so` | AArch64 | 10,760 | 64 位注入入口代理 |
| `assets/bin64/libshadowhook-1364.so` | AArch64 | 92,992 | 64 位 ShadowHook |
| `lib/armeabi-v7a/libnmmp.so` | ARM32 | 83,292 | NMMP 方法绑定/字节码数据 |
| `lib/armeabi-v7a/libnmmvm.so` | ARM32 | 144,248 | NMMP dex-vm 解释器 |
| `lib/x86/libnmmp.so`、`lib/x86/libnmmvm.so` | x86 | 97,312 / 251,888 | x86 备用 NMMP 套件 |

`libCHMP4-1364.so` 的 `.gnu_debugdata` 可解压为 18,512 字节 mini ELF，含 363 个函数符号；符号全表见 [`native/symbols/libCHMP4-1364.mini_symbols.tsv`](../native/symbols/libCHMP4-1364.mini_symbols.tsv)。核心函数反汇编位于 [`native/disassembly/`](../native/disassembly)：

- `libCHMP4-1364.main_hook.asm`
- `libCHMP4-1364.onTransact.asm`
- `libCHMP4-1364.decode.asm`
- `libhookProxy-1364.autoRunFunc.asm`

> 原生层没有进行完整 C 伪代码反编译；本仓库提供的是可验证的符号级、反汇编级恢复，而非 Ghidra/IDA 的 C 输出。

---

## 5. `chmp4.sh` 解密

### 5.1 文件

- 输入：[`dynamic/runtime_arm64/chmp4.sh`](../dynamic/runtime_arm64/chmp4.sh)，13,376 个 ASCII 十六进制字符，SHA-256 `fb7646c5cf75492d761e8d14f0aa68b8c53418e4ce4f17d540fa65e3c742ceef`，与 APK 内 `assets/chmp4.sh` 完全一致。
- 十六进制解码：6,688 字节（16 字节对齐）。
- 输出：[`dynamic/runtime_arm64/decoded_chmp4.sh`](../dynamic/runtime_arm64/decoded_chmp4.sh)，6,686 字节（尾部 2 个 NUL，由 C 字符串语义截断），SHA-256 `440fdf3fc7db493184186e22b24870542de41a1c12721003828855f88a1f384d`。
- 解密后为纯 ASCII Bash。

### 5.2 `assets/sh` 内部算法

`assets/sh` 为 stripped ARM32 Thumb ELF（无 `.symtab`）；通过 `_start` 的 GOT/RELATIVE 重定位链得到 `main @ 0x2bf0`。主路径：

| 偏移 | 作用 |
|---|---|
| `0x2bf0` | `main(argc, argv)`：检查 `argc-2 <= 31`；读取 `argv[1]` 的 `chmp4.sh` |
| `0x31b8` | 十六进制解码函数：`strlen` 必须为偶数，`malloc(len/2)`，逐字节转 hex，返回缓冲区并在 `[sp+8]` 写入长度 |
| `0x32fc` | 生成 16 字节 key1：`nvshendaesdkey12`（函数内使用跳转表 + 若干噪声调用） |
| `0x36d0` | 生成 16 字节 key2：`csfd12349876admi`（同样含跳转表与噪声调用） |
| `0x30bc` | 分组解密核心：`(out, in, len, key1, key2)`，16 字节分组，NEON 32 字节搬移 + 多轮变换 |
| `0x3258` | 组合入口：hex 解码 → malloc(out) → `0x30bc` → 按末尾字节处理 padding/尾 NUL → 返回 C 字符串 |
| `0x2bf0` 后半 | 拼出 `/system/bin/sh` 与 `/proc/self/exe` 相关命令并通过 `popen/fwrite/fputs` 执行 |

[`tools/decode_chmp4_emu.py`](../tools/decode_chmp4_emu.py) 没重写密码算法：它直接映射 ELF、应用 RELATIVE 重定位、以 Unicorn 调用 `0x30bc`，只 hook `malloc/memclr/free/memcpy` 等 libc 依赖，并手动等价处理 Unicorn 2.1.4 不支持的 `0x30f2/0x30f6` NEON load/store 对。

运行结果：

```text
ciphertext=6688 plaintext=6686 padding=0
instructions=3594904 imports={}
```

加密密文为 16 对齐，明文末尾为 `esac\n\0\0`；`0x30bc` 之后的 `0x3258` 会按末尾字节做长度收敛/清零。

### 5.3 明文脚本调用面

| 脚本函数/命令 | 作用 |
|---|---|
| `getIMEISlot`、`getDeviceId` | 临时 `setenforce 0`，用 `service call iphonesubinfo` 读 IMEI，用 `settings get secure android_id` 读 Android ID，再恢复 `setenforce 1` |
| `getDeviceInfo` | 采集 CPU/版本/厂商/型号/kernel/AndroidId/serial/ICCID/IMSI/SPN/IMEI1-2/MAC/BT MAC/位置/cameraserver 位数，拼为表单 |
| `fixedPolicy` | 用 `magiskpolicy --live` 给 `cameraserver`/`system_server` 加 SELinux allow 规则 |
| `resetCamera` | 杀 `CHMP4`、`cameraserver`、`sh -s initchmp4` |
| `checkSu` / `toggleSu` | 检查 `nvsu`；切换 `/sbin/su` 包装脚本（`nvsu $*`） |
| `testmp4` | 调用 `CHMP4 test <mp4>` |
| `initchmp4` | 见下 |
| `daemonchmp4` | 10 秒循环：检查 `cameraserver` maps 中的 `libCHMP4`；掉线则杀残留 `CHMP4`、重新注入并重启 `play` |
| `coreDumpReport` | 取 `/data/tombstones/tombstone_*` 前 50 行，`curl -X POST -d @-` 到 `https://mp4vcam.xyz/camera/test`，User-Agent 中带 `coreDumpReport=20131009&<getDeviceInfo>` |

`initchmp4` 的顺序：

1. `chown root:root CHMP4 && chmod 700 CHMP4`
2. 检查 `libCHMP4.so`、`libshadowhook.so`、`libhookProxy.so`
3. `mkdir -p /data/camera`，`fixedPolicy`
4. 复制三库到 `/data/camera` 并 `chown -R cameraserver:cameraserver`
5. `kill cameraserver`、杀掉旧 `CHMP4`，`sleep 5` 等重启
6. 执行 `CHMP4 inject -so /data/camera/libhookProxy.so -p <cameraserver_pid>`
7. 检查 `/proc/<pid>/maps` 中是否出现 `libCHMP4`
8. 再次临时 `setenforce 0`，后台执行  
   `CHMP4 play <remain> <now> <deviceId> <token> <mp4file> <filterstr>`  
   随后恢复 `setenforce 1`
9. 后台启动 `daemonchmp4` 保活

---

## 6. 真机动态核验

### 6.1 原包

- 原安装包路径：`/data/app/.../com.telegram.a1064/base.apk`；ADB 拉取后 SHA-256 与样本一致。
- `dumpsys package`：`versionCode=20329`、`versionName=2.0.40`、`primaryCpuAbi=armeabi-v7a`。
- 已安装 native 目录 `/data/app/.../lib/arm/`：`libnmmp.so`（83,292）与 `libnmmvm.so`（144,248），已拉取到 [`dynamic/installed_lib_arm/`](../dynamic/installed_lib_arm)；哈希见 [`installed_lib_arm.tsv`](../dynamic/installed_lib_arm.tsv)。
- 启动 `SplashActivity` 后约 19 秒进入 `MainActivity`，在 `MainActivity.X` 创建 `ProgressDialog` 时抛出 `WindowManager$BadTokenException`；崩溃摘录见 [`dynamic/evidence/logcat_original_crash_excerpt.txt`](../dynamic/evidence/logcat_original_crash_excerpt.txt)。这是 Android 16 兼容性问题，不是壳加载失败。

### 6.2 运行时释放文件提取

由于原包 `targetSdk=30`、不可调试且未 root，无法直接 `run-as` 读取 `/data/user/0/.../cache`。为满足“取动态 SO”的要求，采用**独立包名克隆**：

1. 克隆包名：`com.telegram.a1064.audit`；保留原包不变。
2. 用自行实现的 AXML 修改器改包名；用 JRE 读取原始证书，发现为公开 AOSP testkey，并实现 APK Signature Scheme v2 重新签名，安装成功。
3. 由于 Android 16 / ColorOS 不把手工插入的 `debuggable` 标志写入包状态，改用 **DEX 启动钩子**：将 NMMP `classesInit0` 改为 no-op（避免还原 DEX 再向 NMMP 注册 native 方法），在 `MainActivity.R()`（解包资产函数）后调用 `AuditDump.copyNow()`，把 `cache` 复制到应用外部 files 目录并 `chmod -R 777`，以便 ADB 读取。
4. 拉取运行时文件后，**已卸载克隆包**；原包仍为 2.0.40 且未改动。

运行时文件列表（位于 [`dynamic/runtime_arm64/`](../dynamic/runtime_arm64)）：

| 运行时文件名 | 大小 | 对应 APK 资产 | 逐字节一致 |
|---|---:|---|---|
| `sh` | 75,420 | `assets/sh` | 是 |
| `chmp4.sh` | 13,376 | `assets/chmp4.sh` | 是 |
| `CHMP4` | 18,243,184 | `assets/bin64/CHMP4-1364` | 是 |
| `libCHMP4.so` | 567,104 | `assets/bin64/libCHMP4-1364.so` | 是 |
| `libhookProxy.so` | 10,760 | `assets/bin64/libhookProxy-1364.so` | 是 |
| `libshadowhook.so` | 92,992 | `assets/bin64/libshadowhook-1364.so` | 是 |

> 设备实际选择了 **64 位 `bin64` 套件**，因为 `MainActivity.N()` 用 `file /system/bin/cameraserver` 判断系统相机服务为 64-bit，随后 `d.B().R(64)` 设置运行时下载位数。APK 的 `primaryCpuAbi=armeabi-v7a` 只是 Java/应用进程 ABI，不影响由 `sh` 启动 64 位 CHMP4 可执行文件。

哈希明细见 [`dynamic/runtime_manifest.tsv`](../dynamic/runtime_manifest.tsv) 与 [`manifest/chain_evidence.json`](../manifest/chain_evidence.json)。

### 6.3 运行时验证说明

- 运行时文件清单中没有残留 32 位 `CHMP4-1032`；克隆包中的 64 位文件来自 `R()` 按 Android 版本回退匹配到 `CHMP4-1364`。
- 使用还原 DEX + `AuditDump.copyNow()` 的克隆进程曾正常存活到 `Splash`/`MainActivity` 并触发文件复制；随后为缩短等待曾加入的另一个活动跳转方法存在寄存器类型错误，导致该次调试进程在 `MyApplication.onCreate` 验证阶段退出；该错误属于**临时提取钩子**，不是 `classes_restored.dex` 的方法错误。运行时文件已在该次实验前由上一版还原 DEX 进程完整复制，且哈希与静态资产一致。
- 本仓库不包含任何提权 App 的利用流程，也未调用任何第三方提权工具。克隆包已卸载。

---

## 7. 复现校验

```powershell
cd "C:\Users\admin\Desktop\安卓相机源码\com.telegram.a1064-2.0.40-reverse"
python tools\verify_recovery.py
```

预期关键输出：

```text
PASS  sample SHA-256
PASS  APK zip integrity
PASS  APK entry count  [676 entries]
PASS  full_unpack file count  [651]
PASS  case_collisions file count  [25]
PASS  full_unpack + case_collisions match APK entries  [full=651 case_collisions=25]
PASS  all 676 unpacked entries are byte-identical  [mismatched=0]
PASS  restored DEX class count  [2255]
PASS  all 146 restored methods have Dalvik code  [missing=0]
PASS  remaining native methods (only NativeUtil.classesInit0)  [('Lcom/nmmedit/protect/NativeUtil;', 'classesInit0', '(I)V')]
PASS  smali file count  [2255]
PASS  every DEX class has smali  [missing=0]
PASS  runtime libCHMP4.so == assets/bin64/libCHMP4-1364.so
...
ALL CHECKS PASSED
```

脚本详细检查项与条件见源码 [`tools/verify_recovery.py`](../tools/verify_recovery.py)。

---

## 8. 未完成/边界项

- **原生 C 伪代码**：未提供，不在本次交付范围；已提供完整符号表、mini-symbols 和 4 个核心函数/入口的 AArch64 反汇编，以及 Java 侧全部调用点。
- **32 位 CHMP4 动态路径**：未在真机执行；本机 64 位 `cameraserver` 使应用选择 64 位套件。32 位二进制仍已完整提取、解析并存档。
- **反调试触发**：`CHMP4` 可执行文件含 `frida`、`ptrace`、`/proc/self/maps` 字符串，但未执行触发性实验；报告只把它列为静态迹象。
- **JADX 4 个反编译错误**：如上，Smali 与 DEX 字节码完整；Java 阅读视图在个别类上可能降级为 fallback。
- **动态克隆的提取钩子**：仅用于把 cache 复制到外部目录，已卸载；不是原始 APK 的组成，也不影响原包行为。
