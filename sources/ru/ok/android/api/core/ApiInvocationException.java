package ru.ok.android.api.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInvocationException.kt */
/* JADX INFO: loaded from: classes5.dex */
public class ApiInvocationException extends ApiException {
    private final int errorCode;
    private final String errorCustomJson;
    private final String errorCustomKey;
    private final String errorData;
    private final String errorField;
    private final String errorMessage;
    private final ErrorPageInfo errorPage;

    public /* synthetic */ ApiInvocationException(int i, String str, String str2, String str3, String str4, String str5, ErrorPageInfo errorPageInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, str4, str5, (i2 & 64) != 0 ? null : errorPageInfo);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorField() {
        return this.errorField;
    }

    public final String getErrorData() {
        return this.errorData;
    }

    public final String getErrorCustomKey() {
        return this.errorCustomKey;
    }

    public final String getErrorCustomJson() {
        return this.errorCustomJson;
    }

    public ApiInvocationException(int i, String str, String str2, String str3, String str4, String str5, ErrorPageInfo errorPageInfo) {
        super(i + ' ' + str);
        this.errorCode = i;
        this.errorMessage = str;
        this.errorField = str2;
        this.errorData = str3;
        this.errorCustomKey = str4;
        this.errorCustomJson = str5;
        this.errorPage = errorPageInfo;
    }

    public ApiInvocationException(int i, String str) {
        this(i, str, null, null);
    }

    public ApiInvocationException(int i, String str, String str2, String str3) {
        this(i, str, str2, str3, null, null, null, 64, null);
    }

    /* JADX INFO: compiled from: ApiInvocationException.kt */
    public static final class ErrorPageInfo {
        private final String messagePlain;

        public ErrorPageInfo(String messagePlain) {
            Intrinsics.checkNotNullParameter(messagePlain, "messagePlain");
            this.messagePlain = messagePlain;
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "ApiInvocationException{errorCode=" + this.errorCode + ", errorMessage='" + this.errorMessage + "', errorField='" + this.errorField + "', errorData='" + this.errorData + "', errorCustomData=" + this.errorCustomJson + ", errorCustomKey='" + this.errorCustomKey + "'}";
    }
}
