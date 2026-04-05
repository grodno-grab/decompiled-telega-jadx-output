package j$.time.chrono;

import j$.time.Clock;
import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends AbstractC0782a implements Serializable {
    public static final r d = new r();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.k
    public final l R(int i) {
        if (i == 0) {
            return s.BCE;
        }
        if (i == 1) {
            return s.CE;
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    private r() {
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "ISO";
    }

    @Override // j$.time.chrono.k
    public final String V() {
        return "iso8601";
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b G(int i, int i2, int i3) {
        return LocalDate.of(i, i2, i3);
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b z(int i, int i2) {
        return LocalDate.n0(i, i2);
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b r(long j) {
        return LocalDate.m0(j);
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b t(TemporalAccessor temporalAccessor) {
        return LocalDate.K(temporalAccessor);
    }

    @Override // j$.time.chrono.k
    public final ChronoLocalDateTime c0(Temporal temporal) {
        return LocalDateTime.from(temporal);
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime N(Temporal temporal) {
        return ZonedDateTime.B(temporal);
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime x(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.K(instant, zoneId);
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b O() {
        return LocalDate.K(LocalDate.k0(Clock.b()));
    }

    @Override // j$.time.chrono.k
    public final boolean D(long j) {
        return (3 & j) == 0 && (j % 100 != 0 || j % 400 == 0);
    }

    @Override // j$.time.chrono.k
    public final int w(l lVar, int i) {
        if (lVar instanceof s) {
            return lVar == s.CE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.k
    public final List C() {
        return j$.time.c.c(s.values());
    }

    @Override // j$.time.chrono.AbstractC0782a, j$.time.chrono.k
    public final InterfaceC0783b T(Map map, j$.time.format.F f) {
        return (LocalDate) super.T(map, f);
    }

    @Override // j$.time.chrono.AbstractC0782a
    final void W(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.f0(l.longValue());
            }
            AbstractC0782a.q(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) Math.floorMod(l.longValue(), r4)) + 1);
            AbstractC0782a.q(map, j$.time.temporal.a.YEAR, Math.floorDiv(l.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.AbstractC0782a
    final InterfaceC0783b a0(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.f0(l.longValue());
            }
            Long l2 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l2 != null) {
                if (l2.longValue() == 1) {
                    AbstractC0782a.q(map, j$.time.temporal.a.YEAR, l.longValue());
                    return null;
                }
                if (l2.longValue() == 0) {
                    AbstractC0782a.q(map, j$.time.temporal.a.YEAR, Math.subtractExact(1L, l.longValue()));
                    return null;
                }
                throw new DateTimeException("Invalid value for era: " + l2);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            Long l3 = (Long) map.get(aVar2);
            if (f != j$.time.format.F.STRICT) {
                AbstractC0782a.q(map, aVar2, (l3 == null || l3.longValue() > 0) ? l.longValue() : Math.subtractExact(1L, l.longValue()));
                return null;
            }
            if (l3 != null) {
                long jLongValue = l3.longValue();
                long jLongValue2 = l.longValue();
                if (jLongValue <= 0) {
                    jLongValue2 = Math.subtractExact(1L, jLongValue2);
                }
                AbstractC0782a.q(map, aVar2, jLongValue2);
                return null;
            }
            map.put(aVar, l);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        aVar3.f0(((Long) map.get(aVar3)).longValue());
        return null;
    }

    @Override // j$.time.chrono.AbstractC0782a
    final InterfaceC0783b X(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iE0 = aVar.e0(((Long) map.remove(aVar)).longValue());
        boolean z = true;
        if (f == j$.time.format.F.LENIENT) {
            return LocalDate.of(iE0, 1, 1).p0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).plusDays(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iE02 = aVar2.e0(((Long) map.remove(aVar2)).longValue());
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iE03 = aVar3.e0(((Long) map.remove(aVar3)).longValue());
        if (f == j$.time.format.F.SMART) {
            if (iE02 == 4 || iE02 == 6 || iE02 == 9 || iE02 == 11) {
                iE03 = Math.min(iE03, 30);
            } else if (iE02 == 2) {
                j$.time.k kVar = j$.time.k.FEBRUARY;
                long j = iE0;
                int i = j$.time.s.b;
                if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                    z = false;
                }
                iE03 = Math.min(iE03, kVar.B(z));
            }
        }
        return LocalDate.of(iE0, iE02, iE03);
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.t Y(j$.time.temporal.a aVar) {
        return aVar.B();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    Object writeReplace() {
        return new D((byte) 1, this);
    }
}
