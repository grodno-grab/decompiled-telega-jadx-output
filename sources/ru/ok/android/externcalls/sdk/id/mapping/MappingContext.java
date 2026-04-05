package ru.ok.android.externcalls.sdk.id.mapping;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.exceptions.IdMappingResolveCalledException;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: MappingContext.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MappingContext {
    private static final Companion Companion = new Companion(null);
    private final Exception exception;
    private final boolean isIdsMappersLoggingEnabled;
    private final RTCLog rtcLog;

    public MappingContext(RTCLog rtcLog, boolean z) {
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        this.rtcLog = rtcLog;
        this.isIdsMappersLoggingEnabled = z;
        this.exception = z ? new IdMappingResolveCalledException() : null;
    }

    public final void logContextIfNeeded() {
        Exception exc = this.exception;
        if (exc != null) {
            this.rtcLog.reportException("MappingContext", "id mapping resolve called", exc);
        }
    }

    /* JADX INFO: compiled from: MappingContext.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
