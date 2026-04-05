package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Zn extends A4 {
    public final E6 b;

    public Zn(C0684x4 c0684x4, E6 e6) {
        super(c0684x4);
        this.b = e6;
    }

    @Override // io.appmetrica.analytics.impl.A4
    public final boolean a(P5 p5, C0609u4 c0609u4) {
        C0460o4 c0460o4 = c0609u4.b.d.a;
        this.b.a(c0460o4.i);
        Kb kbM = C0441na.I.m();
        if (Boolean.TRUE.equals(c0460o4.b)) {
            kbM.a(true);
        } else {
            if (Boolean.FALSE.equals(c0460o4.b)) {
                kbM.a(false);
            }
        }
        kbM.a(c0460o4.c);
        Boolean bool = c0460o4.n;
        C0441na.I.c().b(bool != null ? bool.booleanValue() : true);
        return false;
    }
}
