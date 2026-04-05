package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.chrono.InterfaceC0783b;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class z {
    private TemporalAccessor a;
    private DateTimeFormatter b;
    private int c;

    z(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.k kVarA = dateTimeFormatter.a();
        if (kVarA != null) {
            j$.time.chrono.k kVar = (j$.time.chrono.k) temporalAccessor.c(j$.time.temporal.q.a());
            ZoneId zoneId = (ZoneId) temporalAccessor.c(j$.time.temporal.q.g());
            InterfaceC0783b interfaceC0783bT = null;
            kVarA = Objects.equals(kVarA, kVar) ? null : kVarA;
            if (kVarA != null) {
                j$.time.chrono.k kVar2 = kVarA != null ? kVarA : kVar;
                if (kVarA != null) {
                    if (temporalAccessor.g(j$.time.temporal.a.EPOCH_DAY)) {
                        interfaceC0783bT = kVar2.t(temporalAccessor);
                    } else if (kVarA != j$.time.chrono.r.d || kVar != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.X() && temporalAccessor.g(aVar)) {
                                throw new DateTimeException("Unable to apply override chronology '" + kVarA + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new y(interfaceC0783bT, temporalAccessor, kVar2, zoneId);
            }
        }
        this.a = temporalAccessor;
        this.b = dateTimeFormatter;
    }

    final TemporalAccessor d() {
        return this.a;
    }

    final Locale c() {
        return this.b.c();
    }

    final D b() {
        return this.b.b();
    }

    final void g() {
        this.c++;
    }

    final void a() {
        this.c--;
    }

    final Object f(j$.time.temporal.r rVar) {
        TemporalAccessor temporalAccessor = this.a;
        Object objC = temporalAccessor.c(rVar);
        if (objC != null || this.c != 0) {
            return objC;
        }
        throw new DateTimeException("Unable to extract " + rVar + " from temporal " + temporalAccessor);
    }

    final Long e(j$.time.temporal.p pVar) {
        int i = this.c;
        TemporalAccessor temporalAccessor = this.a;
        if (i <= 0 || temporalAccessor.g(pVar)) {
            return Long.valueOf(temporalAccessor.h(pVar));
        }
        return null;
    }

    public final String toString() {
        return this.a.toString();
    }
}
