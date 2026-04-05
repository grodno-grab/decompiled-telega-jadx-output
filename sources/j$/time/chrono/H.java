package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class H extends AbstractC0785d {
    private static final long serialVersionUID = -8722293800195731463L;
    private final transient LocalDate a;

    H(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.a = localDate;
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final int hashCode() {
        F.d.getClass();
        return this.a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final k i() {
        return F.d;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final l u() {
        return a0() >= 1 ? I.BE : I.BEFORE_BE;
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
        int i = G.a[aVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return this.a.l(pVar);
        }
        if (i != 4) {
            return F.d.Y(aVar);
        }
        j$.time.temporal.t tVarB = j$.time.temporal.a.YEAR.B();
        return j$.time.temporal.t.j(1L, a0() <= 0 ? (-(tVarB.e() + 543)) + 1 : 543 + tVarB.d());
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            int i = G.a[((j$.time.temporal.a) pVar).ordinal()];
            if (i == 4) {
                int iA0 = a0();
                if (iA0 < 1) {
                    iA0 = 1 - iA0;
                }
                return iA0;
            }
            LocalDate localDate = this.a;
            if (i == 5) {
                return ((((long) a0()) * 12) + ((long) localDate.e0())) - 1;
            }
            if (i == 6) {
                return a0();
            }
            if (i != 7) {
                return localDate.h(pVar);
            }
            return a0() < 1 ? 0 : 1;
        }
        return pVar.s(this);
    }

    private int a0() {
        return this.a.getYear() + 543;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j$.time.chrono.H a(long r9, j$.time.temporal.p r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof j$.time.temporal.a
            if (r0 == 0) goto L99
            r0 = r11
            j$.time.temporal.a r0 = (j$.time.temporal.a) r0
            long r1 = r8.h(r0)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 != 0) goto L10
            return r8
        L10:
            int[] r1 = j$.time.chrono.G.a
            int r2 = r0.ordinal()
            r2 = r1[r2]
            j$.time.LocalDate r3 = r8.a
            r4 = 7
            r5 = 6
            r6 = 4
            if (r2 == r6) goto L4b
            r7 = 5
            if (r2 == r7) goto L27
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L4b
            goto L61
        L27:
            j$.time.chrono.F r11 = j$.time.chrono.F.d
            j$.time.temporal.t r11 = r11.Y(r0)
            r11.b(r9, r0)
            int r11 = r8.a0()
            long r0 = (long) r11
            r4 = 12
            long r0 = r0 * r4
            int r11 = r3.e0()
            long r4 = (long) r11
            long r0 = r0 + r4
            r4 = 1
            long r0 = r0 - r4
            long r9 = r9 - r0
            j$.time.LocalDate r9 = r3.p0(r9)
            j$.time.chrono.H r9 = r8.f0(r9)
            return r9
        L4b:
            j$.time.chrono.F r2 = j$.time.chrono.F.d
            j$.time.temporal.t r2 = r2.Y(r0)
            int r2 = r2.a(r9, r0)
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r6) goto L84
            if (r0 == r5) goto L79
            if (r0 == r4) goto L6a
        L61:
            j$.time.LocalDate r9 = r3.a(r9, r11)
            j$.time.chrono.H r9 = r8.f0(r9)
            return r9
        L6a:
            int r9 = r8.a0()
            int r9 = (-542) - r9
            j$.time.LocalDate r9 = r3.x0(r9)
            j$.time.chrono.H r9 = r8.f0(r9)
            return r9
        L79:
            int r2 = r2 + (-543)
            j$.time.LocalDate r9 = r3.x0(r2)
            j$.time.chrono.H r9 = r8.f0(r9)
            return r9
        L84:
            int r9 = r8.a0()
            r10 = 1
            if (r9 < r10) goto L8c
            goto L8e
        L8c:
            int r2 = 1 - r2
        L8e:
            int r2 = r2 + (-543)
            j$.time.LocalDate r9 = r3.x0(r2)
            j$.time.chrono.H r9 = r8.f0(r9)
            return r9
        L99:
            j$.time.chrono.b r9 = super.a(r9, r11)
            j$.time.chrono.H r9 = (j$.time.chrono.H) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.H.a(long, j$.time.temporal.p):j$.time.chrono.H");
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (H) super.m(localDate);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b m(j$.time.temporal.l lVar) {
        return (H) super.m(lVar);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b P(j$.time.temporal.o oVar) {
        return (H) super.P(oVar);
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b X(long j) {
        return f0(this.a.r0(j));
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b W(long j) {
        return f0(this.a.p0(j));
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b K(long j) {
        return f0(this.a.plusDays(j));
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final InterfaceC0783b b(long j, TemporalUnit temporalUnit) {
        return (H) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    public final Temporal b(long j, TemporalUnit temporalUnit) {
        return (H) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final InterfaceC0783b f(long j, TemporalUnit temporalUnit) {
        return (H) super.f(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final Temporal f(long j, TemporalUnit temporalUnit) {
        return (H) super.f(j, temporalUnit);
    }

    private H f0(LocalDate localDate) {
        return localDate.equals(this.a) ? this : new H(localDate);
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
        if (obj instanceof H) {
            return this.a.equals(((H) obj).a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new D((byte) 8, this);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final ChronoLocalDateTime M(j$.time.i iVar) {
        return C0787f.B(this, iVar);
    }
}
