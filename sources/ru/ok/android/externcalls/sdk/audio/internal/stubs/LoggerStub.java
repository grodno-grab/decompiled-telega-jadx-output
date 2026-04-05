package ru.ok.android.externcalls.sdk.audio.internal.stubs;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.Logger;

/* JADX INFO: compiled from: LoggerStub.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LoggerStub implements Logger {
    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void d(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void e(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void e(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void v(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // ru.ok.android.externcalls.sdk.audio.Logger
    public void w(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
