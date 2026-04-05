package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC0783b;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public interface ChronoLocalDateTime<D extends InterfaceC0783b> extends Temporal, j$.time.temporal.l, Comparable<ChronoLocalDateTime<?>> {
    ChronoZonedDateTime I(ZoneId zoneId);

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime a(long j, j$.time.temporal.p pVar);

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime b(long j, TemporalUnit temporalUnit);

    j$.time.i o();

    InterfaceC0783b p();

    default k i() {
        return p().i();
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    default ChronoLocalDateTime m(LocalDate localDate) {
        return C0787f.s(i(), localDate.d(this));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    default ChronoLocalDateTime f(long j, ChronoUnit chronoUnit) {
        return C0787f.s(i(), super.f(j, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object c(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d()) {
            return null;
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

    @Override // j$.time.temporal.l
    default Temporal d(Temporal temporal) {
        return temporal.a(p().v(), j$.time.temporal.a.EPOCH_DAY).a(o().p0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default Instant toInstant(ZoneOffset zoneOffset) {
        return Instant.W(d0(zoneOffset), o().a0());
    }

    default long d0(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((p().v() * 86400) + ((long) o().q0())) - ((long) zoneOffset.getTotalSeconds());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        int iCompareTo = p().compareTo(chronoLocalDateTime.p());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = o().compareTo(chronoLocalDateTime.o());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC0782a) i()).getId().compareTo(chronoLocalDateTime.i().getId());
    }
}
