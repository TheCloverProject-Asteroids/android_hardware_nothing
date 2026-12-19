/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.euiccdisabler

import android.content.Context
import android.content.pm.PackageManager
import android.util.Log

object EuiccDisabler {
    private const val TAG = "NothingEuiccDisabler"
    private const val EUICC_PACKAGE = "com.google.android.euicc"

    fun enableOrDisableEuicc(context: Context) {
        val pm = context.packageManager
        val hasEuicc = pm.hasSystemFeature(PackageManager.FEATURE_TELEPHONY_EUICC)
        val targetState =
            if (hasEuicc) PackageManager.COMPONENT_ENABLED_STATE_DEFAULT
            else PackageManager.COMPONENT_ENABLED_STATE_DISABLED

        try {
            if (pm.getApplicationEnabledSetting(EUICC_PACKAGE) != targetState) {
                pm.setApplicationEnabledSetting(EUICC_PACKAGE, targetState, 0)
                Log.i(TAG, "Set $EUICC_PACKAGE enabled state=$targetState (hasEuicc=$hasEuicc)")
            }
        } catch (e: IllegalArgumentException) {
            Log.d(TAG, "$EUICC_PACKAGE not installed, skipping")
        } catch (e: Exception) {
            Log.w(TAG, "Failed to change state for $EUICC_PACKAGE: ${e.message}")
        }
    }
}
