package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0447ng {
    public final String a;
    public final long b;
    public final long c;
    public final EnumC0422mg d;

    public C0447ng(byte[] bArr) throws InvalidProtocolBufferNanoException {
        C0472og c0472ogA = C0472og.a(bArr);
        this.a = c0472ogA.a;
        this.b = c0472ogA.c;
        this.c = c0472ogA.b;
        this.d = a(c0472ogA.d);
    }

    public final byte[] a() {
        C0472og c0472og = new C0472og();
        c0472og.a = this.a;
        c0472og.c = this.b;
        c0472og.b = this.c;
        int iOrdinal = this.d.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 0;
            }
        }
        c0472og.d = i;
        return MessageNano.toByteArray(c0472og);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0447ng.class != obj.getClass()) {
            return false;
        }
        C0447ng c0447ng = (C0447ng) obj;
        return this.b == c0447ng.b && this.c == c0447ng.c && this.a.equals(c0447ng.a) && this.d == c0447ng.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return this.d.hashCode() + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "ReferrerInfo{installReferrer='" + this.a + "', referrerClickTimestampSeconds=" + this.b + ", installBeginTimestampSeconds=" + this.c + ", source=" + this.d + '}';
    }

    public C0447ng(String str, long j, long j2, EnumC0422mg enumC0422mg) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = enumC0422mg;
    }

    public static EnumC0422mg a(int i) {
        if (i == 1) {
            return EnumC0422mg.c;
        }
        if (i != 2) {
            return EnumC0422mg.b;
        }
        return EnumC0422mg.d;
    }
}
