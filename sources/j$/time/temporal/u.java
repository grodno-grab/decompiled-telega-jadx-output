package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.chrono.InterfaceC0783b;
import j$.time.format.F;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
final class u implements p {
    private static final t f = t.j(1, 7);
    private static final t g = t.k(0, 4, 6);
    private static final t h = t.k(0, 52, 54);
    private static final t i = t.k(1, 52, 53);
    private final String a;
    private final v b;
    private final Enum c;
    private final Enum d;
    private final t e;

    @Override // j$.time.temporal.p
    public final boolean X() {
        return true;
    }

    static u e(v vVar) {
        return new u("DayOfWeek", vVar, ChronoUnit.DAYS, ChronoUnit.WEEKS, f);
    }

    static u h(v vVar) {
        return new u("WeekOfMonth", vVar, ChronoUnit.WEEKS, ChronoUnit.MONTHS, g);
    }

    static u i(v vVar) {
        return new u("WeekOfWeekBasedYear", vVar, ChronoUnit.WEEKS, i.d, i);
    }

    static u g(v vVar) {
        return new u("WeekBasedYear", vVar, i.d, ChronoUnit.FOREVER, a.YEAR.B());
    }

    private InterfaceC0783b f(j$.time.chrono.k kVar, int i2, int i3, int i4) {
        InterfaceC0783b interfaceC0783bG = kVar.G(i2, 1, 1);
        int iL = l(1, b(interfaceC0783bG));
        int i5 = i4 - 1;
        return interfaceC0783bG.b(((Math.min(i3, a(iL, this.b.f() + interfaceC0783bG.L()) - 1) - 1) * 7) + i5 + (-iL), (TemporalUnit) ChronoUnit.DAYS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private u(String str, v vVar, TemporalUnit temporalUnit, TemporalUnit temporalUnit2, t tVar) {
        this.a = str;
        this.b = vVar;
        this.c = (Enum) temporalUnit;
        this.d = (Enum) temporalUnit2;
        this.e = tVar;
    }

    @Override // j$.time.temporal.p
    public final long s(TemporalAccessor temporalAccessor) {
        int iC;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r1 = this.d;
        if (r1 == chronoUnit) {
            iC = b(temporalAccessor);
        } else if (r1 != ChronoUnit.MONTHS) {
            if (r1 != ChronoUnit.YEARS) {
                if (r1 == v.h) {
                    iC = d(temporalAccessor);
                } else if (r1 == ChronoUnit.FOREVER) {
                    iC = c(temporalAccessor);
                } else {
                    throw new IllegalStateException("unreachable, rangeUnit: " + r1 + ", this: " + this);
                }
            } else {
                int iB = b(temporalAccessor);
                int iJ = temporalAccessor.j(a.DAY_OF_YEAR);
                return a(l(iJ, iB), iJ);
            }
        } else {
            int iB2 = b(temporalAccessor);
            int iJ2 = temporalAccessor.j(a.DAY_OF_MONTH);
            return a(l(iJ2, iB2), iJ2);
        }
        return iC;
    }

    private int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.j(a.DAY_OF_WEEK) - this.b.e().q(), 7) + 1;
    }

    private int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iJ = temporalAccessor.j(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int iJ2 = temporalAccessor.j(aVar);
        int iL = l(iJ2, iB);
        int iA = a(iL, iJ2);
        if (iA == 0) {
            return iJ - 1;
        }
        return iA >= a(iL, this.b.f() + ((int) temporalAccessor.l(aVar).d())) ? iJ + 1 : iJ;
    }

    private int d(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int iJ = temporalAccessor.j(aVar);
        int iL = l(iJ, iB);
        int iA = a(iL, iJ);
        if (iA == 0) {
            return d(j$.time.chrono.k.F(temporalAccessor).t(temporalAccessor).f(iJ, (TemporalUnit) ChronoUnit.DAYS));
        }
        if (iA <= 50) {
            return iA;
        }
        int iA2 = a(iL, this.b.f() + ((int) temporalAccessor.l(aVar).d()));
        return iA >= iA2 ? (iA - iA2) + 1 : iA;
    }

    private int l(int i2, int i3) {
        int iFloorMod = Math.floorMod(i2 - i3, 7);
        return iFloorMod + 1 > this.b.f() ? 7 - iFloorMod : -iFloorMod;
    }

    private static int a(int i2, int i3) {
        return ((i3 - 1) + (i2 + 7)) / 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.time.temporal.TemporalUnit, java.lang.Enum] */
    @Override // j$.time.temporal.p
    public final Temporal q(Temporal temporal, long j) {
        if (this.e.a(j, this) == temporal.j(this)) {
            return temporal;
        }
        if (this.d == ChronoUnit.FOREVER) {
            v vVar = this.b;
            return f(j$.time.chrono.k.F(temporal), (int) j, temporal.j(vVar.e), temporal.j(vVar.c));
        }
        return temporal.b(r0 - r1, this.c);
    }

    @Override // j$.time.temporal.p
    public final TemporalAccessor W(HashMap map, TemporalAccessor temporalAccessor, F f2) {
        InterfaceC0783b interfaceC0783bB;
        InterfaceC0783b interfaceC0783bB2;
        InterfaceC0783b interfaceC0783bB3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r7 = this.d;
        t tVar = this.e;
        v vVar = this.b;
        if (r7 == chronoUnit) {
            long jFloorMod = Math.floorMod((tVar.a(jLongValue, this) - 1) + (vVar.e().q() - 1), 7) + 1;
            map.remove(this);
            map.put(a.DAY_OF_WEEK, Long.valueOf(jFloorMod));
        } else {
            a aVar = a.DAY_OF_WEEK;
            if (map.containsKey(aVar)) {
                int iFloorMod = Math.floorMod(aVar.e0(((Long) map.get(aVar)).longValue()) - vVar.e().q(), 7) + 1;
                j$.time.chrono.k kVarF = j$.time.chrono.k.F(temporalAccessor);
                a aVar2 = a.YEAR;
                if (map.containsKey(aVar2)) {
                    int iE0 = aVar2.e0(((Long) map.get(aVar2)).longValue());
                    ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
                    if (r7 == chronoUnit2) {
                        a aVar3 = a.MONTH_OF_YEAR;
                        if (map.containsKey(aVar3)) {
                            long jLongValue2 = ((Long) map.get(aVar3)).longValue();
                            long j = intExact;
                            if (f2 == F.LENIENT) {
                                InterfaceC0783b interfaceC0783bB4 = kVarF.G(iE0, 1, 1).b(Math.subtractExact(jLongValue2, 1L), (TemporalUnit) chronoUnit2);
                                int iB = b(interfaceC0783bB4);
                                int iJ = interfaceC0783bB4.j(a.DAY_OF_MONTH);
                                interfaceC0783bB3 = interfaceC0783bB4.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j, a(l(iJ, iB), iJ)), 7), iFloorMod - b(interfaceC0783bB4)), (TemporalUnit) ChronoUnit.DAYS);
                            } else {
                                InterfaceC0783b interfaceC0783bG = kVarF.G(iE0, aVar3.e0(jLongValue2), 1);
                                long jA = tVar.a(j, this);
                                int iB2 = b(interfaceC0783bG);
                                int iJ2 = interfaceC0783bG.j(a.DAY_OF_MONTH);
                                InterfaceC0783b interfaceC0783bB5 = interfaceC0783bG.b((((int) (jA - ((long) a(l(iJ2, iB2), iJ2)))) * 7) + (iFloorMod - b(interfaceC0783bG)), (TemporalUnit) ChronoUnit.DAYS);
                                if (f2 == F.STRICT && interfaceC0783bB5.h(aVar3) != jLongValue2) {
                                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                                }
                                interfaceC0783bB3 = interfaceC0783bB5;
                            }
                            map.remove(this);
                            map.remove(aVar2);
                            map.remove(aVar3);
                            map.remove(aVar);
                            return interfaceC0783bB3;
                        }
                    }
                    if (r7 == ChronoUnit.YEARS) {
                        long j2 = intExact;
                        InterfaceC0783b interfaceC0783bG2 = kVarF.G(iE0, 1, 1);
                        if (f2 == F.LENIENT) {
                            int iB3 = b(interfaceC0783bG2);
                            int iJ3 = interfaceC0783bG2.j(a.DAY_OF_YEAR);
                            interfaceC0783bB2 = interfaceC0783bG2.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j2, a(l(iJ3, iB3), iJ3)), 7), iFloorMod - b(interfaceC0783bG2)), (TemporalUnit) ChronoUnit.DAYS);
                        } else {
                            long jA2 = tVar.a(j2, this);
                            int iB4 = b(interfaceC0783bG2);
                            int iJ4 = interfaceC0783bG2.j(a.DAY_OF_YEAR);
                            InterfaceC0783b interfaceC0783bB6 = interfaceC0783bG2.b((((int) (jA2 - ((long) a(l(iJ4, iB4), iJ4)))) * 7) + (iFloorMod - b(interfaceC0783bG2)), (TemporalUnit) ChronoUnit.DAYS);
                            if (f2 == F.STRICT && interfaceC0783bB6.h(aVar2) != iE0) {
                                throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
                            }
                            interfaceC0783bB2 = interfaceC0783bB6;
                        }
                        map.remove(this);
                        map.remove(aVar2);
                        map.remove(aVar);
                        return interfaceC0783bB2;
                    }
                } else if ((r7 == v.h || r7 == ChronoUnit.FOREVER) && map.containsKey(vVar.f) && map.containsKey(vVar.e)) {
                    int iA = ((u) vVar.f).e.a(((Long) map.get(vVar.f)).longValue(), vVar.f);
                    if (f2 == F.LENIENT) {
                        interfaceC0783bB = f(kVarF, iA, 1, iFloorMod).b(Math.subtractExact(((Long) map.get(vVar.e)).longValue(), 1L), (TemporalUnit) chronoUnit);
                    } else {
                        InterfaceC0783b interfaceC0783bF = f(kVarF, iA, ((u) vVar.e).e.a(((Long) map.get(vVar.e)).longValue(), vVar.e), iFloorMod);
                        if (f2 == F.STRICT && c(interfaceC0783bF) != iA) {
                            throw new DateTimeException("Strict mode rejected resolved date as it is in a different week-based-year");
                        }
                        interfaceC0783bB = interfaceC0783bF;
                    }
                    map.remove(this);
                    map.remove(vVar.f);
                    map.remove(vVar.e);
                    map.remove(aVar);
                    return interfaceC0783bB;
                }
            }
        }
        return null;
    }

    @Override // j$.time.temporal.p
    public final t B() {
        return this.e;
    }

    @Override // j$.time.temporal.p
    public final boolean a0(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.g(a.DAY_OF_WEEK)) {
            return false;
        }
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r1 = this.d;
        if (r1 == chronoUnit) {
            return true;
        }
        if (r1 == ChronoUnit.MONTHS) {
            return temporalAccessor.g(a.DAY_OF_MONTH);
        }
        if (r1 == ChronoUnit.YEARS) {
            return temporalAccessor.g(a.DAY_OF_YEAR);
        }
        if (r1 == v.h) {
            return temporalAccessor.g(a.DAY_OF_YEAR);
        }
        if (r1 == ChronoUnit.FOREVER) {
            return temporalAccessor.g(a.YEAR);
        }
        return false;
    }

    @Override // j$.time.temporal.p
    public final t K(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r1 = this.d;
        if (r1 == chronoUnit) {
            return this.e;
        }
        if (r1 == ChronoUnit.MONTHS) {
            return j(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (r1 == ChronoUnit.YEARS) {
            return j(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (r1 == v.h) {
            return k(temporalAccessor);
        }
        if (r1 == ChronoUnit.FOREVER) {
            return a.YEAR.B();
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + r1 + ", this: " + this);
    }

    private t j(TemporalAccessor temporalAccessor, a aVar) {
        int iL = l(temporalAccessor.j(aVar), b(temporalAccessor));
        t tVarL = temporalAccessor.l(aVar);
        return t.j(a(iL, (int) tVarL.e()), a(iL, (int) tVarL.d()));
    }

    private t k(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.g(aVar)) {
            return h;
        }
        int iB = b(temporalAccessor);
        int iJ = temporalAccessor.j(aVar);
        int iL = l(iJ, iB);
        int iA = a(iL, iJ);
        if (iA == 0) {
            return k(j$.time.chrono.k.F(temporalAccessor).t(temporalAccessor).f(iJ + 7, (TemporalUnit) ChronoUnit.DAYS));
        }
        if (iA >= a(iL, this.b.f() + ((int) temporalAccessor.l(aVar).d()))) {
            return k(j$.time.chrono.k.F(temporalAccessor).t(temporalAccessor).b((r0 - iJ) + 8, (TemporalUnit) ChronoUnit.DAYS));
        }
        return t.j(1L, r1 - 1);
    }

    public final String toString() {
        return this.a + "[" + this.b.toString() + "]";
    }
}
