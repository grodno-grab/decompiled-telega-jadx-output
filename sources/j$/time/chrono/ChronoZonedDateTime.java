package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC0783b;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface ChronoZonedDateTime<D extends InterfaceC0783b> extends Temporal, Comparable<ChronoZonedDateTime<?>> {
    ChronoLocalDateTime A();

    ZoneOffset E();

    ChronoZonedDateTime H(ZoneId zoneId);

    ChronoZonedDateTime J(ZoneId zoneId);

    ZoneId U();

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime a(long j, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime b(long j, TemporalUnit temporalUnit);

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.INSTANT_SECONDS || pVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) pVar).B();
            }
            return A().l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int j(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = AbstractC0789h.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                throw new j$.time.temporal.s("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i == 2) {
                return E().getTotalSeconds();
            }
            return A().j(pVar);
        }
        return super.j(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = AbstractC0789h.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 1) {
                return S();
            }
            if (i == 2) {
                return E().getTotalSeconds();
            }
            return A().h(pVar);
        }
        return pVar.s(this);
    }

    default InterfaceC0783b p() {
        return A().p();
    }

    default j$.time.i o() {
        return A().o();
    }

    default k i() {
        return p().i();
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime m(j$.time.temporal.l lVar) {
        return j.s(i(), lVar.d(this));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    default ChronoZonedDateTime f(long j, ChronoUnit chronoUnit) {
        return j.s(i(), super.f(j, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object c(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.g()) {
            return U();
        }
        if (rVar == j$.time.temporal.q.d()) {
            return E();
        }
        if (rVar == j$.time.temporal.q.c()) {
            return o();
        }
        if (rVar == j$.time.temporal.q.a()) {
            return i();
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.l(this);
    }

    default Instant toInstant() {
        return Instant.W(S(), o().a0());
    }

    default long S() {
        return ((p().v() * 86400) + ((long) o().q0())) - ((long) E().getTotalSeconds());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int iCompare = Long.compare(S(), chronoZonedDateTime.S());
        if (iCompare != 0) {
            return iCompare;
        }
        int iA0 = o().a0() - chronoZonedDateTime.o().a0();
        if (iA0 != 0) {
            return iA0;
        }
        int iCompareTo = A().compareTo(chronoZonedDateTime.A());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = U().getId().compareTo(chronoZonedDateTime.U().getId());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC0782a) i()).getId().compareTo(chronoZonedDateTime.i().getId());
    }
}
