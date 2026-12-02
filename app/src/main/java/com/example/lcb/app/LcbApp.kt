package com.example.lcb.app

import android.app.Activity
import android.app.Application
import android.content.Intent
import com.example.lcb.app.ad.LcbAdInitializer
import com.example.lcb.app.launcherguide.NoviSdkBridge
import com.remax.launcherguide.LauncherGuide

/** Local 和 Google 共用同一套 Novi 启动及引导安装流程。 */
class LcbApp : Application() {
    override fun onCreate() {
        super.onCreate()
        NoviSdkBridge.initialize(this)

        // 引导安装可能触发 Adjust 初始化，先注册应用的归因监听。
        NoviSdkBridge.setNetworkEventListener { isOrganic, network, campaign, adGroup, creative, rawResponse ->
            recordLauncherAttribution(isOrganic, network, campaign, adGroup, creative, rawResponse)
        }
        LauncherGuide.install(this, NoviSdkBridge)
        LcbAdInitializer.initialize(this)
    }

    override fun startActivity(intent: Intent?) {
        // Novi 会处理部分广告跳转。只有尚未处理的 Intent 才交给系统。
        if (!NoviSdkBridge.handleStartActivity(intent)) {
            super.startActivity(intent)
        }
    }

    companion object {
        /** 业务首页返回到 Novi 桌面。 */
        fun backLaunchActivity() {
            NoviSdkBridge.openMainActivity()
        }

        fun fixAdBug(activity: Activity) {
            NoviSdkBridge.appShowAd(activity, position = "", adType = -1)
        }
    }
}
