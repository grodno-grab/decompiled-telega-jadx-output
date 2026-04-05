package j$.time.chrono;

import j$.time.Clock;
import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends AbstractC0782a implements Serializable {
    public static final z d = new z();
    private static final long serialVersionUID = 1039765215346859963L;

    private z() {
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "Minguo";
    }

    @Override // j$.time.chrono.k
    public final l R(int i) {
        if (i == 0) {
            return C.BEFORE_ROC;
        }
        if (i == 1) {
            return C.ROC;
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    @Override // j$.time.chrono.k
    public final String V() {
        return "roc";
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b G(int i, int i2, int i3) {
        return new B(LocalDate.of(i + 1911, i2, i3));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b z(int i, int i2) {
        return new B(LocalDate.n0(i + 1911, i2));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b r(long j) {
        return new B(LocalDate.m0(j));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b O() {
        return new B(LocalDate.K(LocalDate.k0(Clock.b())));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b t(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof B) {
            return (B) temporalAccessor;
        }
        return new B(LocalDate.K(temporalAccessor));
    }

    @Override // j$.time.chrono.k
    public final boolean D(long j) {
        return r.d.D(j + 1911);
    }

    @Override // j$.time.chrono.k
    public final int w(l lVar, int i) {
        if (lVar instanceof C) {
            return lVar == C.ROC ? i : 1 - i;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.k
    public final List C() {
        return j$.time.c.c(C.values());
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.t Y(j$.time.temporal.a aVar) {
        int i = y.a[aVar.ordinal()];
        if (i == 1) {
            j$.time.temporal.t tVarB = j$.time.temporal.a.PROLEPTIC_MONTH.B();
            return j$.time.temporal.t.j(tVarB.e() - 22932, tVarB.d() - 22932);
        }
        if (i == 2) {
            j$.time.temporal.t tVarB2 = j$.time.temporal.a.YEAR.B();
            return j$.time.temporal.t.k(1L, tVarB2.d() - 1911, (-tVarB2.e()) + 1912);
        }
        if (i == 3) {
            j$.time.temporal.t tVarB3 = j$.time.temporal.a.YEAR.B();
            return j$.time.temporal.t.j(tVarB3.e() - 1911, tVarB3.d() - 1911);
        }
        return aVar.B();
    }

    @Override // j$.time.chrono.AbstractC0782a, j$.time.chrono.k
    public final InterfaceC0783b T(Map map, j$.time.format.F f) {
        return (B) super.T(map, f);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.k
    public final ChronoZonedDateTime x(Instant instant, ZoneId zoneId) {
        return j.K(this, instant, zoneId);
    }

    Object writeReplace() {
        return new D((byte) 1, this);
    }
}
