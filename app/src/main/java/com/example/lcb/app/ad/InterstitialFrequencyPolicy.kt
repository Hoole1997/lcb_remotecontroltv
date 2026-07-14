package com.example.lcb.app.ad

internal data class InterstitialFrequencyState(
    val lastAttemptAtMillis: Long = 0L,
    val remoteEntryCount: Int = 0,
)

internal data class InterstitialFrequencyDecision(
    val shouldShow: Boolean,
    val nextState: InterstitialFrequencyState,
)

/** Pure frequency rule set kept independent from Android storage and the ad SDK. */
internal class InterstitialFrequencyPolicy(
    private val remoteEntryInterval: Int = 3,
    private val cooldownMillis: Long = 30 * 1000L,
) {
    fun evaluate(
        currentState: InterstitialFrequencyState,
        nowMillis: Long,
    ): InterstitialFrequencyDecision {
        val entryCount = currentState.remoteEntryCount + 1
        // The first entry is immediate; each successful claim then starts a new three-entry cycle.
        val cadenceEligible = currentState.lastAttemptAtMillis == 0L ||
            entryCount >= remoteEntryInterval
        val elapsedSinceAttempt = nowMillis - currentState.lastAttemptAtMillis
        val cooldownReady = currentState.lastAttemptAtMillis == 0L ||
            elapsedSinceAttempt < 0L ||
            elapsedSinceAttempt >= cooldownMillis
        val shouldShow = cadenceEligible && cooldownReady

        return InterstitialFrequencyDecision(
            shouldShow = shouldShow,
            nextState = InterstitialFrequencyState(
                lastAttemptAtMillis = if (shouldShow) nowMillis else currentState.lastAttemptAtMillis,
                remoteEntryCount = if (shouldShow) 0 else entryCount,
            ),
        )
    }
}
