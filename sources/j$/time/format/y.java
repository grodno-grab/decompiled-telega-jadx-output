package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC0783b;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes7.dex */
final class y implements TemporalAccessor {
    final /* synthetic */ InterfaceC0783b a;
    final /* synthetic */ TemporalAccessor b;
    final /* synthetic */ j$.time.chrono.k c;
    final /* synthetic */ ZoneId d;

    y(InterfaceC0783b interfaceC0783b, TemporalAccessor temporalAccessor, j$.time.chrono.k kVar, ZoneId zoneId) {
        this.a = interfaceC0783b;
        this.b = temporalAccessor;
        this.c = kVar;
        this.d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.p pVar) {
        InterfaceC0783b interfaceC0783b = this.a;
        if (interfaceC0783b != null && pVar.X()) {
            return interfaceC0783b.g(pVar);
        }
        return this.b.g(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        InterfaceC0783b interfaceC0783b = this.a;
        if (interfaceC0783b != null && pVar.X()) {
            return interfaceC0783b.l(pVar);
        }
        return this.b.l(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        InterfaceC0783b interfaceC0783b = this.a;
        if (interfaceC0783b != null && pVar.X()) {
            return interfaceC0783b.h(pVar);
        }
        return this.b.h(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object c(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.a()) {
            return this.c;
        }
        if (rVar == j$.time.temporal.q.g()) {
            return this.d;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return this.b.c(rVar);
        }
        return rVar.l(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.k kVar = this.c;
        if (kVar != null) {
            str = " with chronology " + kVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.b + str + str2;
    }
}
