package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiRequestException.kt */
/* JADX INFO: loaded from: classes5.dex */
public class ApiRequestException extends ApiException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRequestException(Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    public ApiRequestException(String str) {
        super(str);
    }

    public ApiRequestException(String str, Throwable th) {
        super(str, th);
    }
}
