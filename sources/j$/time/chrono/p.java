package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends AbstractC0785d {
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient n a;
    private final transient int b;
    private final transient int c;
    private final transient int d;

    @Override // j$.time.chrono.InterfaceC0783b
    public final k i() {
        return this.a;
    }

    static p e0(n nVar, int i, int i2, int i3) {
        return new p(nVar, i, i2, i3);
    }

    static p f0(n nVar, long j) {
        return new p(nVar, j);
    }

    private p(n nVar, int i, int i2, int i3) {
        nVar.j0(i, i2, i3);
        this.a = nVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    private p(n nVar, long j) {
        int[] iArrK0 = nVar.k0((int) j);
        this.a = nVar;
        this.b = iArrK0[0];
        this.c = iArrK0[1];
        this.d = iArrK0[2];
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final l u() {
        return q.AH;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final int L() {
        return this.a.m0(this.b);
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
        int i = o.a[aVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? this.a.Y(aVar) : j$.time.temporal.t.j(1L, 5L) : j$.time.temporal.t.j(1L, L()) : j$.time.temporal.t.j(1L, r2.l0(this.b, this.c));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar.s(this);
        }
        int i = o.a[((j$.time.temporal.a) pVar).ordinal()];
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.b;
        switch (i) {
            case 1:
                return i3;
            case 2:
                return a0();
            case 3:
                return ((i3 - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(v() + 3, 7)) + 1;
            case 5:
                return ((i3 - 1) % 7) + 1;
            case 6:
                return ((a0() - 1) % 7) + 1;
            case 7:
                return v();
            case 8:
                return ((a0() - 1) / 7) + 1;
            case 9:
                return i2;
            case 10:
                return ((((long) i4) * 12) + ((long) i2)) - 1;
            case 11:
                return i4;
            case 12:
                return i4;
            case 13:
                return i4 <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.s(j$.time.b.a("Unsupported field: ", pVar));
        }
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final p a(long j, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (p) super.a(j, pVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        n nVar = this.a;
        nVar.Y(aVar).b(j, aVar);
        int i = (int) j;
        int i2 = o.a[aVar.ordinal()];
        int i3 = this.d;
        int i4 = this.c;
        int i5 = this.b;
        switch (i2) {
            case 1:
                return i0(i5, i4, i);
            case 2:
                return K(Math.min(i, L()) - a0());
            case 3:
                return K((j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return K(j - ((long) (((int) Math.floorMod(v() + 3, 7)) + 1)));
            case 5:
                return K(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return K(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new p(nVar, j);
            case 8:
                return K((j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return i0(i5, i, i3);
            case 10:
                return W(j - (((((long) i5) * 12) + ((long) i4)) - 1));
            case 11:
                if (i5 < 1) {
                    i = 1 - i;
                }
                return i0(i, i4, i3);
            case 12:
                return i0(i, i4, i3);
            case 13:
                return i0(1 - i5, i4, i3);
            default:
                throw new j$.time.temporal.s(j$.time.b.a("Unsupported field: ", pVar));
        }
    }

    private p i0(int i, int i2, int i3) {
        n nVar = this.a;
        int iL0 = nVar.l0(i, i2);
        if (i3 > iL0) {
            i3 = iL0;
        }
        return new p(nVar, i, i2, i3);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (p) super.m(localDate);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b m(j$.time.temporal.l lVar) {
        return (p) super.m(lVar);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final InterfaceC0783b P(j$.time.temporal.o oVar) {
        return (p) super.P(oVar);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final long v() {
        return this.a.j0(this.b, this.c, this.d);
    }

    private int a0() {
        return this.a.i0(this.b, this.c) + this.d;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final boolean Q() {
        return this.a.D(this.b);
    }

    @Override // j$.time.chrono.AbstractC0785d
    final InterfaceC0783b X(long j) {
        return j == 0 ? this : i0(Math.addExact(this.b, (int) j), this.c, this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0785d
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final p W(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.b) * 12) + ((long) (this.c - 1)) + j;
        return i0(this.a.f0(Math.floorDiv(j2, 12L)), ((int) Math.floorMod(j2, 12L)) + 1, this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0785d
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final p K(long j) {
        return new p(this.a, v() + j);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final InterfaceC0783b b(long j, TemporalUnit temporalUnit) {
        return (p) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.temporal.Temporal
    public final Temporal b(long j, TemporalUnit temporalUnit) {
        return (p) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final InterfaceC0783b f(long j, TemporalUnit temporalUnit) {
        return (p) super.f(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public final Temporal f(long j, TemporalUnit temporalUnit) {
        return (p) super.f(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.b == pVar.b && this.c == pVar.c && this.d == pVar.d && this.a.equals(pVar.a);
    }

    @Override // j$.time.chrono.AbstractC0785d, j$.time.chrono.InterfaceC0783b
    public final int hashCode() {
        int iHashCode = this.a.getId().hashCode();
        int i = this.b;
        return (iHashCode ^ (i & (-2048))) ^ (((i << 11) + (this.c << 6)) + this.d);
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public final ChronoLocalDateTime M(j$.time.i iVar) {
        return C0787f.B(this, iVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new D((byte) 6, this);
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeInt(j(j$.time.temporal.a.YEAR));
        objectOutput.writeByte(j(j$.time.temporal.a.MONTH_OF_YEAR));
        objectOutput.writeByte(j(j$.time.temporal.a.DAY_OF_MONTH));
    }
}
