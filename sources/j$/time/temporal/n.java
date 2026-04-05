package j$.time.temporal;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n implements r, l {
    public final /* synthetic */ int a;

    public /* synthetic */ n(int i) {
        this.a = i;
    }

    @Override // j$.time.temporal.l
    public Temporal d(Temporal temporal) {
        a aVar = a.DAY_OF_MONTH;
        return temporal.a(temporal.l(aVar).d(), aVar);
    }

    @Override // j$.time.temporal.r
    public Object l(TemporalAccessor temporalAccessor) {
        switch (this.a) {
            case 1:
                return (ZoneId) temporalAccessor.c(q.a);
            case 2:
                return (j$.time.chrono.k) temporalAccessor.c(q.b);
            case 3:
                return (TemporalUnit) temporalAccessor.c(q.c);
            case 4:
                a aVar = a.OFFSET_SECONDS;
                if (temporalAccessor.g(aVar)) {
                    return ZoneOffset.h0(temporalAccessor.j(aVar));
                }
                return null;
            case 5:
                ZoneId zoneId = (ZoneId) temporalAccessor.c(q.a);
                return zoneId != null ? zoneId : (ZoneId) temporalAccessor.c(q.d);
            case 6:
                a aVar2 = a.EPOCH_DAY;
                if (temporalAccessor.g(aVar2)) {
                    return LocalDate.m0(temporalAccessor.h(aVar2));
                }
                return null;
            default:
                a aVar3 = a.NANO_OF_DAY;
                if (temporalAccessor.g(aVar3)) {
                    return j$.time.i.h0(temporalAccessor.h(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ZoneId";
            case 2:
                return "Chronology";
            case 3:
                return "Precision";
            case 4:
                return "ZoneOffset";
            case 5:
                return "Zone";
            case 6:
                return "LocalDate";
            case 7:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
