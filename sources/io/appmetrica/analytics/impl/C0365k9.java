package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0365k9 {
    public final We a;
    public final xo b;
    public final Rk c;
    public final L6 d;
    public final H8 e;
    public final Jk f;
    public final C0330j0 g;
    public final Z4 h;
    public final TimeProvider i;
    public final int j;
    public long k;
    public int l;

    public C0365k9(We we, xo xoVar, Rk rk, L6 l6, C0330j0 c0330j0, H8 h8, Jk jk, int i, Z4 z4, SystemTimeProvider systemTimeProvider) {
        this.a = we;
        this.b = xoVar;
        this.c = rk;
        this.d = l6;
        this.g = c0330j0;
        this.e = h8;
        this.f = jk;
        this.j = i;
        this.i = systemTimeProvider;
        this.h = z4;
        this.k = we.i();
        this.l = we.h();
    }

    public final void a(P5 p5, Tk tk) {
        Map map = p5.p;
        Jk jk = this.f;
        jk.getClass();
        map.putAll(new HashMap(jk.b));
        p5.c(this.a.j());
        p5.o = Integer.valueOf(this.b.b());
        C0305i0 c0305i0A = this.g.a();
        H8 h8 = this.e;
        h8.getClass();
        G8 g8 = (G8) h8.b.a(EnumC0135bb.a(p5.d));
        L6 l6 = this.d;
        C0738z8 c0738z8A = g8.a(p5);
        int i = p5.d;
        xo xoVar = this.b;
        C0286h7 c0286h7 = new C0286h7(l6.g, tk, i, xoVar, c0738z8A, (C0373kh) l6.h.k.a(), c0305i0A);
        Long lValueOf = Long.valueOf(tk.a);
        Vk vk = tk.d;
        Long lValueOf2 = Long.valueOf(tk.b);
        EnumC0135bb enumC0135bbA = EnumC0135bb.a(c0286h7.h.d);
        long jOptLong = 0;
        if (!AbstractC0664w9.g.contains(EnumC0135bb.a(i))) {
            synchronized (xoVar) {
                JSONObject jSONObjectA = xoVar.a.a();
                jOptLong = jSONObjectA.optLong("global_number", 0L);
                xoVar.a.a(jSONObjectA.put("global_number", 1 + jOptLong));
            }
        }
        l6.a(l6.l.fromModel(new C0208e7(lValueOf, vk, lValueOf2, enumC0135bbA, Long.valueOf(jOptLong), Long.valueOf(tk.c), c0286h7.a())));
        this.h.a.h();
    }
}
