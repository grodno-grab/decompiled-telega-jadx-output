package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Wg extends Rg {
    public final xo b;

    public Wg(X4 x4) {
        this(x4, x4.u());
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        X4 x4 = this.a;
        if (this.b.c()) {
            return false;
        }
        if (!this.b.d()) {
            C0365k9 c0365k9 = x4.n;
            c0365k9.c.b(P5.a(p5, EnumC0135bb.EVENT_TYPE_FIRST_ACTIVATION));
        }
        xo xoVar = this.b;
        synchronized (xoVar) {
            yo yoVar = xoVar.a;
            yoVar.a(yoVar.a().put("first_event_done", true));
        }
        return false;
    }

    public Wg(X4 x4, xo xoVar) {
        super(x4);
        this.b = xoVar;
    }
}
