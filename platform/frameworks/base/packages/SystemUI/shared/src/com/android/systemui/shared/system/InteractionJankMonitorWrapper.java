/*
 * Copyright (C) 2020 The Android Open Source Project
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

package com.android.systemui.shared.system;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

import com.android.internal.jank.Cuj;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.jank.InteractionJankMonitor.Configuration;

public final class InteractionJankMonitorWrapper {
    // InteractionJankMonitor.getInstance() is a hidden API that the runtime
    // denies for non-privileged apps; resolve it once and degrade to a no-op
    // instead of crashing with NoSuchMethodError in every CUJ call site.
    private static volatile InteractionJankMonitor sMonitor;
    private static volatile boolean sMonitorResolved;

    private static InteractionJankMonitor getMonitorOrNull() {
        if (sMonitorResolved) return sMonitor;
        synchronized (InteractionJankMonitorWrapper.class) {
            if (!sMonitorResolved) {
                try {
                    sMonitor = InteractionJankMonitor.getInstance();
                } catch (Throwable ignored) {
                }
                sMonitorResolved = true;
            }
        }
        return sMonitor;
    }

    /**
     * Begin a trace session.
     *
     * @param v       an attached view.
     * @param cujType the specific {@link Cuj.CujType}.
     */
    public static void begin(View v, @Cuj.CujType int cujType) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return;
        InteractionJankMonitor monitor = getMonitorOrNull();
        if (monitor == null) return;
        try {
            monitor.begin(v, cujType);
        } catch (Throwable ignored) {
        }
    }

    /**
     * Begin a trace session.
     *
     * @param v       an attached view.
     * @param cujType the specific {@link Cuj.CujType}.
     * @param timeout duration to cancel the instrumentation in ms
     */
    public static void begin(View v, @Cuj.CujType int cujType, long timeout) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return;
        InteractionJankMonitor monitor = getMonitorOrNull();
        if (monitor == null) return;
        try {
            Configuration.Builder builder =
                    Configuration.Builder.withView(cujType, v)
                            .setTimeout(timeout);
            monitor.begin(builder);
        } catch (Throwable ignored) {
        }
    }

    /**
     * Begin a trace session.
     *
     * @param v       an attached view.
     * @param cujType the specific {@link Cuj.CujType}.
     * @param tag the tag to distinguish different flow of same type CUJ.
     */
    public static void begin(View v, @Cuj.CujType int cujType, String tag) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return;
        InteractionJankMonitor monitor = getMonitorOrNull();
        if (monitor == null) return;
        try {
            Configuration.Builder builder =
                    Configuration.Builder.withView(cujType, v);
            if (!TextUtils.isEmpty(tag)) {
                builder.setTag(tag);
            }
            monitor.begin(builder);
        } catch (Throwable ignored) {
        }
    }

    /**
     * End a trace session.
     *
     * @param cujType the specific {@link Cuj.CujType}.
     */
    public static void end(@Cuj.CujType int cujType) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return;
        InteractionJankMonitor monitor = getMonitorOrNull();
        if (monitor == null) return;
        try {
            monitor.end(cujType);
        } catch (Throwable ignored) {
        }
    }

    /**
     * Cancel the trace session.
     */
    public static void cancel(@Cuj.CujType int cujType) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return;
        InteractionJankMonitor monitor = getMonitorOrNull();
        if (monitor == null) return;
        try {
            monitor.cancel(cujType);
        } catch (Throwable ignored) {
        }
    }

    /** Return true if currently instrumenting a trace session. */
    public static boolean isInstrumenting(@Cuj.CujType int cujType) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false;
        InteractionJankMonitor monitor = getMonitorOrNull();
        if (monitor == null) return false;
        try {
            return monitor.isInstrumenting(cujType);
        } catch (Throwable ignored) {
            return false;
        }
    }
}
