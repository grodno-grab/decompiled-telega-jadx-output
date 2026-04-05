package j$.time.chrono;

import j$.time.Clock;
import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends AbstractC0782a implements Serializable {
    public static final u d = new u();
    private static final long serialVersionUID = 459996390165777884L;

    private u() {
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.k
    public final String V() {
        return "japanese";
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b G(int i, int i2, int i3) {
        return new w(LocalDate.of(i, i2, i3));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b z(int i, int i2) {
        return new w(LocalDate.n0(i, i2));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b r(long j) {
        return new w(LocalDate.m0(j));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b O() {
        return new w(LocalDate.K(LocalDate.k0(Clock.b())));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b t(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof w) {
            return (w) temporalAccessor;
        }
        return new w(LocalDate.K(temporalAccessor));
    }

    @Override // j$.time.chrono.k
    public final boolean D(long j) {
        return r.d.D(j);
    }

    @Override // j$.time.chrono.k
    public final int w(l lVar, int i) {
        if (!(lVar instanceof x)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        x xVar = (x) lVar;
        int year = (xVar.t().getYear() + i) - 1;
        if (i == 1) {
            return year;
        }
        if (year < -999999999 || year > 999999999 || year < xVar.t().getYear() || lVar != x.r(LocalDate.of(year, 1, 1))) {
            throw new DateTimeException("Invalid yearOfEra value");
        }
        return year;
    }

    @Override // j$.time.chrono.k
    public final l R(int i) {
        return x.x(i);
    }

    @Override // j$.time.chrono.k
    public final List C() {
        return j$.time.c.c(x.C());
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.t Y(j$.time.temporal.a aVar) {
        switch (t.a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.s("Unsupported field: " + aVar);
            case 5:
                return j$.time.temporal.t.k(1L, x.B(), 999999999 - x.s().t().getYear());
            case 6:
                return j$.time.temporal.t.k(1L, x.z(), j$.time.temporal.a.DAY_OF_YEAR.B().d());
            case 7:
                return j$.time.temporal.t.j(w.d.getYear(), 999999999L);
            case 8:
                return j$.time.temporal.t.j(x.d.q(), x.s().q());
            default:
                return aVar.B();
        }
    }

    @Override // j$.time.chrono.AbstractC0782a, j$.time.chrono.k
    public final InterfaceC0783b T(Map map, j$.time.format.F f) {
        return (w) super.T(map, f);
    }

    @Override // j$.time.chrono.AbstractC0782a
    final InterfaceC0783b a0(Map map, j$.time.format.F f) {
        w wVarH0;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l = (Long) map.get(aVar);
        x xVarX = l != null ? x.x(Y(aVar).a(l.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l2 = (Long) map.get(aVar2);
        int iA = l2 != null ? Y(aVar2).a(l2.longValue(), aVar2) : 0;
        if (xVarX == null && l2 != null && !map.containsKey(j$.time.temporal.a.YEAR) && f != j$.time.format.F.STRICT) {
            xVarX = x.C()[x.C().length - 1];
        }
        if (l2 != null && xVarX != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        return new w(LocalDate.of((xVarX.t().getYear() + iA) - 1, 1, 1)).e0(Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), ChronoUnit.MONTHS).e0(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int iA2 = Y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = Y(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (f != j$.time.format.F.SMART) {
                        LocalDate localDate = w.d;
                        LocalDate localDateOf = LocalDate.of((xVarX.t().getYear() + iA) - 1, iA2, iA3);
                        if (localDateOf.g0(xVarX.t()) || xVarX != x.r(localDateOf)) {
                            throw new DateTimeException("year, month, and day not valid for Era");
                        }
                        return new w(xVarX, iA, localDateOf);
                    }
                    if (iA < 1) {
                        throw new DateTimeException("Invalid YearOfEra: " + iA);
                    }
                    int year = (xVarX.t().getYear() + iA) - 1;
                    try {
                        wVarH0 = new w(LocalDate.of(year, iA2, iA3));
                    } catch (DateTimeException unused) {
                        wVarH0 = new w(LocalDate.of(year, iA2, 1)).h0(new j$.time.temporal.n(0));
                    }
                    if (wVarH0.a0() == xVarX || wVarH0.j(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return wVarH0;
                    }
                    throw new DateTimeException("Invalid YearOfEra for Era: " + xVarX + " " + iA);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (f == j$.time.format.F.LENIENT) {
                    return new w(LocalDate.n0((xVarX.t().getYear() + iA) - 1, 1)).e0(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int iA4 = Y(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                LocalDate localDate2 = w.d;
                LocalDate localDateN0 = iA == 1 ? LocalDate.n0(xVarX.t().getYear(), (xVarX.t().a0() + iA4) - 1) : LocalDate.n0((xVarX.t().getYear() + iA) - 1, iA4);
                if (localDateN0.g0(xVarX.t()) || xVarX != x.r(localDateN0)) {
                    throw new DateTimeException("Invalid parameters");
                }
                return new w(xVarX, iA, localDateN0);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime x(Instant instant, ZoneId zoneId) {
        return j.K(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    Object writeReplace() {
        return new D((byte) 1, this);
    }
}
