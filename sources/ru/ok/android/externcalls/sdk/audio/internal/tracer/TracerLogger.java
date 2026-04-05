package ru.ok.android.externcalls.sdk.audio.internal.tracer;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.Logger;

/* JADX INFO: compiled from: TracerLogger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLogger implements Logger {
    private final Logger delegate;
    private final TracerLiteFacade tracer;

    public TracerLogger(TracerLiteFacade tracer, Logger delegate) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.tracer = tracer;
        this.delegate = delegate;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void v(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.delegate.v(tag, message);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.delegate.d(tag, message);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void d(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.delegate.d(tag, message, throwable);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void w(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.delegate.w(tag, message);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void e(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        this.delegate.e(tag, message);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void e(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.delegate.e(tag, message, throwable);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void reportError(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.delegate.reportError(tag, message, throwable);
        TracerLiteFacade.reportCrash$default(this.tracer, throwable, null, 2, null);
    }
}
