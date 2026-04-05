package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.format.F;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
abstract class g implements p {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;
    private static final int[] a;
    private static final /* synthetic */ g[] b;

    @Override // j$.time.temporal.p
    public final boolean X() {
        return true;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) b.clone();
    }

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.p
            public final t B() {
                return t.k(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.p
            public final boolean a0(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.DAY_OF_YEAR) && temporalAccessor.g(a.MONTH_OF_YEAR) && temporalAccessor.g(a.YEAR) && i.a(temporalAccessor);
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                long jH = temporalAccessor.h(g.QUARTER_OF_YEAR);
                if (jH == 1) {
                    return j$.time.chrono.r.d.D(temporalAccessor.h(a.YEAR)) ? t.j(1L, 91L) : t.j(1L, 90L);
                }
                if (jH == 2) {
                    return t.j(1L, 91L);
                }
                if (jH == 3 || jH == 4) {
                    return t.j(1L, 92L);
                }
                return B();
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.j(a.DAY_OF_YEAR) - g.a[((temporalAccessor.j(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.r.d.D(temporalAccessor.h(a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j) {
                long jS = s(temporal);
                B().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return temporal.a((j - jS) + temporal.h(aVar), aVar);
            }

            @Override // j$.time.temporal.p
            public final TemporalAccessor W(HashMap map, TemporalAccessor temporalAccessor, F f) {
                long jSubtractExact;
                LocalDate localDateP0;
                a aVar = a.YEAR;
                Long l = (Long) map.get(aVar);
                p pVar = g.QUARTER_OF_YEAR;
                Long l2 = (Long) map.get(pVar);
                if (l == null || l2 == null) {
                    return null;
                }
                int iE0 = aVar.e0(l.longValue());
                long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                if (!i.a(temporalAccessor)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                if (f == F.LENIENT) {
                    localDateP0 = LocalDate.of(iE0, 1, 1).p0(Math.multiplyExact(Math.subtractExact(l2.longValue(), 1L), 3));
                    jSubtractExact = Math.subtractExact(jLongValue, 1L);
                } else {
                    LocalDate localDateOf = LocalDate.of(iE0, ((pVar.B().a(l2.longValue(), pVar) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        if (f == F.STRICT) {
                            K(localDateOf).b(jLongValue, this);
                        } else {
                            B().b(jLongValue, this);
                        }
                    }
                    jSubtractExact = jLongValue - 1;
                    localDateP0 = localDateOf;
                }
                map.remove(this);
                map.remove(aVar);
                map.remove(pVar);
                return localDateP0.plusDays(jSubtractExact);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.p
            public final t B() {
                return t.j(1L, 4L);
            }

            @Override // j$.time.temporal.p
            public final boolean a0(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.MONTH_OF_YEAR) && i.a(temporalAccessor);
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.h(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: QuarterOfYear");
                }
                return B();
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j) {
                long jS = s(temporal);
                B().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return temporal.a(((j - jS) * 3) + temporal.h(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.p
            public final t B() {
                return t.k(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.p
            public final boolean a0(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.EPOCH_DAY) && i.a(temporalAccessor);
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.i0(LocalDate.K(temporalAccessor));
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.f0(LocalDate.K(temporalAccessor));
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j) {
                B().b(j, this);
                return temporal.b(Math.subtractExact(j, s(temporal)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.p
            public final TemporalAccessor W(HashMap map, TemporalAccessor temporalAccessor, F f) {
                LocalDate localDateA;
                long j;
                long j2;
                p pVar = g.WEEK_BASED_YEAR;
                Long l = (Long) map.get(pVar);
                a aVar = a.DAY_OF_WEEK;
                Long l2 = (Long) map.get(aVar);
                if (l == null || l2 == null) {
                    return null;
                }
                int iA = pVar.B().a(l.longValue(), pVar);
                long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                if (i.a(temporalAccessor)) {
                    LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                    if (f == F.LENIENT) {
                        long jLongValue2 = l2.longValue();
                        if (jLongValue2 > 7) {
                            long j3 = jLongValue2 - 1;
                            localDateOf = localDateOf.q0(j3 / 7);
                            j2 = j3 % 7;
                        } else {
                            j = 1;
                            if (jLongValue2 < 1) {
                                localDateOf = localDateOf.q0(Math.subtractExact(jLongValue2, 7L) / 7);
                                j2 = (jLongValue2 + 6) % 7;
                            }
                            localDateA = localDateOf.q0(Math.subtractExact(jLongValue, j)).a(jLongValue2, aVar);
                        }
                        j = 1;
                        jLongValue2 = j2 + 1;
                        localDateA = localDateOf.q0(Math.subtractExact(jLongValue, j)).a(jLongValue2, aVar);
                    } else {
                        int iE0 = aVar.e0(l2.longValue());
                        if (jLongValue < 1 || jLongValue > 52) {
                            if (f == F.STRICT) {
                                g.i0(localDateOf).b(jLongValue, this);
                            } else {
                                B().b(jLongValue, this);
                            }
                        }
                        localDateA = localDateOf.q0(jLongValue - 1).a(iE0, aVar);
                    }
                    map.remove(this);
                    map.remove(pVar);
                    map.remove(aVar);
                    return localDateA;
                }
                throw new DateTimeException("Resolve requires IsoChronology");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.p
            public final t B() {
                return a.YEAR.B();
            }

            @Override // j$.time.temporal.p
            public final boolean a0(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.EPOCH_DAY) && i.a(temporalAccessor);
            }

            @Override // j$.time.temporal.p
            public final long s(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                return g.j0(LocalDate.K(temporalAccessor));
            }

            @Override // j$.time.temporal.p
            public final t K(TemporalAccessor temporalAccessor) {
                if (!a0(temporalAccessor)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                return B();
            }

            @Override // j$.time.temporal.p
            public final Temporal q(Temporal temporal, long j) {
                if (!a0(temporal)) {
                    throw new s("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.B().a(j, g.WEEK_BASED_YEAR);
                LocalDate localDateK = LocalDate.K(temporal);
                int iJ = localDateK.j(a.DAY_OF_WEEK);
                int iF0 = g.f0(localDateK);
                if (iF0 == 53 && g.k0(iA) == 52) {
                    iF0 = 52;
                }
                return temporal.m(LocalDate.of(iA, 1, 4).plusDays(((iF0 - 1) * 7) + (iJ - r6.j(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        b = new g[]{gVar, gVar2, gVar3, gVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    static t i0(LocalDate localDate) {
        return t.j(1L, k0(j0(localDate)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k0(int i) {
        LocalDate localDateOf = LocalDate.of(i, 1, 1);
        if (localDateOf.X() != DayOfWeek.THURSDAY) {
            return (localDateOf.X() == DayOfWeek.WEDNESDAY && localDateOf.Q()) ? 53 : 52;
        }
        return 53;
    }

    static int f0(LocalDate localDate) {
        int iOrdinal = localDate.X().ordinal();
        int i = 1;
        int iA0 = localDate.a0() - 1;
        int i2 = (3 - iOrdinal) + iA0;
        int i3 = i2 - ((i2 / 7) * 7);
        int i4 = i3 - 3;
        if (i4 < -3) {
            i4 = i3 + 4;
        }
        if (iA0 < i4) {
            return (int) t.j(1L, k0(j0(localDate.w0(180).r0(-1L)))).d();
        }
        int i5 = ((iA0 - i4) / 7) + 1;
        if (i5 != 53 || i4 == -3 || (i4 == -2 && localDate.Q())) {
            i = i5;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j0(LocalDate localDate) {
        int year = localDate.getYear();
        int iA0 = localDate.a0();
        if (iA0 <= 3) {
            return iA0 - localDate.X().ordinal() < -2 ? year - 1 : year;
        }
        if (iA0 >= 363) {
            return ((iA0 - 363) - (localDate.Q() ? 1 : 0)) - localDate.X().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }
}
