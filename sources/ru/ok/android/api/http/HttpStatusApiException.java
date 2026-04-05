package ru.ok.android.api.http;

import ru.ok.android.api.core.ApiException;

/* JADX INFO: compiled from: HttpStatusApiException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpStatusApiException extends ApiException {
    private final int statusCode;

    public HttpStatusApiException(int i) {
        super("HTTP " + i);
        this.statusCode = i;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }
}
