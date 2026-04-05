package ru.ok.tracer.base.http;

import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpResponse implements Closeable {
    private final HttpResponseBody body;
    private final String message;
    private final int statusCode;

    public HttpResponse(int i, String message, HttpResponseBody httpResponseBody) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i;
        this.message = message;
        this.body = httpResponseBody;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final HttpResponseBody getBody() {
        return this.body;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        HttpResponseBody httpResponseBody = this.body;
        if (httpResponseBody != null) {
            httpResponseBody.close();
        }
    }
}
