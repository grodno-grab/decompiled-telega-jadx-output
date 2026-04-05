package io.appmetrica.analytics.networkapi;

import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.telegram.tgnet.ConnectionsManager;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkClientSettings {
    private final Integer a;
    private final Integer b;
    private final SSLSocketFactory c;
    private final Boolean d;
    private final Boolean e;
    private final int f;

    public static final class Builder {
        private Integer a;
        private Integer b;
        private SSLSocketFactory c;
        private Boolean d;
        private Boolean e;
        private int f = ConnectionsManager.DEFAULT_DATACENTER_ID;

        public final NetworkClientSettings build() {
            return new NetworkClientSettings(this.a, this.b, this.c, this.d, this.e, this.f, null);
        }

        public final Builder withConnectTimeout(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        public final Builder withInstanceFollowRedirects(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }

        public final Builder withMaxResponseSize(int i) {
            this.f = i;
            return this;
        }

        public final Builder withReadTimeout(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public final Builder withSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.c = sSLSocketFactory;
            return this;
        }

        public final Builder withUseCaches(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }
    }

    public /* synthetic */ NetworkClientSettings(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, num2, sSLSocketFactory, bool, bool2, i);
    }

    public final Integer getConnectTimeout() {
        return this.a;
    }

    public final Boolean getInstanceFollowRedirects() {
        return this.e;
    }

    public final int getMaxResponseSize() {
        return this.f;
    }

    public final Integer getReadTimeout() {
        return this.b;
    }

    public final SSLSocketFactory getSslSocketFactory() {
        return this.c;
    }

    public final Boolean getUseCaches() {
        return this.d;
    }

    public String toString() {
        return "NetworkClientSettings(connectTimeout=" + this.a + ", readTimeout=" + this.b + ", sslSocketFactory=" + this.c + ", useCaches=" + this.d + ", instanceFollowRedirects=" + this.e + ", maxResponseSize=" + this.f + ')';
    }

    private NetworkClientSettings(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, int i) {
        this.a = num;
        this.b = num2;
        this.c = sSLSocketFactory;
        this.d = bool;
        this.e = bool2;
        this.f = i;
    }
}
