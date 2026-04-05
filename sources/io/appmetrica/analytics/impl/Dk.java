package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class Dk {
    public final X4 a;
    public final Uk b;
    public final Gk c;
    public long d;
    public long e;
    public AtomicLong f;
    public boolean g;
    public volatile Sk h;
    public long i;
    public long j;
    public final SystemTimeProvider k;

    public Dk(X4 x4, Uk uk, Gk gk, SystemTimeProvider systemTimeProvider) {
        this.a = x4;
        this.b = uk;
        this.c = gk;
        this.k = systemTimeProvider;
        a();
    }

    public final void a() {
        Gk gk = this.c;
        long jElapsedRealtime = this.k.elapsedRealtime();
        Long l = gk.c;
        if (l != null) {
            jElapsedRealtime = l.longValue();
        }
        this.e = jElapsedRealtime;
        Long l2 = this.c.b;
        this.d = l2 == null ? -1L : l2.longValue();
        Long l3 = this.c.e;
        this.f = new AtomicLong(l3 == null ? 0L : l3.longValue());
        Boolean bool = this.c.f;
        this.g = bool == null ? true : bool.booleanValue();
        Long l4 = this.c.g;
        long jLongValue = l4 != null ? l4.longValue() : 0L;
        this.i = jLongValue;
        Gk gk2 = this.c;
        long jLongValue2 = jLongValue - this.e;
        Long l5 = gk2.h;
        if (l5 != null) {
            jLongValue2 = l5.longValue();
        }
        this.j = jLongValue2;
    }

    public final String toString() {
        return "Session{id=" + this.d + ", creationTime=" + this.e + ", currentReportId=" + this.f + ", sessionRequestParams=" + this.h + ", sleepStart=" + this.i + '}';
    }
}
