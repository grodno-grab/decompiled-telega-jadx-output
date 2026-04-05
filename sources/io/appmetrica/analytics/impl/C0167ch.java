package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0167ch extends Rg {
    public C0167ch(X4 x4) {
        super(x4);
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        Dk dkB;
        Tk tk;
        C0365k9 c0365k9 = this.a.n;
        Rk rk = c0365k9.c;
        if (rk.g == 0) {
            dkB = rk.d.b();
            Dk dkB2 = rk.e.b();
            if ((dkB == null ? -1L : dkB.d) <= (dkB2 != null ? dkB2.d : -1L)) {
                dkB = dkB2;
            }
        } else {
            dkB = rk.f;
        }
        if (dkB != null) {
            tk = new Tk();
            tk.a = dkB.d;
            long andIncrement = dkB.f.getAndIncrement();
            Uk uk = dkB.b;
            uk.a(Uk.g, Long.valueOf(dkB.f.get()));
            uk.b();
            tk.b = andIncrement;
            tk.c = TimeUnit.MILLISECONDS.toSeconds(dkB.j);
            tk.d = dkB.c.a;
        } else {
            long j = p5.j;
            long jA = rk.b.a();
            L6 l6 = rk.a.e;
            Vk vk = Vk.BACKGROUND;
            l6.a(jA, vk, j);
            Tk tk2 = new Tk();
            tk2.a = jA;
            tk2.d = vk;
            tk2.b = 0L;
            tk2.c = 0L;
            tk = tk2;
        }
        c0365k9.a(p5, tk);
        return false;
    }
}
