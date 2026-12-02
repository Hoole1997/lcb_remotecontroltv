package com.example.lcb.app

import android.app.Activity
import androidx.annotation.Keep
import com.remax.launcherguide.LauncherGuideActivity

/** Local 和 Google 共用 Activity 清单，Novi 从各自的 Manifest 定位该类。 */
@Keep
object NoviHostActivityConfig {
    @JvmStatic
    fun getLauncherActivityClass(): Class<out Activity> = MainActivity::class.java

    @JvmStatic
    fun getAppActivityClasses(): List<Class<out Activity>> = listOf(
        MainActivity::class.java,
        RemoteControlActivity::class.java,
        ModelListActivity::class.java,
        BrandListActivity::class.java,
        LauncherGuideActivity::class.java,
    )
}
