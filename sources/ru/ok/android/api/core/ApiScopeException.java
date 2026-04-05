package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiScopeException.kt */
/* JADX INFO: loaded from: classes5.dex */
public class ApiScopeException extends ApiConfigException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiScopeException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public ApiScopeException(String str, Throwable th) {
        super(str, th);
    }
}
