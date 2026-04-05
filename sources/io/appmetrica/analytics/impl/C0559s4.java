package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0559s4 extends J2 {
    public C0559s4(InterfaceC0332j2 interfaceC0332j2) {
        super(interfaceC0332j2);
    }

    @Override // io.appmetrica.analytics.impl.J2
    public final C0251fo a(Cdo cdo, C0251fo c0251fo, InterfaceC0307i2 interfaceC0307i2) {
        if (c0251fo == null || c0251fo.c.b) {
            return this.a.a(cdo, ((Ad) interfaceC0307i2).a());
        }
        c0251fo.c = new C0277go();
        return c0251fo;
    }
}
