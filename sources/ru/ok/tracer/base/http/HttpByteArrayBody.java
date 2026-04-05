package ru.ok.tracer.base.http;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpByteArrayBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpByteArrayBody implements HttpRequestBody, HttpResponseBody {
    private final byte[] bytes;
    private final String contentType;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public HttpByteArrayBody(String contentType, byte[] bytes) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.contentType = contentType;
        this.bytes = bytes;
    }

    @Override // ru.ok.tracer.base.http.HttpRequestBody, ru.ok.tracer.base.http.HttpResponseBody
    public String getContentType() {
        return this.contentType;
    }

    @Override // ru.ok.tracer.base.http.HttpResponseBody
    public byte[] getBytes() {
        return this.bytes;
    }

    @Override // ru.ok.tracer.base.http.HttpRequestBody
    public long getContentLength() {
        return getBytes().length;
    }

    @Override // ru.ok.tracer.base.http.HttpRequestBody
    public void writeTo(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.write(getBytes());
    }
}
