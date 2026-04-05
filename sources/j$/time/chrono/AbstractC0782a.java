package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalUnit;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC0782a implements k {
    private static final ConcurrentHashMap a = new ConcurrentHashMap();
    private static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final /* synthetic */ int c = 0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((k) obj).getId());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    static k B(AbstractC0782a abstractC0782a, String str) {
        String strV;
        k kVar = (k) a.putIfAbsent(str, abstractC0782a);
        if (kVar == null && (strV = abstractC0782a.V()) != null) {
            b.putIfAbsent(strV, abstractC0782a);
        }
        return kVar;
    }

    static k s(String str) {
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap = a;
            k kVar = (k) concurrentHashMap.get(str);
            if (kVar == null) {
                kVar = (k) b.get(str);
            }
            if (kVar != null) {
                return kVar;
            }
            if (concurrentHashMap.get("ISO") != null) {
                for (k kVar2 : ServiceLoader.load(k.class)) {
                    if (str.equals(kVar2.getId()) || str.equals(kVar2.V())) {
                        return kVar2;
                    }
                }
                throw new DateTimeException("Unknown chronology: ".concat(str));
            }
            n nVar = n.o;
            B(nVar, nVar.getId());
            u uVar = u.d;
            B(uVar, uVar.getId());
            z zVar = z.d;
            B(zVar, zVar.getId());
            F f = F.d;
            B(f, f.getId());
            for (AbstractC0782a abstractC0782a : ServiceLoader.load(AbstractC0782a.class, null)) {
                if (!abstractC0782a.getId().equals("ISO")) {
                    B(abstractC0782a, abstractC0782a.getId());
                }
            }
            r rVar = r.d;
            B(rVar, rVar.getId());
        }
    }

    protected AbstractC0782a() {
    }

    @Override // j$.time.chrono.k
    public InterfaceC0783b T(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return r(((Long) map.remove(aVar)).longValue());
        }
        W(map, f);
        InterfaceC0783b interfaceC0783bA0 = a0(map, f);
        if (interfaceC0783bA0 != null) {
            return interfaceC0783bA0;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        if (map.containsKey(aVar3)) {
            if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return X(map, f);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(aVar5)) {
                    int iA = Y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        long jSubtractExact = Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L);
                        return G(iA, 1, 1).b(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                    }
                    int iA2 = Y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = Y(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    InterfaceC0783b interfaceC0783bB = G(iA, iA2, 1).b((Y(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((iA3 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                    if (f != j$.time.format.F.STRICT || interfaceC0783bB.j(aVar3) == iA2) {
                        return interfaceC0783bB;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar6)) {
                    int iA4 = Y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        return K(G(iA4, 1, 1), Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar6)).longValue(), 1L));
                    }
                    int iA5 = Y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    InterfaceC0783b interfaceC0783bM = G(iA4, iA5, 1).b((Y(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).m(new j$.time.temporal.m(DayOfWeek.s(Y(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).q(), 0));
                    if (f != j$.time.format.F.STRICT || interfaceC0783bM.j(aVar3) == iA5) {
                        return interfaceC0783bM;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map.containsKey(aVar7)) {
            int iA6 = Y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (f != j$.time.format.F.LENIENT) {
                return z(iA6, Y(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            return z(iA6, 1).b(Math.subtractExact(((Long) map.remove(aVar7)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(aVar9)) {
            int iA7 = Y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (f == j$.time.format.F.LENIENT) {
                return z(iA7, 1).b(Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), (TemporalUnit) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar9)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
            }
            int iA8 = Y(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8);
            InterfaceC0783b interfaceC0783bB2 = z(iA7, 1).b((Y(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((iA8 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
            if (f != j$.time.format.F.STRICT || interfaceC0783bB2.j(aVar2) == iA7) {
                return interfaceC0783bB2;
            }
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map.containsKey(aVar10)) {
            return null;
        }
        int iA9 = Y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        if (f == j$.time.format.F.LENIENT) {
            return K(z(iA9, 1), 0L, Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar10)).longValue(), 1L));
        }
        InterfaceC0783b interfaceC0783bM2 = z(iA9, 1).b((Y(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).m(new j$.time.temporal.m(DayOfWeek.s(Y(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).q(), 0));
        if (f != j$.time.format.F.STRICT || interfaceC0783bM2.j(aVar2) == iA9) {
            return interfaceC0783bM2;
        }
        throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
    }

    void W(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.f0(l.longValue());
            }
            InterfaceC0783b interfaceC0783bA = O().a(1L, (j$.time.temporal.p) j$.time.temporal.a.DAY_OF_MONTH).a(l.longValue(), (j$.time.temporal.p) aVar);
            q(map, j$.time.temporal.a.MONTH_OF_YEAR, interfaceC0783bA.j(r0));
            q(map, j$.time.temporal.a.YEAR, interfaceC0783bA.j(r0));
        }
    }

    InterfaceC0783b a0(Map map, j$.time.format.F f) {
        int intExact;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            Long l2 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (f != j$.time.format.F.LENIENT) {
                intExact = Y(aVar).a(l.longValue(), aVar);
            } else {
                intExact = Math.toIntExact(l.longValue());
            }
            if (l2 != null) {
                q(map, j$.time.temporal.a.YEAR, w(R(Y(r2).a(l2.longValue(), r2)), intExact));
                return null;
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar2)) {
                q(map, aVar2, w(z(Y(aVar2).a(((Long) map.get(aVar2)).longValue(), aVar2), 1).u(), intExact));
                return null;
            }
            if (f == j$.time.format.F.STRICT) {
                map.put(aVar, l);
                return null;
            }
            if (C().isEmpty()) {
                q(map, aVar2, intExact);
                return null;
            }
            q(map, aVar2, w((l) r9.get(r9.size() - 1), intExact));
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        Y(aVar3).b(((Long) map.get(aVar3)).longValue(), aVar3);
        return null;
    }

    InterfaceC0783b X(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = Y(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (f == j$.time.format.F.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return G(iA, 1, 1).b(jSubtractExact, (TemporalUnit) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = Y(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = Y(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (f != j$.time.format.F.SMART) {
            return G(iA, iA2, iA3);
        }
        try {
            return G(iA, iA2, iA3);
        } catch (DateTimeException unused) {
            return G(iA, iA2, 1).m(new j$.time.temporal.n(0));
        }
    }

    static InterfaceC0783b K(InterfaceC0783b interfaceC0783b, long j, long j2, long j3) {
        long j4;
        InterfaceC0783b interfaceC0783bB = interfaceC0783b.b(j, (TemporalUnit) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        InterfaceC0783b interfaceC0783bB2 = interfaceC0783bB.b(j2, (TemporalUnit) chronoUnit);
        if (j3 > 7) {
            long j5 = j3 - 1;
            interfaceC0783bB2 = interfaceC0783bB2.b(j5 / 7, (TemporalUnit) chronoUnit);
            j4 = j5 % 7;
        } else {
            if (j3 < 1) {
                interfaceC0783bB2 = interfaceC0783bB2.b(Math.subtractExact(j3, 7L) / 7, (TemporalUnit) chronoUnit);
                j4 = (j3 + 6) % 7;
            }
            return interfaceC0783bB2.m(new j$.time.temporal.m(DayOfWeek.s((int) j3).q(), 0));
        }
        j3 = j4 + 1;
        return interfaceC0783bB2.m(new j$.time.temporal.m(DayOfWeek.s((int) j3).q(), 0));
    }

    static void q(Map map, j$.time.temporal.a aVar, long j) {
        Long l = (Long) map.get(aVar);
        if (l != null && l.longValue() != j) {
            throw new DateTimeException("Conflict found: " + aVar + " " + l + " differs from " + aVar + " " + j);
        }
        map.put(aVar, Long.valueOf(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC0782a) && getId().compareTo(((AbstractC0782a) obj).getId()) == 0;
    }

    public final int hashCode() {
        return getClass().hashCode() ^ getId().hashCode();
    }

    public final String toString() {
        return getId();
    }
}
