package com.example.lcb.app.launcherguide

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.Intent
import com.example.lcb.app.MainActivity
import com.remax.launcherguide.LauncherGuideHost
import net.corekit.core.report.ReportDataManager
import net.corekit.core.utils.ConfigRemoteManager

internal typealias NoviNetworkEventListener = (
    isOrganic: Boolean,
    network: String,
    campaign: String,
    adGroup: String,
    creative: String,
    rawResponse: String,
) -> Unit

/** 渠道桥接实现 Novi ABI，共用的宿主能力在此提供给引导 SDK。 */
internal abstract class NoviGuideHost : LauncherGuideHost {
    abstract fun initialize(application: Application)

    abstract fun handleStartActivity(intent: Intent?): Boolean

    abstract fun setNetworkEventListener(listener: NoviNetworkEventListener)

    abstract fun appShowAd(activity: Activity, position: String, adType: Int)

    final override fun createHomeIntent(context: Context): Intent = Intent(context, MainActivity::class.java)

    final override fun isRemoteConfigReady(): Boolean = ConfigRemoteManager.isInitialized()

    final override suspend fun getRemoteString(key: String): String? = ConfigRemoteManager.getString(key, "")

    final override fun reportEvent(eventName: String, params: Map<String, Any>) {
        ReportDataManager.reportData(eventName, params)
    }
}
