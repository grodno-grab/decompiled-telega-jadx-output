package j$.time.temporal;

import j$.time.LocalDate;

/* JADX INFO: loaded from: classes7.dex */
public interface Temporal extends TemporalAccessor {
    Temporal a(long j, p pVar);

    Temporal b(long j, TemporalUnit temporalUnit);

    long n(Temporal temporal, TemporalUnit temporalUnit);

    /* JADX INFO: renamed from: e */
    default Temporal m(LocalDate localDate) {
        return localDate.d(this);
    }

    default Temporal f(long j, TemporalUnit temporalUnit) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j, temporalUnit);
    }
}
