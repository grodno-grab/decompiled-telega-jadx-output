package ru.ok.android.commons.http;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpRequest {
    public static final Companion Companion = new Companion(null);
    private final HttpRequestBody body;
    private final HttpHeaders headers;
    private final String logContext;
    private final String method;
    private final int priority;
    private final String url;

    public HttpRequest(int i, String method, String url, HttpHeaders headers, HttpRequestBody httpRequestBody, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.priority = i;
        this.method = method;
        this.url = url;
        this.headers = headers;
        this.body = httpRequestBody;
        this.logContext = str;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public final HttpHeaders getHeaders() {
        return this.headers;
    }

    public final HttpRequestBody getBody() {
        return this.body;
    }

    /* JADX INFO: compiled from: HttpRequest.kt */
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

    /* JADX INFO: compiled from: HttpRequest.kt */
    public static final class Builder {
        private HttpRequestBody body;
        private String logContext;
        private String url;
        private int priority = 16;
        private String method = "GET";
        private final ArrayList headers = new ArrayList();

        public final Builder priority(int i) {
            this.priority = i;
            return this;
        }

        public final Builder method(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.method = method;
            return this;
        }

        public final Builder url(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            return this;
        }

        public final Builder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.add(new HttpHeader(name, value));
            return this;
        }

        public final Builder body(HttpRequestBody httpRequestBody) {
            this.body = httpRequestBody;
            return this;
        }

        public final Builder logContext(String str) {
            this.logContext = str;
            return this;
        }

        public final HttpRequest build() {
            int i = this.priority;
            String str = this.method;
            String str2 = this.url;
            if (str2 != null) {
                return new HttpRequest(i, str, str2, HttpHeaders.Companion.create(this.headers), this.body, this.logContext);
            }
            throw new IllegalStateException("Required value was null.");
        }
    }
}
