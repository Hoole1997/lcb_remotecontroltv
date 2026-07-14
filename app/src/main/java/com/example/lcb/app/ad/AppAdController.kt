package com.example.lcb.app.ad

import android.content.Context
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.android.common.bill.ui.NativeAdStyleType
import com.example.lcb.app.utils.loadInterstitial
import com.example.lcb.app.utils.loadNative

/**
 * Centralizes ad placement and frequency rules so UI pages only declare where an ad belongs.
 */
object AppAdController {
    private const val PREFERENCES_NAME = "app_ad_frequency"
    private const val KEY_LAST_INTERSTITIAL_ATTEMPT_AT = "last_interstitial_at"
    private const val KEY_REMOTE_ENTRY_COUNT = "remote_entry_count"
    private const val LEGACY_KEY_SAVED_REMOTE_OPEN_COUNT = "saved_remote_open_count"

    private val interstitialFrequencyPolicy = InterstitialFrequencyPolicy()

    private data class InterstitialClaim(
        val previousState: InterstitialFrequencyState,
        val claimedState: InterstitialFrequencyState,
    )

    fun showNative(
        activity: FragmentActivity,
        container: ViewGroup,
        condition: () -> Boolean = { true },
    ) {
        activity.loadNative(
            container = container,
            styleType = NativeAdStyleType.STANDARD,
            condition = condition,
        )
    }

    fun showNative(
        fragment: Fragment,
        container: ViewGroup,
        condition: () -> Boolean = { true },
    ) {
        fragment.loadNative(
            container = container,
            styleType = NativeAdStyleType.STANDARD,
            condition = condition,
        )
    }

    /**
     * Called after the remote screen is visible. The first entry is eligible immediately, then
     * another slot opens every three entries, subject to a shared 30-second cooldown.
     */
    fun showRemoteEntryInterstitial(activity: FragmentActivity) {
        val claim = claimInterstitialSlot(activity) ?: return
        activity.loadInterstitial(
            condition = { true },
            call = { success ->
                // A failed request must not consume the first-show or cadence opportunity.
                if (!success) rollbackFailedClaim(activity, claim)
            },
        )
    }

    @Synchronized
    private fun claimInterstitialSlot(context: Context): InterstitialClaim? {
        val preferences = context.applicationContext.getSharedPreferences(
            PREFERENCES_NAME,
            Context.MODE_PRIVATE,
        )
        val currentState = InterstitialFrequencyState(
            lastAttemptAtMillis = preferences.getLong(KEY_LAST_INTERSTITIAL_ATTEMPT_AT, 0L),
            remoteEntryCount = preferences.getInt(
                KEY_REMOTE_ENTRY_COUNT,
                preferences.getInt(LEGACY_KEY_SAVED_REMOTE_OPEN_COUNT, 0),
            ),
        )
        val decision = interstitialFrequencyPolicy.evaluate(
            currentState = currentState,
            nowMillis = System.currentTimeMillis(),
        )

        preferences.edit()
            .putLong(KEY_LAST_INTERSTITIAL_ATTEMPT_AT, decision.nextState.lastAttemptAtMillis)
            .putInt(KEY_REMOTE_ENTRY_COUNT, decision.nextState.remoteEntryCount)
            .remove(LEGACY_KEY_SAVED_REMOTE_OPEN_COUNT)
            .apply()
        return if (decision.shouldShow) {
            InterstitialClaim(currentState, decision.nextState)
        } else {
            null
        }
    }

    @Synchronized
    private fun rollbackFailedClaim(context: Context, claim: InterstitialClaim) {
        val preferences = context.applicationContext.getSharedPreferences(
            PREFERENCES_NAME,
            Context.MODE_PRIVATE,
        )
        val storedState = InterstitialFrequencyState(
            lastAttemptAtMillis = preferences.getLong(KEY_LAST_INTERSTITIAL_ATTEMPT_AT, 0L),
            remoteEntryCount = preferences.getInt(KEY_REMOTE_ENTRY_COUNT, 0),
        )
        if (storedState != claim.claimedState) return

        preferences.edit()
            .putLong(KEY_LAST_INTERSTITIAL_ATTEMPT_AT, claim.previousState.lastAttemptAtMillis)
            .putInt(KEY_REMOTE_ENTRY_COUNT, claim.previousState.remoteEntryCount)
            .apply()
    }
}
