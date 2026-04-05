package ru.ok.android.externcalls.analytics.log;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallAnalyticsLogger.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface CallAnalyticsLogger {
    void d(String str, String str2);

    void e(String str, String str2);

    void e(String str, String str2, Throwable th);

    void v(String str, String str2);

    void w(String str, String str2);

    default void report(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        e(tag, message, throwable);
    }
}
