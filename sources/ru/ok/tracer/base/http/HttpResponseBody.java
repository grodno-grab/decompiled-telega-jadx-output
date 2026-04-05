package ru.ok.tracer.base.http;

import java.io.Closeable;

/* JADX INFO: compiled from: HttpResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface HttpResponseBody extends Closeable {
    byte[] getBytes();

    String getContentType();
}
