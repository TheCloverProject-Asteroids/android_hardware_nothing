/*
 * Copyright (C) 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.euiccdisabler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootCompletedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (
            intent.action != Intent.ACTION_LOCKED_BOOT_COMPLETED &&
                intent.action != Intent.ACTION_BOOT_COMPLETED
        ) {
            return
        }
        EuiccDisabler.enableOrDisableEuicc(context)
    }
}
