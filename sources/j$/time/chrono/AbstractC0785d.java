package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractC0785d implements InterfaceC0783b, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    abstract InterfaceC0783b K(long j);

    abstract InterfaceC0783b W(long j);

    abstract InterfaceC0783b X(long j);

    @Override // j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal f(long j, TemporalUnit temporalUnit) {
        return f(j, temporalUnit);
    }

    static InterfaceC0783b s(k kVar, Temporal temporal) {
        InterfaceC0783b interfaceC0783b = (InterfaceC0783b) temporal;
        AbstractC0782a abstractC0782a = (AbstractC0782a) kVar;
        if (abstractC0782a.equals(interfaceC0783b.i())) {
            return interfaceC0783b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + abstractC0782a.getId() + ", actual: " + interfaceC0783b.i().getId());
    }

    AbstractC0785d() {
    }

    @Override // j$.time.temporal.Temporal
    public InterfaceC0783b b(long j, TemporalUnit temporalUnit) {
        boolean z = temporalUnit instanceof ChronoUnit;
        if (!z) {
            if (!z) {
                return s(i(), temporalUnit.q(this, j));
            }
            throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
        switch (AbstractC0784c.a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return K(j);
            case 2:
                return K(Math.multiplyExact(j, 7));
            case 3:
                return W(j);
            case 4:
                return X(j);
            case 5:
                return X(Math.multiplyExact(j, 10));
            case 6:
                return X(Math.multiplyExact(j, 100));
            case 7:
                return X(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(h(aVar), j), (j$.time.temporal.p) aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    @Override // j$.time.chrono.InterfaceC0783b, j$.time.temporal.Temporal
    public long n(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        InterfaceC0783b interfaceC0783bT = i().t(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.s(this, interfaceC0783bT);
        }
        switch (AbstractC0784c.a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return interfaceC0783bT.v() - v();
            case 2:
                return (interfaceC0783bT.v() - v()) / 7;
            case 3:
                return B(interfaceC0783bT);
            case 4:
                return B(interfaceC0783bT) / 12;
            case 5:
                return B(interfaceC0783bT) / 120;
            case 6:
                return B(interfaceC0783bT) / 1200;
            case 7:
                return B(interfaceC0783bT) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return interfaceC0783bT.h(aVar) - h(aVar);
            default:
                throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
        }
    }

    private long B(InterfaceC0783b interfaceC0783b) {
        if (i().Y(j$.time.temporal.a.MONTH_OF_YEAR).d() != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        long jH = h(aVar) * 32;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_MONTH;
        return (((interfaceC0783b.h(aVar) * 32) + ((long) interfaceC0783b.j(aVar2))) - (jH + ((long) j(aVar2)))) / 32;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0783b) && compareTo((InterfaceC0783b) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public int hashCode() {
        long jV = v();
        return ((int) (jV ^ (jV >>> 32))) ^ ((AbstractC0782a) i()).hashCode();
    }

    @Override // j$.time.temporal.Temporal
    public InterfaceC0783b m(j$.time.temporal.l lVar) {
        return s(i(), lVar.d(this));
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public String toString() {
        long jH = h(j$.time.temporal.a.YEAR_OF_ERA);
        long jH2 = h(j$.time.temporal.a.MONTH_OF_YEAR);
        long jH3 = h(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(((AbstractC0782a) i()).getId());
        sb.append(" ");
        sb.append(u());
        sb.append(" ");
        sb.append(jH);
        sb.append(jH2 < 10 ? "-0" : "-");
        sb.append(jH2);
        sb.append(jH3 < 10 ? "-0" : "-");
        sb.append(jH3);
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    public InterfaceC0783b a(long j, j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.s(j$.time.b.a("Unsupported field: ", pVar));
        }
        return s(i(), pVar.q(this, j));
    }

    @Override // j$.time.chrono.InterfaceC0783b
    public InterfaceC0783b P(j$.time.temporal.o oVar) {
        return s(i(), oVar.q(this));
    }
}
