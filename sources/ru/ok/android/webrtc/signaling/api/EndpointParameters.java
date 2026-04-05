package ru.ok.android.webrtc.signaling.api;

import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okcalls.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class EndpointParameters {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final Long g;
    public final String h;
    public final String i;
    public final int j;
    public final String k;
    public final Integer l;
    public final String m;
    public final String n;
    public final String o;
    public final Locale p;
    public final String q;

    public static final class Builder {
        public String a;
        public String b;
        public String c;
        public int d;
        public String e;
        public String f;
        public Long g;
        public String h;
        public String i;
        public int j;
        public String k;
        public Integer l;
        public String m;
        public String n;
        public String o;
        public Locale p;
        public String q;

        public final EndpointParameters build() {
            Objects.requireNonNull(this.a, "conversation id must not be null");
            Objects.requireNonNull(this.e, "endpointBaseUrl must not be null");
            Objects.requireNonNull(this.f, "appVersion must not be null");
            Objects.requireNonNull(this.h, "clientType must not be null");
            Objects.requireNonNull(this.k, "capabilities must not be null");
            String str = this.a;
            Intrinsics.checkNotNull(str);
            String str2 = this.b;
            String str3 = this.c;
            int i = this.d;
            String str4 = this.e;
            Intrinsics.checkNotNull(str4);
            String str5 = this.f;
            Intrinsics.checkNotNull(str5);
            Long l = this.g;
            String str6 = this.h;
            Intrinsics.checkNotNull(str6);
            String str7 = this.i;
            int i2 = this.j;
            String str8 = this.k;
            Intrinsics.checkNotNull(str8);
            return new EndpointParameters(str, str2, str3, i, str4, str5, l, str6, str7, i2, str8, this.l, this.m, this.n, this.o, this.p, this.q, null);
        }

        public final Builder setAppVersion(String str) {
            this.f = str;
            return this;
        }

        public final Builder setCapabilities(String str) {
            this.k = str;
            return this;
        }

        public final Builder setClientType(String str) {
            this.h = str;
            return this;
        }

        public final Builder setCompression(String str) {
            this.q = str;
            return this;
        }

        public final Builder setConversationId(String str) {
            this.a = str;
            return this;
        }

        public final Builder setDeviceIdx(int i) {
            this.d = i;
            return this;
        }

        public final Builder setEndpointBaseUrl(String str) {
            this.e = str;
            return this;
        }

        public final Builder setIspAsNo(Integer num) {
            this.l = num;
            return this;
        }

        public final Builder setIspAsOrg(String str) {
            this.m = str;
            return this;
        }

        public final Builder setLocCc(String str) {
            this.n = str;
            return this;
        }

        public final Builder setLocReg(String str) {
            this.o = str;
            return this;
        }

        public final Builder setLocale(Locale locale) {
            this.p = locale;
            return this;
        }

        public final Builder setPeerid(Long l) {
            this.g = l;
            return this;
        }

        public final Builder setProtocolVersion(int i) {
            this.j = i;
            return this;
        }

        public final Builder setToken(String str) {
            this.b = str;
            return this;
        }

        public final Builder setUserId(String str) {
            this.c = str;
            return this;
        }
    }

    public /* synthetic */ EndpointParameters(String str, String str2, String str3, int i, String str4, String str5, Long l, String str6, String str7, int i2, String str8, Integer num, String str9, String str10, String str11, Locale locale, String str12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, str4, str5, l, str6, str7, i2, str8, num, str9, str10, str11, locale, str12);
    }

    public final EndpointParameters copy(String conversationId, String str, String str2, int i, String endpointBaseUrl, String appVersion, Long l, String clientType, String str3, int i2, String capabilities, Integer num, String str4, String str5, String str6, Locale locale, String str7) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(endpointBaseUrl, "endpointBaseUrl");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        return new EndpointParameters(conversationId, str, str2, i, endpointBaseUrl, appVersion, l, clientType, str3, i2, capabilities, num, str4, str5, str6, locale, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndpointParameters)) {
            return false;
        }
        EndpointParameters endpointParameters = (EndpointParameters) obj;
        return Intrinsics.areEqual(this.a, endpointParameters.a) && Intrinsics.areEqual(this.b, endpointParameters.b) && Intrinsics.areEqual(this.c, endpointParameters.c) && this.d == endpointParameters.d && Intrinsics.areEqual(this.e, endpointParameters.e) && Intrinsics.areEqual(this.f, endpointParameters.f) && Intrinsics.areEqual(this.g, endpointParameters.g) && Intrinsics.areEqual(this.h, endpointParameters.h) && Intrinsics.areEqual(this.i, endpointParameters.i) && this.j == endpointParameters.j && Intrinsics.areEqual(this.k, endpointParameters.k) && Intrinsics.areEqual(this.l, endpointParameters.l) && Intrinsics.areEqual(this.m, endpointParameters.m) && Intrinsics.areEqual(this.n, endpointParameters.n) && Intrinsics.areEqual(this.o, endpointParameters.o) && Intrinsics.areEqual(this.p, endpointParameters.p) && Intrinsics.areEqual(this.q, endpointParameters.q);
    }

    public final String getAppVersion() {
        return this.f;
    }

    public final String getCapabilities() {
        return this.k;
    }

    public final String getClientType() {
        return this.h;
    }

    public final String getCompression() {
        return this.q;
    }

    public final String getConversationId() {
        return this.a;
    }

    public final int getDeviceIndex() {
        return this.d;
    }

    public final String getEndpointBaseUrl() {
        return this.e;
    }

    public final Integer getIspAsNo() {
        return this.l;
    }

    public final String getIspAsOrg() {
        return this.m;
    }

    public final String getLocCc() {
        return this.n;
    }

    public final String getLocReg() {
        return this.o;
    }

    public final Locale getLocale() {
        return this.p;
    }

    public final Long getPeerId() {
        return this.g;
    }

    public final int getProtocolVersion() {
        return this.j;
    }

    public final String getStartUrlType() {
        return this.i;
    }

    public final String getToken() {
        return this.b;
    }

    public final String getUserId() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (this.f.hashCode() + ((this.e.hashCode() + x0.a(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31)) * 31)) * 31;
        Long l = this.g;
        int iHashCode4 = (this.h.hashCode() + ((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str3 = this.i;
        int iHashCode5 = (this.k.hashCode() + x0.a(this.j, (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31)) * 31;
        Integer num = this.l;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.m;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Locale locale = this.p;
        int iHashCode10 = (iHashCode9 + (locale == null ? 0 : locale.hashCode())) * 31;
        String str7 = this.q;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "EndpointParameters(conversationId=" + this.a + ", token=" + this.b + ", userId=" + this.c + ", deviceIndex=" + this.d + ", endpointBaseUrl=" + this.e + ", appVersion=" + this.f + ", peerId=" + this.g + ", clientType=" + this.h + ", startUrlType=" + this.i + ", protocolVersion=" + this.j + ", capabilities=" + this.k + ", ispAsNo=" + this.l + ", ispAsOrg=" + this.m + ", locCc=" + this.n + ", locReg=" + this.o + ", locale=" + this.p + ", compression=" + this.q + ")";
    }

    public EndpointParameters(String str, String str2, String str3, int i, String str4, String str5, Long l, String str6, String str7, int i2, String str8, Integer num, String str9, String str10, String str11, Locale locale, String str12) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = str5;
        this.g = l;
        this.h = str6;
        this.i = str7;
        this.j = i2;
        this.k = str8;
        this.l = num;
        this.m = str9;
        this.n = str10;
        this.o = str11;
        this.p = locale;
        this.q = str12;
    }
}
