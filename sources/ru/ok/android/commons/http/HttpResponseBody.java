package ru.ok.android.commons.http;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: compiled from: HttpResponseBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface HttpResponseBody extends Closeable {
    InputStream getStream();
}
