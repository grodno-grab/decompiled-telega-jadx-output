package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0523qh extends Rg {
    public C0523qh(X4 x4) {
        super(x4);
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        ((C0361k5) this.a.p).e();
        Rk rk = this.a.j;
        synchronized (rk) {
            try {
                Dk dkB = rk.b(p5);
                if (dkB.g) {
                    dkB.g = false;
                    Uk uk = dkB.b;
                    uk.a(Uk.i, Boolean.FALSE);
                    uk.b();
                }
                if (rk.g != 1) {
                    rk.b(rk.f, p5);
                }
                rk.g = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
