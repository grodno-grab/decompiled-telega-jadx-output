package ru.ok.android.commons.http;

import java.io.OutputStream;

/* JADX INFO: compiled from: HttpRequestBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface HttpRequestBody {
    default long getContentLength() {
        return -1L;
    }

    void writeTo(OutputStream outputStream);
}
