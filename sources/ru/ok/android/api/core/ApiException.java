package ru.ok.android.api.core;

/* JADX INFO: compiled from: ApiException.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApiException extends Exception {
    public ApiException(Throwable th) {
        super(th);
    }

    public ApiException(String str) {
        super(str);
    }

    public ApiException(String str, Throwable th) {
        super(str, th);
    }
}
