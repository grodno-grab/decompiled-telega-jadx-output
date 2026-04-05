package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class Kg implements RemoteConfigMetaInfo {
    public final long a;
    public final long b;

    public Kg(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final Kg a(long j, long j2) {
        return new Kg(j, j2);
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kg)) {
            return false;
        }
        Kg kg = (Kg) obj;
        return this.a == kg.a && this.b == kg.b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getFirstSendTime() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getLastUpdateTime() {
        return this.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RemoteConfigMetaInfoModel(firstSendTime=" + this.a + ", lastUpdateTime=" + this.b + ')';
    }

    public final long a() {
        return this.a;
    }

    public static Kg a(Kg kg, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = kg.a;
        }
        if ((i & 2) != 0) {
            j2 = kg.b;
        }
        kg.getClass();
        return new Kg(j, j2);
    }
}
