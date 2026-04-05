package ru.ok.android.sdk.api;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.api.core.ApiInvocationException;

/* JADX INFO: compiled from: ApiErrorCases.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApiErrorCasesKt {
    public static final boolean isAuthError(ApiInvocationException apiInvocationException) {
        String errorMessage;
        Intrinsics.checkNotNullParameter(apiInvocationException, "<this>");
        if (apiInvocationException.getErrorCode() == 102 || apiInvocationException.getErrorCode() == 103) {
            return true;
        }
        return apiInvocationException.getErrorCode() == 100 && (((errorMessage = apiInvocationException.getErrorMessage()) != null && StringsKt.contains$default((CharSequence) errorMessage, (CharSequence) "session_key", false, 2, (Object) null)) || Intrinsics.areEqual(apiInvocationException.getErrorField(), "session_key"));
    }
}
