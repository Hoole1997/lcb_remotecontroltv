package com.example.lcb.app.utils

import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.withStateAtLeast
import com.android.common.bill.ads.AdResult
import com.android.common.bill.ads.ext.AdShowExt
import com.android.common.bill.ui.NativeAdStyleType
import com.example.lcb.app.LcbApp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

private const val AD_LOG_TAG = "BusinessAd"

private suspend fun showNative(
    container: ViewGroup,
    styleType: NativeAdStyleType,
    condition: () -> Boolean,
    call: (Boolean) -> Unit,
) {
    try {
        if (!condition.invoke()) {
            container.visibility = View.GONE
            call.invoke(false)
            return
        }

        // Reuse a successfully bound ad instead of replacing it with a new request that may fail.
        if (container.childCount > 0) {
            container.visibility = View.VISIBLE
            call.invoke(true)
            return
        }

        val success = AdShowExt.showNativeAdInContainer(
            context = container.context,
            container = container,
            styleType = styleType,
        )
        Log.d(AD_LOG_TAG, "Native ad completed: success=$success, container=${container.resources.getResourceEntryName(container.id)}")
        container.visibility = if (success) View.VISIBLE else View.GONE
        call.invoke(success)
    } catch (cancellation: CancellationException) {
        throw cancellation
    } catch (error: Exception) {
        Log.e(AD_LOG_TAG, "Native ad request failed", error)
        container.visibility = View.GONE
        call.invoke(false)
    }
}

fun FragmentActivity.loadNative(
    container: ViewGroup,
    styleType: NativeAdStyleType = NativeAdStyleType.STANDARD,
    condition: () -> Boolean = { true },
    call: (Boolean) -> Unit = {}
) {
    lifecycleScope.launch {
        lifecycle.withStateAtLeast(Lifecycle.State.RESUMED) { Unit }
        showNative(container, styleType, condition, call)
    }
}

/**
 * Fragment variant tied to the view lifecycle, so an asynchronous ad result cannot update a
 * container after its Fragment view has been destroyed.
 */
fun Fragment.loadNative(
    container: ViewGroup,
    styleType: NativeAdStyleType = NativeAdStyleType.STANDARD,
    condition: () -> Boolean = { true },
    call: (Boolean) -> Unit = {},
) {
    viewLifecycleOwner.lifecycleScope.launch {
        viewLifecycleOwner.lifecycle.withStateAtLeast(Lifecycle.State.RESUMED) { Unit }
        showNative(container, styleType, condition, call)
    }
}

fun FragmentActivity.loadInterstitial(
    condition: () -> Boolean = { true },
    call: (Boolean) -> Unit
) {
    lifecycleScope.launch {
        try {
            if (!condition.invoke()) {
                call.invoke(false)
                return@launch
            }
            LcbApp.fixAdBug(this@loadInterstitial)
            when (AdShowExt.showInterstitialAd(this@loadInterstitial)) {
                is AdResult.Success -> call.invoke(true)
                is AdResult.Failure -> call.invoke(false)
            }
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (_: Exception) {
            call.invoke(false)
        }
    }
}
