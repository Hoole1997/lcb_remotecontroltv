package com.example.lcb.app.launcherguide

import android.app.Activity
import android.app.Application
import android.content.Intent
import com.leafmotivation.quizguessoncolor.hbg5h.proprolitepower as NoviLifecycle
import com.leafmotivation.quizguessoncolor.hbg5h.scanultraqr as NoviBridge

/** Local 渠道的 Novi ABI 绑定。符号和重载来自 Jenkins #3193 的 integration 契约。 */
internal object NoviSdkBridge : NoviGuideHost() {
    override fun initialize(application: Application) {
        NoviLifecycle.maxquicklitememory(application)
    }

    override fun handleStartActivity(intent: Intent?): Boolean = NoviLifecycle.maxquicklitememory(intent)

    override fun setNetworkEventListener(listener: NoviNetworkEventListener) {
        NoviBridge.maxquicklitememory(listener)
    }

    override fun appShowAd(activity: Activity, position: String, adType: Int) {
        NoviBridge.maxquicklitememory(activity, position, adType)
    }

    override fun configureSplash(
        mode: String,
        customSplashActivity: String,
        listener: (accepted: Boolean, message: String) -> Unit,
    ) {
        NoviBridge.maxquicklitememory(mode, customSplashActivity, listener)
    }

    override fun createSplashSession(activity: Activity) = NoviBridge.maxquicklitememory(activity)

    override fun onSplashResume() = NoviBridge.scanlocalshield()

    override fun onSplashPause() = NoviBridge.scanneosmartcenter()

    override fun disposeSplashSession() = NoviBridge.litesafesafelocker()

    override fun finishSplash(openGame: Boolean, listener: (success: Boolean) -> Unit): Boolean =
        NoviBridge.maxquicklitememory(openGame, listener)

    override fun isDefaultLauncher(): Boolean = NoviBridge.extractsmartpanel()

    override fun isDefaultLauncherSettingsPending(): Boolean = NoviBridge.tracksmartwifi()

    override fun openDefaultLauncherSettings(
        source: String,
        allowHomeChange: Boolean,
        listener: (status: String, isDefault: Boolean, success: Boolean, error: String?) -> Unit,
    ): Boolean = NoviBridge.maxquicklitememory(source, allowHomeChange, listener)

    override fun isPaidUser(): Boolean = NoviBridge.scanminicorevault()

    override fun getAttribution(
        timeoutMillis: Long,
        listener: (resolved: Boolean, paidUser: Boolean) -> Unit,
    ): Boolean = NoviBridge.maxquicklitememory(timeoutMillis, listener)

    override fun cancelAttribution() = NoviBridge.maxquicklitememory()

    override fun initAdjust() = NoviBridge.ultrasafesafecache()

    override fun openMainActivity() = NoviBridge.safebackupsignal()

    override fun openPrivacyPolicy() = NoviBridge.deepprotectcorehub()

    override fun openTermsOfService() = NoviBridge.smartqr()
}
