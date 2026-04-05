package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends AbstractC0785d {
    static final LocalDate d = LocalDate.of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    private final transient LocalDate a;
    private transient x b;
    private transient int c;

    @Override // j$.time.chrono.InterfaceC0783b
    public final l u() {
        return this.b;
    }

    w(LocalDate localDate) {
        if (localDate.g0(d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        x xVarR = x.r(localDate);
        this.b = xVarR;
        this.c = (localDate.getYear() - xVarR.t().getYear()) + 1;
        this.a = localDate;
    }

    w(x xVar, int i, LocalDate localDate) {
        if (localDate.g0(d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        this.b = xVar;
        this.c = i;
        this.a = localDate;
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final int hashCode() {
        u.d.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final k i() {
        return u.d;
    }

    public final x a0() {
        return this.b;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final int L() {
        int iL;
        x xVar = this.b;
        x xVarW = xVar.w();
        LocalDate localDate = this.a;
        if (xVarW != null && xVarW.t().getYear() == localDate.getYear()) {
            iL = xVarW.t().a0() - 1;
        } else {
            iL = localDate.L();
        }
        return this.c == 1 ? iL - (xVar.t().a0() - 1) : iL;
    }

    @Override // j$.time.chrono.InterfaceC0783b, j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || pVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || pVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).X();
        }
        return pVar != null && pVar.a0(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.K(this);
        }
        if (!g(pVar)) {
            throw new j$.time.temporal.s(j$.time.b.a("Unsupported field: ", pVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        int i = v.a[aVar.ordinal()];
        if (i == 1) {
            return j$.time.temporal.t.j(1L, this.a.h0());
        }
        if (i == 2) {
            return j$.time.temporal.t.j(1L, L());
        }
        if (i != 3) {
            return u.d.Y(aVar);
        }
        x xVar = this.b;
        int year = xVar.t().getYear();
        return xVar.w() != null ? j$.time.temporal.t.j(1L, (r6.t().getYear() - year) + 1) : j$.time.temporal.t.j(1L, 999999999 - year);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.s(this);
        }
        int i = v.a[((j$.time.temporal.a) pVar).ordinal()];
        int i2 = this.c;
        x xVar = this.b;
        LocalDate localDate = this.a;
        switch (i) {
            case 2:
                return i2 == 1 ? (localDate.a0() - xVar.t().a0()) + 1 : localDate.a0();
            case 3:
                return i2;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.s(j$.time.b.a("Unsupported field: ", pVar));
            case 8:
                return xVar.q();
            default:
                return localDate.h(pVar);
        }
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final w a(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
            if (h(aVar) == j) {
                return this;
            }
            int[] iArr = v.a;
            int i = iArr[aVar.ordinal()];
            LocalDate localDate = this.a;
            if (i == 3 || i == 8 || i == 9) {
                u uVar = u.d;
                int iA = uVar.Y(aVar).a(j, aVar);
                int i2 = iArr[aVar.ordinal()];
                if (i2 == 3) {
                    return g0(localDate.x0(uVar.w(this.b, iA)));
                }
                if (i2 == 8) {
                    return g0(localDate.x0(uVar.w(x.x(iA), this.c)));
                }
                if (i2 == 9) {
                    return g0(localDate.x0(iA));
                }
            }
            return g0(localDate.a(j, pVar));
        }
        return (w) super.a(j, pVar);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (w) super.m(localDate);
    }

    public final w h0(j$.time.temporal.n nVar) {
        return (w) super.m(nVar);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b m(j$.time.temporal.l lVar) {
        return (w) super.m(lVar);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b P(j$.time.temporal.o oVar) {
        return (w) super.P(oVar);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final ChronoLocalDateTime M(j$.time.i iVar) {
        return C0787f.B(this, iVar);
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b X(long j) {
        return g0(this.a.r0(j));
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b W(long j) {
        return g0(this.a.p0(j));
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b K(long j) {
        return g0(this.a.plusDays(j));
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final InterfaceC0783b b(long j, TemporalUnit temporalUnit) {
        return (w) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    public final Temporal b(long j, TemporalUnit temporalUnit) {
        return (w) super.b(j, temporalUnit);
    }

    public final w e0(long j, ChronoUnit chronoUnit) {
        return (w) super.b(j, (TemporalUnit) chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final InterfaceC0783b f(long j, TemporalUnit temporalUnit) {
        return (w) super.f(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final Temporal f(long j, TemporalUnit temporalUnit) {
        return (w) super.f(j, temporalUnit);
    }

    private w g0(LocalDate localDate) {
        return localDate.equals(this.a) ? this : new w(localDate);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final long v() {
        return this.a.v();
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            return this.a.equals(((w) obj).a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new D((byte) 4, this);
    }
}
