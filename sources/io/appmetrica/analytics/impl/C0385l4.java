package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0385l4 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final Boolean f;

    public C0385l4(C0334j4 c0334j4) {
        this.a = c0334j4.a;
        this.b = c0334j4.b;
        this.c = c0334j4.c;
        this.d = c0334j4.d;
        this.e = c0334j4.e;
        this.f = c0334j4.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0385l4.class != obj.getClass()) {
            return false;
        }
        C0385l4 c0385l4 = (C0385l4) obj;
        if (this.a != c0385l4.a || this.b != c0385l4.b || this.c != c0385l4.c || this.d != c0385l4.d || this.e != c0385l4.e) {
            return false;
        }
        Boolean bool = this.f;
        Boolean bool2 = c0385l4.f;
        return bool != null ? bool.equals(bool2) : bool2 == null;
    }

    public final int hashCode() {
        int i = (((((((((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        Boolean bool = this.f;
        return i + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "CollectingFlags{permissionsCollectingEnabled=" + this.a + ", featuresCollectingEnabled=" + this.b + ", googleAid=" + this.c + ", simInfo=" + this.d + ", huaweiOaid=" + this.e + ", sslPinning=" + this.f + '}';
    }
}
