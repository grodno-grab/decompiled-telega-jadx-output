package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Q5 extends AbstractC0584t4 {
    public Q5(String str, double d) {
        super(2, str, Double.valueOf(d), new C0517qb(), new C0559s4(new Gb(new C0410m4(100))));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0584t4
    public final void a(C0251fo c0251fo) {
        C0303ho c0303ho = c0251fo.d;
        c0303ho.c = ((Double) this.f).doubleValue() + c0303ho.c;
    }
}
