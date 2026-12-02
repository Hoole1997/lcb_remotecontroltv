# Novi Launcher SDK 接入信息

Google 和 Local 都使用 Novi 源码分支 `v5.3.0.3`，以及同一份 [Remax 引导资源](../app/launcher-guide)。
两套 Novi SDK 使用各自的应用包名和混淆映射。

| 渠道 | 包名 | Jenkins | 构建产物 |
|---|---|---|---|
| Google | `com.universal.remote.tool` | #3187 | `com.launcher.android:com.universal.remote.tool-remotecontroltv-google:1.0.0` |
| Local | `com.leafmotivation.quizguessoncolor` | #3184 | `com.launcher.android:com.leafmotivation.quizguessoncolor-remotecontroltv-local:1.0.0` |

## Google 产物校验

- AAR SHA-256 为 `332508ed4cd8817bc206b33121f7ccf82fdbccc025c6ddd331fc659ccecf28e1`。
- [Google Gradle 配置](../scripts/google-novi-sdk.gradle) 从本渠道的 `libs/` 引用 AAR，并根据同批 Gradle 模块元数据声明编译和运行依赖。
- [Google 构建锁](../novi-sdk/novi-sdk.lock.json) 记录了 AAR 和 R8 映射的校验结果。

下面是工具用于校验发布产物的原始 Application 映射。引导实际调用的方法以该批次 `integration.zip` 中的接口契约为准。

- `org.oksp.launcher.App` 映射为 `com.universal.remote.tool.eb80o.safebackuptoolsignal`。

| 原始方法 | #3187 混淆方法 |
|---|---|
| `getLauncherActivityClass` | `litesmarttoolpanel` |
| `getAppActivityClassArray` | `autosecuretoolcenter` |
| `openMainActivity` | `maxquicksmartcache` |
| `setNetworkEventListener` | `routeweather` |
| `appShowAd` | `routeweather` |

## 自定义引导

- [LcbApp](../app/src/main/java/com/example/lcb/app/LcbApp.kt) 和 [NoviGuideHost](../app/src/main/java/com/example/lcb/app/launcherguide/NoviGuideHost.kt) 负责两渠道共用的应用启动和引导安装。
- [Google 桥接](../app/src/google/java/com/example/lcb/app/launcherguide/NoviSdkBridge.kt) 和 [Local 桥接](../app/src/local/java/com/example/lcb/app/launcherguide/NoviSdkBridge.kt) 分别绑定自己的接口契约。更新任一 SDK 时需按该渠道的 AAR 和契约重新查验签名。
- 本机验证使用 `:app:assembleLocalDebug` 和 `:app:compileLocalReleaseKotlin`。Google 接入通过产物、契约和依赖声明核验。
