package io.appmetrica.analytics.networkapi;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class Request {
    private final String a;
    private final Method b;
    private final byte[] c;
    private final Map d;

    public static final class Builder {
        private final String a;
        private Method b = Method.GET;
        private byte[] c = new byte[0];
        private final LinkedHashMap d = new LinkedHashMap();

        public Builder(String str) {
            this.a = str;
        }

        public final Builder addHeader(String str, String str2) {
            this.d.put(str, str2);
            return this;
        }

        public final Request build() {
            return new Request(this.a, this.b, this.c, MapsKt.toMap(this.d), null);
        }

        public final Builder withBody(byte[] bArr) {
            this.c = bArr;
            return this;
        }

        public final Builder withMethod(Method method) {
            this.b = method;
            return this;
        }
    }

    public enum Method {
        GET("GET"),
        POST("POST");

        private final String a;

        Method(String str) {
            this.a = str;
        }

        public final String getMethodName() {
            return this.a;
        }
    }

    public /* synthetic */ Request(String str, Method method, byte[] bArr, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, method, bArr, map);
    }

    public final byte[] getBody() {
        return this.c;
    }

    public final Map<String, String> getHeaders() {
        return this.d;
    }

    public final Method getMethod() {
        return this.b;
    }

    public final String getUrl() {
        return this.a;
    }

    public String toString() {
        return "Request(url='" + this.a + "', method='" + this.b + "', bodyLength=" + this.c.length + ", headers=" + this.d + ')';
    }

    private Request(String str, Method method, byte[] bArr, Map map) {
        this.a = str;
        this.b = method;
        this.c = bArr;
        this.d = map;
    }
}
