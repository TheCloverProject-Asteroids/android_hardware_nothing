/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.glyph;

import android.app.Application;

import co.aospa.glyph.Constants.Constants;

public class GlyphApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        Constants.CONTEXT = getApplicationContext();
    }
}
