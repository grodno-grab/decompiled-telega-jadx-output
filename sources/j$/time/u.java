package j$.time;

import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes7.dex */
final class u implements TemporalAccessor {
    final /* synthetic */ ZoneId a;

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.p pVar) {
        return false;
    }

    u(ZoneId zoneId) {
        this.a = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        throw new j$.time.temporal.s(b.a("Unsupported field: ", pVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object c(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.g()) {
            return this.a;
        }
        return super.c(rVar);
    }
}
