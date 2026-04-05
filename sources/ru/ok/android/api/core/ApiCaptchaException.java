package ru.ok.android.api.core;

/* JADX INFO: compiled from: ApiCaptchaException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiCaptchaException extends ApiInvocationException {
    private final String verificationUrl;

    public ApiCaptchaException(String str, String str2, String str3, String str4, String str5, String str6) {
        super(403, str, str3, str4, str5, str6, null, 64, null);
        this.verificationUrl = str2;
    }
}
