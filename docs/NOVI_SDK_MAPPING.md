# Novi Launcher SDK 接入信息

> 本文档由 `novi-sdk-tool` 自动生成。AI 修改代码时应优先读取同目录的 `novi-sdk.lock.json`。

## 构建信息

- 包名：`com.universal.remote.tool`
- SDK 分支：`v2.0.3.1`
- SDK 标识：`release`
- Jenkins Build：#1834
- 正式依赖：`com.launcher.unity:com.universal.remote.tool-release:1.0.6`
- AAR SHA-256：`1ccfc684e06b7401ccd335deb9f73716da74832e9baf392a0bd9c8b0d404f4f1`
- 映射源码：`app/src/main/java/com/example/lcb/app/LcbApp.kt` (`main`)

## 类映射

| 原类 | 正式 SDK 类 |
|---|---|
| `org.oksp.launcher.App` | `com.universal.remote.tool.Dekvlpe0kc68o16eofq` |

## 核心方法映射

| SDK 方法 | 正式 SDK 方法 | AAR 字节码验证 |
|---|---|---|
| `appShowAd` | `routeweather` | 通过 |
| `setNetworkEventListener` | `routeweather` | 通过 |
| `openMainActivity` | `smartmap` | 通过 |
| `getLauncherActivityClass` | `scanprimecenter` | 通过 |
| `getAppActivityClassArray` | `autoprotectnet` | 通过 |

## AI 修改约束

1. 只修改配置指定渠道中的 Launcher Application。
2. `appShowAd` 必须保留 `(Activity, String, Int)` 参数。
3. `setNetworkEventListener` 与 `appShowAd` 可能映射为同名重载，不得合并调用。
4. 修改后必须通过 Local 标识的正式源码编译验证。
5. 编译验证后必须恢复 Google/Official 配置。
