package ru.ok.android.externcalls.sdk.api;

/* JADX INFO: loaded from: classes5.dex */
public class ExternApiException extends RuntimeException {
    private final int errorCode;
    private final String extendedError;

    public ExternApiException(String str, Throwable th, int i, String str2) {
        super(str, th);
        this.errorCode = i;
        this.extendedError = str2;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "ExternApiException{errorCode=" + this.errorCode + '}';
    }
}
