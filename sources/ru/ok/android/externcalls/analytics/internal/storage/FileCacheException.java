package ru.ok.android.externcalls.analytics.internal.storage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileCacheException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FileCacheException extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheException(Throwable cause) {
        super("File cache error", cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
