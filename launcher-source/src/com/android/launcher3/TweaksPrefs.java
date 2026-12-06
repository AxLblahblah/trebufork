/*
 * Copyright (C) 2025 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.android.launcher3;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * trebufork: preferences for the Clear all button restyle (Material You color, corner
 * radius, optional icon) and the widget grid alignment (auto inset plus horizontal /
 * vertical fine-tuning offsets). Persisted in the launcher prefs file through the
 * standard androidx preference controls in R.xml.launcher_preferences.
 */
public final class TweaksPrefs {

    public static final String CLEAR_ALL_RADIUS_KEY = "pref_clear_all_radius";
    public static final String CLEAR_ALL_ICON_KEY = "pref_clear_all_icon";
    public static final String WIDGET_H_OFFSET_KEY = "pref_widget_h_offset";
    public static final String WIDGET_V_OFFSET_KEY = "pref_widget_v_offset";

    /** Default corner radius (dp) that renders as a fully rounded pill. */
    public static final int DEFAULT_CLEAR_ALL_RADIUS_DP = 40;
    public static final int MAX_CLEAR_ALL_RADIUS_DP = 40;
    /** Widget fine-tuning offsets (dp). */
    public static final int WIDGET_OFFSET_MIN_DP = -16;
    public static final int WIDGET_OFFSET_MAX_DP = 16;

    private TweaksPrefs() {
    }

    private static SharedPreferences prefs(Context context) {
        return LauncherPrefs.getPrefs(context);
    }

    public static int getClearAllRadiusDp(Context context) {
        return prefs(context).getInt(CLEAR_ALL_RADIUS_KEY, DEFAULT_CLEAR_ALL_RADIUS_DP);
    }

    public static boolean showClearAllIcon(Context context) {
        return prefs(context).getBoolean(CLEAR_ALL_ICON_KEY, true);
    }

    public static int getWidgetOffsetXDp(Context context) {
        return prefs(context).getInt(WIDGET_H_OFFSET_KEY, 0);
    }

    public static int getWidgetOffsetYDp(Context context) {
        return prefs(context).getInt(WIDGET_V_OFFSET_KEY, 0);
    }
}
