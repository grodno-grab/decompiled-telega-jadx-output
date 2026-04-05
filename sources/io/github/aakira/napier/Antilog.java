package io.github.aakira.napier;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Antilog.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Antilog {
    public abstract boolean isEnable(LogLevel logLevel, String str);

    protected abstract void performLog(LogLevel logLevel, String str, Throwable th, String str2);

    public final void log(LogLevel priority, String str, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (isEnable(priority, str)) {
            performLog(priority, str, th, str2);
        }
    }

    public final void rawLog$napier_release(LogLevel priority, String str, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        performLog(priority, str, th, str2);
    }
}
