package ru.ok.android.externcalls.sdk.watch_together.exceptions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.watch_together.WatchTogetherError;

/* JADX INFO: compiled from: WatchTogetherException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WatchTogetherException extends RuntimeException {
    private final Throwable cause;
    private final String message;
    private final WatchTogetherError reason;

    public /* synthetic */ WatchTogetherException(WatchTogetherError watchTogetherError, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(watchTogetherError, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : th);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchTogetherException(WatchTogetherError reason, String str, Throwable th) {
        super(str, th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
        this.message = str;
        this.cause = th;
    }
}
