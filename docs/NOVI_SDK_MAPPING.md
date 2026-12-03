# Novi Launcher SDK 接入信息

两个渠道均基于 Novi 源码分支 `v5.3.0.3`，使用 `lcb_res` 打包 Launcher 素材，并沿用 `custom_android` 引导配置。 [素材目录](../lcb_res)
同批发布记录、R8 映射、Gradle 模块元数据和接入契约均已核验。两个 AAR 内的 `novi_guide_game_name.png` 均与源文件逐字节一致。

| 渠道 | 包名 | Jenkins | 构建产物 |
|---|---|---|---|
| Google | `com.universal.remote.tool` | #3192 | `com.launcher.android:com.universal.remote.tool-remotecontroltv-google:1.0.1` |
| Local | `com.leafmotivation.quizguessoncolor` | #3193 | `com.launcher.android:com.leafmotivation.quizguessoncolor-remotecontroltv-local:1.0.1` |

## 渠道接入

- Google 从本渠道的 `libs/` 引用 AAR，并根据同批 Gradle 模块元数据声明编译和运行依赖。 [Google Gradle 配置](../scripts/google-novi-sdk.gradle)
- Google 构建锁记录了 AAR 和 R8 映射的校验结果。 [Google 构建锁](../novi-sdk/novi-sdk.lock.json)
- Local 使用正式 Maven 坐标和发布元数据。本机通过项目已配置的 Maven 目录解析同批产物。 [Local Gradle 配置](../app/build.gradle.kts)

| 渠道 | AAR SHA-256 |
|---|---|
| Google | `3f2ac17255d4f89da6bfce1accf16616ea57f840a5ef60d1f78c325fa7b794d7` |
| Local | `f7e75499d0be18e1a5306eda8133226ae4881f553ada5599d97d99b9b16fa451` |

## Application 映射

下表记录产物校验使用的原始 Application 映射。宿主桥接的 20 个调用按各渠道同批 `integration.zip` 中的契约核验 JVM 签名。

| 原始类或方法 | Google | Local |
|---|---|---|
| `org.oksp.launcher.App` | `com.universal.remote.tool.eb80o.safebackuptoolsignal` | `com.leafmotivation.quizguessoncolor.hbg5h.liteprosignal` |
| `getLauncherActivityClass` | `litesmarttoolpanel` | `convertsafepower` |
| `getAppActivityClassArray` | `autosecuretoolcenter` | `neolitelitepanel` |
| `openMainActivity` | `maxquicksmartcache` | `metaautovault` |
| `setNetworkEventListener` | `routeweather` | `maxquicklitememory` |
| `appShowAd` | `routeweather` | `maxquicklitememory` |

## 自定义引导

- 自定义引导欢迎页将 `guide_title.webp` 打包为 `@drawable/lguide_title`。这张图使用 `lcb_res/novi_guide_game_name.png` 的图稿，按插件要求裁成 827×310 的透明 WebP，体积控制在 100 KB 以内。 [欢迎页标题图](../app/launcher-guide/images/guide_title.webp)
- [LcbApp](../app/src/main/java/com/example/lcb/app/LcbApp.kt) 和 [NoviGuideHost](../app/src/main/java/com/example/lcb/app/launcherguide/NoviGuideHost.kt) 负责两渠道共用的应用启动和引导安装。
- [Google 桥接](../app/src/google/java/com/example/lcb/app/launcherguide/NoviSdkBridge.kt) 和 [Local 桥接](../app/src/local/java/com/example/lcb/app/launcherguide/NoviSdkBridge.kt) 分别绑定自己的接口契约。更新任一 SDK 时需按该渠道的 AAR 和契约重新查验签名。
- 本机验证使用 `:app:assembleLocalDebug` 和 `:app:compileLocalReleaseKotlin`。Google 接入通过产物、契约和依赖声明核验。
