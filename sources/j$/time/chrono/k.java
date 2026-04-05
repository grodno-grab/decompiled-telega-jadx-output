package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public interface k extends Comparable {
    List C();

    boolean D(long j);

    InterfaceC0783b G(int i, int i2, int i3);

    InterfaceC0783b O();

    l R(int i);

    InterfaceC0783b T(Map map, j$.time.format.F f);

    String V();

    j$.time.temporal.t Y(j$.time.temporal.a aVar);

    String getId();

    InterfaceC0783b r(long j);

    InterfaceC0783b t(TemporalAccessor temporalAccessor);

    int w(l lVar, int i);

    ChronoZonedDateTime x(Instant instant, ZoneId zoneId);

    InterfaceC0783b z(int i, int i2);

    static k F(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        k kVar = (k) temporalAccessor.c(j$.time.temporal.q.a());
        r rVar = r.d;
        if (kVar != null) {
            return kVar;
        }
        Objects.requireNonNull(rVar, "defaultObj");
        return rVar;
    }

    default ChronoLocalDateTime c0(Temporal temporal) {
        try {
            return t(temporal).M(j$.time.i.K(temporal));
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporal.getClass(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [j$.time.chrono.ChronoZonedDateTime] */
    default ChronoZonedDateTime N(Temporal temporal) {
        try {
            ZoneId zoneIdS = ZoneId.s(temporal);
            try {
                temporal = x(Instant.B(temporal), zoneIdS);
                return temporal;
            } catch (DateTimeException unused) {
                return j.B(zoneIdS, null, C0787f.s(this, c0(temporal)));
            }
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporal.getClass(), e);
        }
    }
}
