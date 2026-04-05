package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0400lj implements InterfaceC0257g4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0257g4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0298hj a(Context context, C0181d5 c0181d5, P3 p3, C0485p4 c0485p4) {
        Bg bg;
        Q4 q4 = new Q4(p3.b, p3.a);
        synchronized (c0181d5) {
            bg = (Bg) c0181d5.a.get(q4.toString());
        }
        return new C0298hj(bg);
    }
}
