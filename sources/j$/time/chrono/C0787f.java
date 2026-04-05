package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
final class C0787f implements ChronoLocalDateTime, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    private final transient InterfaceC0783b a;
    private final transient j$.time.i b;

    static C0787f B(InterfaceC0783b interfaceC0783b, j$.time.i iVar) {
        return new C0787f(interfaceC0783b, iVar);
    }

    static C0787f s(k kVar, Temporal temporal) {
        C0787f c0787f = (C0787f) temporal;
        AbstractC0782a abstractC0782a = (AbstractC0782a) kVar;
        if (abstractC0782a.equals(c0787f.i())) {
            return c0787f;
        }
        throw new ClassCastException("Chronology mismatch, required: " + abstractC0782a.getId() + ", actual: " + c0787f.i().getId());
    }

    private C0787f(InterfaceC0783b interfaceC0783b, j$.time.i iVar) {
        Objects.requireNonNull(iVar, "time");
        this.a = interfaceC0783b;
        this.b = iVar;
    }

    private C0787f f0(Temporal temporal, j$.time.i iVar) {
        InterfaceC0783b interfaceC0783b = this.a;
        return (interfaceC0783b == temporal && this.b == iVar) ? this : new C0787f(AbstractC0785d.s(interfaceC0783b.i(), temporal), iVar);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final InterfaceC0783b p() {
        return this.a;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final j$.time.i o() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return pVar != null && pVar.a0(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        return aVar.X() || aVar.g0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) pVar).g0() ? this.b : this.a).l(pVar);
        }
        return pVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int j(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).g0() ? this.b.j(pVar) : this.a.j(pVar);
        }
        return l(pVar).a(h(pVar), pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).g0() ? this.b.h(pVar) : this.a.h(pVar);
        }
        return pVar.s(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final C0787f m(LocalDate localDate) {
        if (localDate != null) {
            return f0(localDate, this.b);
        }
        return s(this.a.i(), (C0787f) localDate.d(this));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final C0787f a(long j, j$.time.temporal.p pVar) {
        boolean z = pVar instanceof j$.time.temporal.a;
        InterfaceC0783b interfaceC0783b = this.a;
        if (z) {
            boolean zG0 = ((j$.time.temporal.a) pVar).g0();
            j$.time.i iVar = this.b;
            if (zG0) {
                return f0(interfaceC0783b, iVar.a(j, pVar));
            }
            return f0(interfaceC0783b.a(j, pVar), iVar);
        }
        return s(interfaceC0783b.i(), pVar.q(this, j));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final C0787f b(long j, TemporalUnit temporalUnit) {
        boolean z = temporalUnit instanceof ChronoUnit;
        InterfaceC0783b interfaceC0783b = this.a;
        if (z) {
            int i = AbstractC0786e.a[((ChronoUnit) temporalUnit).ordinal()];
            j$.time.i iVar = this.b;
            switch (i) {
                case 1:
                    return X(this.a, 0L, 0L, 0L, j);
                case 2:
                    C0787f c0787fF0 = f0(interfaceC0783b.b(j / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), iVar);
                    return c0787fF0.X(c0787fF0.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
                case 3:
                    C0787f c0787fF02 = f0(interfaceC0783b.b(j / 86400000, (TemporalUnit) ChronoUnit.DAYS), iVar);
                    return c0787fF02.X(c0787fF02.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
                case 4:
                    return W(j);
                case 5:
                    return X(this.a, 0L, j, 0L, 0L);
                case 6:
                    return X(this.a, j, 0L, 0L, 0L);
                case 7:
                    C0787f c0787fF03 = f0(interfaceC0783b.b(j / 256, (TemporalUnit) ChronoUnit.DAYS), iVar);
                    return c0787fF03.X(c0787fF03.a, (j % 256) * 12, 0L, 0L, 0L);
                default:
                    return f0(interfaceC0783b.b(j, temporalUnit), iVar);
            }
        }
        return s(interfaceC0783b.i(), temporalUnit.q(this, j));
    }

    final C0787f W(long j) {
        return X(this.a, 0L, 0L, j, 0L);
    }

    private C0787f X(InterfaceC0783b interfaceC0783b, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        j$.time.i iVarH0 = this.b;
        if (j5 == 0) {
            return f0(interfaceC0783b, iVarH0);
        }
        long j6 = j2 / 1440;
        long j7 = j / 24;
        long j8 = (j2 % 1440) * 60000000000L;
        long j9 = ((j % 24) * 3600000000000L) + j8 + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L);
        long jP0 = iVarH0.p0();
        long j10 = j9 + jP0;
        long jFloorDiv = Math.floorDiv(j10, 86400000000000L) + j7 + j6 + (j3 / 86400) + (j4 / 86400000000000L);
        long jFloorMod = Math.floorMod(j10, 86400000000000L);
        if (jFloorMod != jP0) {
            iVarH0 = j$.time.i.h0(jFloorMod);
        }
        return f0(interfaceC0783b.b(jFloorDiv, (TemporalUnit) ChronoUnit.DAYS), iVarH0);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime I(ZoneId zoneId) {
        return j.B(zoneId, null, this);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDateTime chronoLocalDateTimeC0 = i().c0(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.s(this, chronoLocalDateTimeC0);
        }
        ChronoUnit chronoUnit = ChronoUnit.DAYS;
        boolean z = ((ChronoUnit) temporalUnit).compareTo(chronoUnit) < 0;
        j$.time.i iVar = this.b;
        InterfaceC0783b interfaceC0783b = this.a;
        if (!z) {
            InterfaceC0783b interfaceC0783bP = chronoLocalDateTimeC0.p();
            if (chronoLocalDateTimeC0.o().compareTo(iVar) < 0) {
                interfaceC0783bP = interfaceC0783bP.f(1L, (TemporalUnit) chronoUnit);
            }
            return interfaceC0783b.n(interfaceC0783bP, temporalUnit);
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        long jH = chronoLocalDateTimeC0.h(aVar) - interfaceC0783b.h(aVar);
        switch (AbstractC0786e.a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                jH = Math.multiplyExact(jH, 86400000000000L);
                break;
            case 2:
                jH = Math.multiplyExact(jH, 86400000000L);
                break;
            case 3:
                jH = Math.multiplyExact(jH, 86400000L);
                break;
            case 4:
                jH = Math.multiplyExact(jH, 86400);
                break;
            case 5:
                jH = Math.multiplyExact(jH, 1440);
                break;
            case 6:
                jH = Math.multiplyExact(jH, 24);
                break;
            case 7:
                jH = Math.multiplyExact(jH, 2);
                break;
        }
        return Math.addExact(jH, iVar.n(chronoLocalDateTimeC0.o(), temporalUnit));
    }

    private Object writeReplace() {
        return new D((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }
}
