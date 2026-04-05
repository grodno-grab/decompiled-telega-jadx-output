package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0682x2 {
    public final EnumC0657w2 a;
    public final Boolean b;

    public C0682x2(EnumC0657w2 enumC0657w2, Boolean bool) {
        this.a = enumC0657w2;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0682x2.class != obj.getClass()) {
            return false;
        }
        C0682x2 c0682x2 = (C0682x2) obj;
        if (this.a != c0682x2.a) {
            return false;
        }
        Boolean bool = this.b;
        return bool != null ? bool.equals(c0682x2.b) : c0682x2.b == null;
    }

    public final int hashCode() {
        EnumC0657w2 enumC0657w2 = this.a;
        int iHashCode = (enumC0657w2 != null ? enumC0657w2.hashCode() : 0) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "BackgroundRestrictionsState{mAppStandByBucket=" + this.a + ", mBackgroundRestricted=" + this.b + '}';
    }
}
