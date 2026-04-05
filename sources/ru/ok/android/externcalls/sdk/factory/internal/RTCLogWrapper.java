package ru.ok.android.externcalls.sdk.factory.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: RTCLogWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RTCLogWrapper implements RTCLog {
    private final Function0 logger;

    public RTCLogWrapper(Function0 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    @Override // ru.ok.android.webrtc.RTCLog
    public void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        RTCLog rTCLog = (RTCLog) this.logger.invoke();
        if (rTCLog != null) {
            rTCLog.log(tag, msg);
        }
    }

    @Override // ru.ok.android.webrtc.RTCLog
    public void logException(String tag, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        RTCLog rTCLog = (RTCLog) this.logger.invoke();
        if (rTCLog != null) {
            rTCLog.logException(tag, msg, throwable);
        }
    }

    @Override // ru.ok.android.webrtc.RTCLog
    public void reportException(String tag, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        RTCLog rTCLog = (RTCLog) this.logger.invoke();
        if (rTCLog != null) {
            rTCLog.reportException(tag, msg, throwable);
        }
    }
}
