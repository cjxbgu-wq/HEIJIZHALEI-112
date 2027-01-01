# 对人脸识别的“对抗”是什么

## 1. 结论

APK 中**没有**人脸检测、人脸关键点、活体检测、Deepfake/换脸或对抗样本生成代码。  
它不分析人脸识别算法，也不生成对抗扰动；它做的是更底层的 **相机输入替换**：

> 在 `cameraserver` 输出相机帧之前，把 Virtual Camera 播放器的视频帧写入 Camera 输出缓冲。

因此，只要目标 App 的人脸识别模块最终从系统 Camera API 获取 RGB 帧，它看到的就已经是替换帧。是否被“绕过”取决于目标 App 的识别/活体策略，而不是本 APK 里的人脸模型。

## 2. 实际机制

```text
本地 mp4 / 网络视频
      │ FFmpeg / MediaCodec
      ▼
CHMP4 Player 解码
      │ Binder Video2CameraService / 本地回调
      ▼
cameraserver 内的 libCHMP4
      │ ShadowHook Camera3OutputStream / ANativeWindow / GraphicBuffer
      ▼
目标 App 的 Camera1/2/3 回调
      │
      ▼
目标 App 的人脸检测 / 特征提取 / 比对 / 活体
```

APK 的 Hook 位于摄像头数据源，不接触目标 App 的类加载器、SDK 方法、网络请求或识别结果。它不是在运行时修改 `FaceDetector` 或 ML 模型。

## 3. 对不同方案的效力

| 目标方案 | 可能效果 | 原因 |
|---|---|---|
| 普通 RGB 相机 + 静态人脸比对 | 可能拿到替换视频 | 输入帧来自被 Hook 的 Camera 输出 |
| RGB 单目活体（眨眼/转头/光线） | **不确定** | 取决于动作是否能由替换视频满足；本 APK 没有专门的活体欺骗逻辑 |
| 阻止摄像头注入的检测（多帧一致性、传感器关联、时序/随机数挑战） | 可能失败 | 注入服务未必能同步 IMU、深度、设备证明或随机挑战 |
| 3D 结构光 / ToF / 红外双目 | 通常失败 | 这些数据不经过同一个 2D RGB Camera 输出缓冲，或受安全管线保护 |
| Android BiometricPrompt Class 3 / 系统人脸解锁 | 不应期待成功 | 生物识别在 TEE/StrongBox 安全域和受保护相机路径中完成，普通 cameraserver Hook 不能替换注入帧 |
| 硬件-backed KeyAttestation + 相机源证明 | 通常失败 | 服务端校验硬件证明，注入不会产生合法的 TEE 证明 |

## 4. 为什么不能称为“人脸识别对抗算法”

| 常见“对抗” | 本 APK 是否具备 |
|---|---|
| 生成对抗扰动（FGSM/PGD） | 无 |
| 换脸 / 表情重演 | 无（只播放已有 mp4 或 URL） |
| 3D 面具 / 深度模型 | 无 |
| 活体动作脚本 | 无 |
| 模拟相机注入（VirtualXposed/VCAM） | **有，但方式是 Native cameraserver 帧替换** |
| 绕过安全生物识别 | 无证据，且与 Android 安全设计相悖 |

## 5. 真机验证时应看什么

1. 用 Camera2 测试 App 打开前置摄像头，确认预览是否显示视频文件内容。
2. 记录实际被替换的格式：JPEG 预览回调、ImageReader YUV、拍照输出或 Surface 预览。
3. 用人脸识别测试 App 验证“它是否接受替换帧”，但不能把单个 App 的结果外推到 Android 系统级人脸解锁。
4. 检查活体挑战：要求深度、随机动作、传感器一致性或服务端挑战的 App 很可能拒绝。

当前阶段因 ADB 设备脱机，以上 App 级效果尚未在真机上动态验证；文件只记录了可从代码、符号和调用关系确认的机制。

