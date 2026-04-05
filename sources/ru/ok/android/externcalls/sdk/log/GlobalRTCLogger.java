package ru.ok.android.externcalls.sdk.log;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: GlobalRTClLog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class GlobalRTCLogger {
    public static final GlobalRTCLogger INSTANCE = new GlobalRTCLogger();
    private static WeakReference log = new WeakReference(null);

    private GlobalRTCLogger() {
    }

    public static final void setLog(RTCLog log2) {
        Intrinsics.checkNotNullParameter(log2, "log");
        log = new WeakReference(log2);
    }

    public static final void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        RTCLog rTCLog = (RTCLog) log.get();
        if (rTCLog != null) {
            rTCLog.log(tag, msg);
        }
    }

    public static final void logException(String tag, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        RTCLog rTCLog = (RTCLog) log.get();
        if (rTCLog != null) {
            rTCLog.logException(tag, msg, throwable);
        }
    }
}
