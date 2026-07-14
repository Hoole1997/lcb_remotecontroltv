package com.example.lcb.app.ad

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InterstitialFrequencyPolicyTest {
    private val policy = InterstitialFrequencyPolicy()

    @Test
    fun `first remote entry is immediately eligible`() {
        val decision = policy.evaluate(
            currentState = InterstitialFrequencyState(),
            nowMillis = 100_000L,
        )

        assertTrue(decision.shouldShow)
        assertEquals(100_000L, decision.nextState.lastAttemptAtMillis)
        assertEquals(0, decision.nextState.remoteEntryCount)
    }

    @Test
    fun `three entries after the first claim open the next slot`() {
        var state = InterstitialFrequencyState(lastAttemptAtMillis = 100_000L)
        repeat(2) {
            val decision = policy.evaluate(
                currentState = state,
                nowMillis = 200_000L,
            )
            assertFalse(decision.shouldShow)
            state = decision.nextState
        }

        val thirdEntry = policy.evaluate(
            currentState = state,
            nowMillis = 200_000L,
        )
        assertTrue(thirdEntry.shouldShow)
        assertEquals(0, thirdEntry.nextState.remoteEntryCount)
    }

    @Test
    fun `thirty second cooldown blocks an otherwise eligible slot`() {
        val decision = policy.evaluate(
            currentState = InterstitialFrequencyState(
                lastAttemptAtMillis = 100_000L,
                remoteEntryCount = 2,
            ),
            nowMillis = 129_999L,
        )

        assertFalse(decision.shouldShow)
        assertEquals(3, decision.nextState.remoteEntryCount)
    }

    @Test
    fun `blocked cadence remains eligible after cooldown`() {
        val decision = policy.evaluate(
            currentState = InterstitialFrequencyState(
                lastAttemptAtMillis = 100_000L,
                remoteEntryCount = 3,
            ),
            nowMillis = 130_000L,
        )

        assertTrue(decision.shouldShow)
        assertEquals(0, decision.nextState.remoteEntryCount)
    }
}
