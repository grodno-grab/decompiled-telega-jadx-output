package j$.time;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.InterfaceC0783b;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class LocalDate implements Temporal, j$.time.temporal.l, InterfaceC0783b, Serializable {
    public static final LocalDate d = of(-999999999, 1, 1);
    public static final LocalDate e = of(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    private final int a;
    private final short b;
    private final short c;

    static {
        of(1970, 1, 1);
    }

    public static LocalDate now() {
        return k0(Clock.b());
    }

    public static LocalDate k0(Clock clock) {
        Instant instant = clock.instant();
        ZoneId zoneIdA = clock.a();
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneIdA, "zone");
        return m0(Math.floorDiv(instant.getEpochSecond() + ((long) zoneIdA.getRules().getOffset(instant).getTotalSeconds()), 86400));
    }

    public static LocalDate l0(int i, k kVar, int i2) {
        j$.time.temporal.a.YEAR.f0(i);
        j$.time.temporal.a.DAY_OF_MONTH.f0(i2);
        return B(i, kVar.q(), i2);
    }

    public static LocalDate of(int i, int i2, int i3) {
        j$.time.temporal.a.YEAR.f0(i);
        j$.time.temporal.a.MONTH_OF_YEAR.f0(i2);
        j$.time.temporal.a.DAY_OF_MONTH.f0(i3);
        return B(i, i2, i3);
    }

    public static LocalDate n0(int i, int i2) {
        long j = i;
        j$.time.temporal.a.YEAR.f0(j);
        j$.time.temporal.a.DAY_OF_YEAR.f0(i2);
        boolean zD = j$.time.chrono.r.d.D(j);
        if (i2 == 366 && !zD) {
            throw new DateTimeException("Invalid date 'DayOfYear 366' as '" + i + "' is not a leap year");
        }
        k kVarW = k.W(((i2 - 1) / 31) + 1);
        if (i2 > (kVarW.B(zD) + kVarW.s(zD)) - 1) {
            kVarW = kVarW.X();
        }
        return new LocalDate(i, kVarW.q(), (i2 - kVarW.s(zD)) + 1);
    }

    public static LocalDate m0(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.f0(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        return new LocalDate(j$.time.temporal.a.YEAR.e0(j5 + j2 + ((long) (i2 / 10))), ((i2 + 2) % 12) + 1, (i - (((i2 * 306) + 5) / 10)) + 1);
    }

    public static LocalDate K(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.c(j$.time.temporal.q.b());
        if (localDate != null) {
            return localDate;
        }
        throw new DateTimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private static LocalDate B(int i, int i2, int i3) {
        int i4 = 28;
        if (i3 > 28) {
            if (i2 != 2) {
                i4 = (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31;
            } else if (j$.time.chrono.r.d.D(i)) {
                i4 = 29;
            }
            if (i3 > i4) {
                if (i3 == 29) {
                    throw new DateTimeException("Invalid date 'February 29' as '" + i + "' is not a leap year");
                }
                throw new DateTimeException("Invalid date '" + k.W(i2).name() + " " + i3 + "'");
            }
        }
        return new LocalDate(i, i2, i3);
    }

    private static LocalDate s0(int i, int i2, int i3) {
        if (i2 == 2) {
            i3 = Math.min(i3, j$.time.chrono.r.d.D((long) i) ? 29 : 28);
        } else if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = Math.min(i3, 30);
        }
        return new LocalDate(i, i2, i3);
    }

    private LocalDate(int i, int i2, int i3) {
        this.a = i;
        this.b = (short) i2;
        this.c = (short) i3;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        if (!aVar.X()) {
            throw new j$.time.temporal.s(b.a("Unsupported field: ", pVar));
        }
        int i = f.a[aVar.ordinal()];
        if (i == 1) {
            return j$.time.temporal.t.j(1L, h0());
        }
        if (i == 2) {
            return j$.time.temporal.t.j(1L, L());
        }
        if (i == 3) {
            return j$.time.temporal.t.j(1L, (k.W(this.b) != k.FEBRUARY || Q()) ? 5L : 4L);
        }
        if (i != 4) {
            return ((j$.time.temporal.a) pVar).B();
        }
        return j$.time.temporal.t.j(1L, getYear() <= 0 ? 1000000000L : 999999999L);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int j(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return W(pVar);
        }
        return super.j(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.EPOCH_DAY) {
                return v();
            }
            if (pVar == j$.time.temporal.a.PROLEPTIC_MONTH) {
                return f0();
            }
            return W(pVar);
        }
        return pVar.s(this);
    }

    private int W(j$.time.temporal.p pVar) {
        int i;
        int i2 = f.a[((j$.time.temporal.a) pVar).ordinal()];
        short s = this.c;
        int i3 = this.a;
        switch (i2) {
            case 1:
                return s;
            case 2:
                return a0();
            case 3:
                i = (s - 1) / 7;
                break;
            case 4:
                return i3 >= 1 ? i3 : 1 - i3;
            case 5:
                return X().q();
            case 6:
                i = (s - 1) % 7;
                break;
            case 7:
                return ((a0() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.s("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((a0() - 1) / 7) + 1;
            case 10:
                return this.b;
            case 11:
                throw new j$.time.temporal.s("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return i3;
            case 13:
                return i3 >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.s(b.a("Unsupported field: ", pVar));
        }
        return i + 1;
    }

    private long f0() {
        return ((((long) this.a) * 12) + ((long) this.b)) - 1;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final j$.time.chrono.k i() {
        return j$.time.chrono.r.d;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final j$.time.chrono.l u() {
        return getYear() >= 1 ? j$.time.chrono.s.CE : j$.time.chrono.s.BCE;
    }

    public int getYear() {
        return this.a;
    }

    public final int e0() {
        return this.b;
    }

    public final int a0() {
        return (k.W(this.b).s(Q()) + this.c) - 1;
    }

    public final DayOfWeek X() {
        return DayOfWeek.s(((int) Math.floorMod(v() + 3, 7)) + 1);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final boolean Q() {
        return j$.time.chrono.r.d.D(this.a);
    }

    public final int h0() {
        short s = this.b;
        return s != 2 ? (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31 : Q() ? 29 : 28;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final int L() {
        return Q() ? 366 : 365;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate m(j$.time.temporal.l lVar) {
        if (lVar instanceof LocalDate) {
            return (LocalDate) lVar;
        }
        return (LocalDate) lVar.d(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final LocalDate a(long j, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (LocalDate) pVar.q(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.f0(j);
        int i = f.a[aVar.ordinal()];
        short s = this.c;
        short s2 = this.b;
        int i2 = this.a;
        switch (i) {
            case 1:
                int i3 = (int) j;
                return s == i3 ? this : of(i2, s2, i3);
            case 2:
                return w0((int) j);
            case 3:
                return q0(j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (i2 < 1) {
                    j = 1 - j;
                }
                return x0((int) j);
            case 5:
                return plusDays(j - ((long) X().q()));
            case 6:
                return plusDays(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return plusDays(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return m0(j);
            case 9:
                return q0(j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i4 = (int) j;
                if (s2 == i4) {
                    return this;
                }
                j$.time.temporal.a.MONTH_OF_YEAR.f0(i4);
                return s0(i2, i4, s);
            case 11:
                return p0(j - f0());
            case 12:
                return x0((int) j);
            case 13:
                return h(j$.time.temporal.a.ERA) == j ? this : x0(1 - i2);
            default:
                throw new j$.time.temporal.s(b.a("Unsupported field: ", pVar));
        }
    }

    public final LocalDate x0(int i) {
        if (this.a == i) {
            return this;
        }
        j$.time.temporal.a.YEAR.f0(i);
        return s0(i, this.b, this.c);
    }

    public final LocalDate w0(int i) {
        return a0() == i ? this : n0(this.a, i);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b P(j$.time.temporal.o oVar) {
        if (oVar instanceof Period) {
            return p0(((Period) oVar).e()).plusDays(r4.a());
        }
        Objects.requireNonNull(oVar, "amountToAdd");
        return (LocalDate) oVar.q(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public final LocalDate b(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return (LocalDate) temporalUnit.q(this, j);
        }
        switch (f.b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return plusDays(j);
            case 2:
                return q0(j);
            case 3:
                return p0(j);
            case 4:
                return r0(j);
            case 5:
                return r0(Math.multiplyExact(j, 10));
            case 6:
                return r0(Math.multiplyExact(j, 100));
            case 7:
                return r0(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(h(aVar), j), aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    public final LocalDate r0(long j) {
        return j == 0 ? this : s0(j$.time.temporal.a.YEAR.e0(((long) this.a) + j), this.b, this.c);
    }

    public final LocalDate p0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.a) * 12) + ((long) (this.b - 1)) + j;
        long j3 = 12;
        return s0(j$.time.temporal.a.YEAR.e0(Math.floorDiv(j2, j3)), ((int) Math.floorMod(j2, j3)) + 1, this.c);
    }

    public final LocalDate q0(long j) {
        return plusDays(Math.multiplyExact(j, 7));
    }

    public LocalDate plusDays(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = ((long) this.c) + j;
        if (j2 > 0) {
            short s = this.b;
            int i = this.a;
            if (j2 <= 28) {
                return new LocalDate(i, s, (int) j2);
            }
            if (j2 <= 59) {
                long jH0 = h0();
                if (j2 <= jH0) {
                    return new LocalDate(i, s, (int) j2);
                }
                if (s < 12) {
                    return new LocalDate(i, s + 1, (int) (j2 - jH0));
                }
                int i2 = i + 1;
                j$.time.temporal.a.YEAR.f0(i2);
                return new LocalDate(i2, 1, (int) (j2 - jH0));
            }
        }
        return m0(Math.addExact(v(), j));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final LocalDate f(long j, ChronoUnit chronoUnit) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, chronoUnit).b(1L, chronoUnit) : b(-j, chronoUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object c(j$.time.temporal.r rVar) {
        return rVar == j$.time.temporal.q.b() ? this : super.c(rVar);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        LocalDate localDateK = K(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            return temporalUnit.s(this, localDateK);
        }
        switch (f.b[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return localDateK.v() - v();
            case 2:
                return (localDateK.v() - v()) / 7;
            case 3:
                return j0(localDateK);
            case 4:
                return j0(localDateK) / 12;
            case 5:
                return j0(localDateK) / 120;
            case 6:
                return j0(localDateK) / 1200;
            case 7:
                return j0(localDateK) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return localDateK.h(aVar) - h(aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    private long j0(LocalDate localDate) {
        return (((localDate.f0() * 32) + ((long) localDate.c)) - ((f0() * 32) + ((long) this.c))) / 32;
    }

    public final Period t0(LocalDate localDate) {
        LocalDate localDateK = K(localDate);
        long jF0 = localDateK.f0() - f0();
        int iH0 = localDateK.c - this.c;
        if (jF0 > 0 && iH0 < 0) {
            jF0--;
            iH0 = (int) (localDateK.v() - p0(jF0).v());
        } else if (jF0 < 0 && iH0 > 0) {
            jF0++;
            iH0 -= localDateK.h0();
        }
        return Period.b(Math.toIntExact(jF0 / 12), (int) (jF0 % 12), iH0);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final ChronoLocalDateTime M(i iVar) {
        return LocalDateTime.g0(this, iVar);
    }

    public LocalDateTime atStartOfDay() {
        return LocalDateTime.g0(this, i.g);
    }

    public ZonedDateTime atStartOfDay(ZoneId zoneId) {
        j$.time.zone.b bVarE;
        Objects.requireNonNull(zoneId, "zone");
        LocalDateTime localDateTimeG0 = LocalDateTime.g0(this, i.g);
        if (!(zoneId instanceof ZoneOffset) && (bVarE = zoneId.getRules().e(localDateTimeG0)) != null && bVarE.a0()) {
            localDateTimeG0 = bVarE.q();
        }
        return ZonedDateTime.W(localDateTimeG0, zoneId, null);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final long v() {
        long j = this.a;
        long j2 = this.b;
        long j3 = 365 * j;
        long j4 = (((367 * j2) - 362) / 12) + (j >= 0 ? ((j + 399) / 400) + (((3 + j) / 4) - ((99 + j) / 100)) + j3 : j3 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (this.c - 1));
        if (j2 > 2) {
            j4 = !Q() ? j4 - 2 : j4 - 1;
        }
        return j4 - 719528;
    }

    @Override // j$.time.chrono.InterfaceC0783b, java.lang.Comparable
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC0783b interfaceC0783b) {
        if (interfaceC0783b instanceof LocalDate) {
            return s((LocalDate) interfaceC0783b);
        }
        return super.compareTo(interfaceC0783b);
    }

    final int s(LocalDate localDate) {
        int i = this.a - localDate.a;
        if (i != 0) {
            return i;
        }
        int i2 = this.b - localDate.b;
        return i2 == 0 ? this.c - localDate.c : i2;
    }

    public final boolean g0(InterfaceC0783b interfaceC0783b) {
        return interfaceC0783b instanceof LocalDate ? s((LocalDate) interfaceC0783b) < 0 : v() < interfaceC0783b.v();
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && s((LocalDate) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final int hashCode() {
        int i = this.a;
        return (((i << 11) + (this.b << 6)) + this.c) ^ (i & (-2048));
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final String toString() {
        int i = this.a;
        int iAbs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        } else if (i < 0) {
            sb.append(i - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i + AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND);
            sb.deleteCharAt(0);
        }
        short s = this.b;
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        short s2 = this.c;
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }

    private Object writeReplace() {
        return new q((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void y0(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.a);
        dataOutput.writeByte(this.b);
        dataOutput.writeByte(this.c);
    }
}
