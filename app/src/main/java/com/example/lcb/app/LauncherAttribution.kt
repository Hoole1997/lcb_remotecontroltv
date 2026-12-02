package com.example.lcb.app

import android.app.Application
import com.blankj.utilcode.util.LogUtils
import net.corekit.metrics.adjust.AdjustTracker

/** 统一接收不同渠道 Launcher SDK 的归因结果，沿用应用的 Adjust 上报逻辑。 */
internal fun Application.recordLauncherAttribution(
    isOrganic: Boolean?,
    network: String?,
    campaign: String?,
    adGroup: String?,
    creative: String?,
    rawResponse: String?,
) {
    AdjustTracker.init(
        context = applicationContext,
        network = network,
        campaign = campaign,
        adgroup = adGroup,
        creative = creative,
        jsonResponse = rawResponse,
    )
    LogUtils.i(
        "Novi attribution: isOrganic=$isOrganic, network=$network, campaign=$campaign, " +
            "adGroup=$adGroup, creative=$creative, jsonResponse=$rawResponse"
    )
}
