package ru.ok.android.api.session;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import ru.ok.android.api.core.ApiInvocationException;

/* JADX INFO: compiled from: ApiSessionChangedException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiSessionChangedException extends ApiInvocationException {
    private final String sessionKey;
    private final String sessionSecret;

    public final String getSessionKey() {
        return this.sessionKey;
    }

    public final String getSessionSecret() {
        return this.sessionSecret;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiSessionChangedException(String str, String sessionKey, String sessionSecret) {
        super(107, str);
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(sessionSecret, "sessionSecret");
        this.sessionKey = sessionKey;
        this.sessionSecret = sessionSecret;
    }

    @Override // ru.ok.android.api.core.ApiInvocationException, java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ApiSessionChangedException{sessionKey=");
        sb.append(this.sessionKey);
        sb.append("sessionSecret='");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(this.sessionSecret.hashCode())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        sb.append(str);
        sb.append("', errorCode=");
        sb.append(getErrorCode());
        sb.append(", errorMessage='");
        sb.append(getErrorMessage());
        sb.append("', errorField='");
        sb.append(getErrorField());
        sb.append("', errorData='");
        sb.append(getErrorData());
        sb.append("', errorCustomData=");
        sb.append(getErrorCustomJson());
        sb.append(", errorCustomKey='");
        sb.append(getErrorCustomKey());
        sb.append("'}");
        return sb.toString();
    }
}
