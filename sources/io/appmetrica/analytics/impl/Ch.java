package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Ch implements InterfaceC0257g4 {
    public final Y4 a;

    public Ch(Y4 y4) {
        this.a = y4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0257g4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Ag a(Context context, C0181d5 c0181d5, P3 p3, C0485p4 c0485p4) {
        Bg bg;
        Q4 q4 = new Q4(p3.b, p3.a);
        Cg cg = new Cg(this.a);
        synchronized (c0181d5) {
            bg = (Bg) c0181d5.a(q4, c0485p4, cg, c0181d5.a);
        }
        return new Ag(context, bg);
    }
}
