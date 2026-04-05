package ru.ok.android.commons.http;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpResponse implements Closeable {
    public static final Companion Companion = new Companion(null);
    private final HttpResponseBody body;
    private final HttpHeaders headers;
    private final int statusCode;

    public /* synthetic */ HttpResponse(int i, HttpHeaders httpHeaders, HttpResponseBody httpResponseBody, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, httpHeaders, httpResponseBody);
    }

    public static final Builder builder() {
        return Companion.builder();
    }

    private HttpResponse(int i, HttpHeaders httpHeaders, HttpResponseBody httpResponseBody) {
        this.statusCode = i;
        this.headers = httpHeaders;
        this.body = httpResponseBody;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final HttpHeaders getHeaders() {
        return this.headers;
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

    /* JADX INFO: compiled from: HttpResponse.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    /* JADX INFO: compiled from: HttpResponse.kt */
    public static final class Builder {
        private HttpResponseBody body;
        private int code = 200;
        private final ArrayList headers = new ArrayList();

        public final Builder statusCode(int i) {
            this.code = i;
            return this;
        }

        public final Builder body(HttpResponseBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
            return this;
        }

        public final Builder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.add(new HttpHeader(name, value));
            return this;
        }

        public final HttpResponse build() {
            return new HttpResponse(this.code, HttpHeaders.Companion.create(this.headers), this.body, null);
        }
    }
}
