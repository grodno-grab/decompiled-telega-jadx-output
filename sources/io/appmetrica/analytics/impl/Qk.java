package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Qk {
    public final xo a;

    public Qk(xo xoVar) {
        this.a = xoVar;
    }

    public final long a() {
        long jOptLong;
        xo xoVar = this.a;
        synchronized (xoVar) {
            jOptLong = xoVar.a.a().optLong("session_id", -1L);
        }
        long j = jOptLong >= 10000000000L ? 1 + jOptLong : 10000000000L;
        this.a.b(j);
        return j;
    }
}
