package com.nuvio.app.features.reshaped.livetv

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Reshaped Live TV is a first-class navigation destination, not an optional tab. */
object LiveTvTabSettings {
    private val mutableEnabled = MutableStateFlow(true)
    val enabled = mutableEnabled.asStateFlow()

    fun ensureLoaded() {
        // Keep the tab visible even when an older installation or synced settings document
        // contains the former opt-out value.
        mutableEnabled.value = true
    }

    /** Compatibility for older sync documents; Live TV visibility is always enabled. */
    @Suppress("UNUSED_PARAMETER")
    fun setEnabled(value: Boolean) {
        mutableEnabled.value = true
        LiveTvStorage.saveTabEnabled(true)
    }
}
