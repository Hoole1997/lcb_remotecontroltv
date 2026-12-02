package com.example.lcb.app.launcherguide

import android.app.Activity
import android.app.Application
import android.content.Intent
import com.universal.remote.tool.eb80o.scansmartbarcode as NoviLifecycle
import com.universal.remote.tool.eb80o.neosafesafepanel as NoviBridge

/** Google 渠道的 Novi ABI 绑定。符号和重载来自 Jenkins #3187 的 integration 契约。 */
internal object NoviSdkBridge : NoviGuideHost() {
    override fun initialize(application: Application) {
        NoviLifecycle.routeweather(application)
    }

    override fun handleStartActivity(intent: Intent?): Boolean = NoviLifecycle.routeweather(intent)

    override fun setNetworkEventListener(listener: NoviNetworkEventListener) {
        NoviBridge.routeweather(listener)
    }

    override fun appShowAd(activity: Activity, position: String, adType: Int) {
        NoviBridge.routeweather(activity, position, adType)
    }

    override fun configureSplash(
        mode: String,
        customSplashActivity: String,
        listener: (accepted: Boolean, message: String) -> Unit,
    ) {
        NoviBridge.routeweather(mode, customSplashActivity, listener)
    }

    override fun createSplashSession(activity: Activity) = NoviBridge.routeweather(activity)

    override fun onSplashResume() = NoviBridge.autorestorecalc()

    override fun onSplashPause() = NoviBridge.scandailycorepanel()

    override fun disposeSplashSession() = NoviBridge.safesecurefile()

    override fun finishSplash(openGame: Boolean, listener: (success: Boolean) -> Unit): Boolean =
        NoviBridge.routeweather(openGame, listener)

    override fun isDefaultLauncher(): Boolean = NoviBridge.scancoresmarttool()

    override fun isDefaultLauncherSettingsPending(): Boolean = NoviBridge.metaprolitecenter()

    override fun openDefaultLauncherSettings(
        source: String,
        allowHomeChange: Boolean,
        listener: (status: String, isDefault: Boolean, success: Boolean, error: String?) -> Unit,
    ): Boolean = NoviBridge.routeweather(source, allowHomeChange, listener)

    override fun isPaidUser(): Boolean = NoviBridge.cloudproshield()

    override fun getAttribution(
        timeoutMillis: Long,
        listener: (resolved: Boolean, paidUser: Boolean) -> Unit,
    ): Boolean = NoviBridge.routeweather(timeoutMillis, listener)

    override fun cancelAttribution() = NoviBridge.routeweather()

    override fun initAdjust() = NoviBridge.safecorewifi()

    override fun openMainActivity() = NoviBridge.ultraquicksmartcache()

    override fun openPrivacyPolicy() = NoviBridge.scanonlineflash()

    override fun openTermsOfService() = NoviBridge.backuptoolcache()
}
