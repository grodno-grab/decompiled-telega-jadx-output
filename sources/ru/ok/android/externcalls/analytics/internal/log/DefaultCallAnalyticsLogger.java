package ru.ok.android.externcalls.analytics.internal.log;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;

/* JADX INFO: compiled from: DefaultCallAnalyticsLogger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DefaultCallAnalyticsLogger implements CallAnalyticsLogger {
    private final boolean isDebug;

    @Override // ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger
    public void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isDebug) {
            Log.d(tag, message);
        }
    }

    @Override // ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger
    public void w(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isDebug) {
            Log.w(tag, message);
        }
    }

    @Override // ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger
    public void e(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isDebug) {
            Log.e(tag, message);
        }
    }

    @Override // ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger
    public void e(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.isDebug) {
            Log.e(tag, message, throwable);
        }
    }

    @Override // ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger
    public void v(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isDebug) {
            Log.v(tag, message);
        }
    }
}
