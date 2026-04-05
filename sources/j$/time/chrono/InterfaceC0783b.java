package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC0783b extends Temporal, j$.time.temporal.l, Comparable {
    InterfaceC0783b P(j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    InterfaceC0783b a(long j, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.Temporal
    InterfaceC0783b b(long j, TemporalUnit temporalUnit);

    boolean equals(Object obj);

    int hashCode();

    k i();

    InterfaceC0783b m(j$.time.temporal.l lVar);

    @Override // j$.time.temporal.Temporal
    long n(Temporal temporal, TemporalUnit temporalUnit);

    String toString();

    default l u() {
        return i().R(j(j$.time.temporal.a.ERA));
    }

    default boolean Q() {
        return i().D(h(j$.time.temporal.a.YEAR));
    }

    default int L() {
        return Q() ? 366 : 365;
    }

    @Override // j$.time.temporal.TemporalAccessor
    default boolean g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).X();
        }
        return pVar != null && pVar.a0(this);
    }

    @Override // j$.time.temporal.Temporal
    default InterfaceC0783b f(long j, TemporalUnit temporalUnit) {
        return AbstractC0785d.s(i(), super.f(j, temporalUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object c(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d() || rVar == j$.time.temporal.q.c()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.a()) {
            return i();
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.DAYS;
        }
        return rVar.l(this);
    }

    @Override // j$.time.temporal.l
    default Temporal d(Temporal temporal) {
        return temporal.a(v(), j$.time.temporal.a.EPOCH_DAY);
    }

    default ChronoLocalDateTime M(j$.time.i iVar) {
        return C0787f.B(this, iVar);
    }

    default long v() {
        return h(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Z */
    default int compareTo(InterfaceC0783b interfaceC0783b) {
        int iCompare = Long.compare(v(), interfaceC0783b.v());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC0782a) i()).getId().compareTo(interfaceC0783b.i().getId());
    }
}
