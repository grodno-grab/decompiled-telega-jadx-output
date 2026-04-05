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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class F extends AbstractC0782a implements Serializable {
    public static final F d = new F();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // j$.time.chrono.k
    public final l R(int i) {
        if (i == 0) {
            return I.BEFORE_BE;
        }
        if (i == 1) {
            return I.BE;
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    private F() {
    }

    @Override // j$.time.chrono.k
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.k
    public final String V() {
        return "buddhist";
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b G(int i, int i2, int i3) {
        return new H(LocalDate.of(i - 543, i2, i3));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b z(int i, int i2) {
        return new H(LocalDate.n0(i - 543, i2));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b r(long j) {
        return new H(LocalDate.m0(j));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b O() {
        return new H(LocalDate.K(LocalDate.k0(Clock.b())));
    }

    @Override // j$.time.chrono.k
    public final InterfaceC0783b t(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof H) {
            return (H) temporalAccessor;
        }
        return new H(LocalDate.K(temporalAccessor));
    }

    @Override // j$.time.chrono.k
    public final boolean D(long j) {
        return r.d.D(j - 543);
    }

    @Override // j$.time.chrono.k
    public final int w(l lVar, int i) {
        if (lVar instanceof I) {
            return lVar == I.BE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // j$.time.chrono.k
    public final List C() {
        return j$.time.c.c(I.values());
    }

    @Override // j$.time.chrono.k
    public final j$.time.temporal.t Y(j$.time.temporal.a aVar) {
        int i = E.a[aVar.ordinal()];
        if (i == 1) {
            j$.time.temporal.t tVarB = j$.time.temporal.a.PROLEPTIC_MONTH.B();
            return j$.time.temporal.t.j(tVarB.e() + 6516, tVarB.d() + 6516);
        }
        if (i == 2) {
            j$.time.temporal.t tVarB2 = j$.time.temporal.a.YEAR.B();
            return j$.time.temporal.t.k(1L, (-(tVarB2.e() + 543)) + 1, tVarB2.d() + 543);
        }
        if (i == 3) {
            j$.time.temporal.t tVarB3 = j$.time.temporal.a.YEAR.B();
            return j$.time.temporal.t.j(tVarB3.e() + 543, tVarB3.d() + 543);
        }
        return aVar.B();
    }

    @Override // j$.time.chrono.AbstractC0782a, j$.time.chrono.k
    public final InterfaceC0783b T(Map map, j$.time.format.F f) {
        return (H) super.T(map, f);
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
