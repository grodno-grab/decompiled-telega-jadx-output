package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0393lc implements InterfaceC0257g4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0257g4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0418mc a(Context context, C0181d5 c0181d5, P3 p3, C0485p4 c0485p4) {
        Bg bg;
        C0443nc c0443nc = new C0443nc(p3.b, p3.a);
        Cg cg = new Cg(new C0518qc());
        synchronized (c0181d5) {
            bg = (Bg) c0181d5.a(c0443nc, c0485p4, cg, c0181d5.a);
        }
        return new C0418mc(context, bg);
    }
}
