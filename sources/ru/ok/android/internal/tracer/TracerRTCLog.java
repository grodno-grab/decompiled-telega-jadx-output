package ru.ok.android.internal.tracer;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: TracerRTCLog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerRTCLog implements RTCLog {
    private final RTCLog delegate;
    private final TracerLiteFacade tracer;

    public TracerRTCLog(TracerLiteFacade tracer, RTCLog delegate) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.tracer = tracer;
        this.delegate = delegate;
    }

    @Override // ru.ok.android.webrtc.RTCLog
    public void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.delegate.log(tag, msg);
    }

    @Override // ru.ok.android.webrtc.RTCLog
    public void logException(String tag, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.delegate.logException(tag, msg, throwable);
    }

    @Override // ru.ok.android.webrtc.RTCLog
    public void reportException(String tag, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.delegate.reportException(tag, msg, throwable);
        TracerLiteFacade.reportCrash$default(this.tracer, throwable, null, 2, null);
    }
}
