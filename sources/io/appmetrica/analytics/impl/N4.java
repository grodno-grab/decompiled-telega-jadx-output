package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class N4 {
    public final C0685x5 a;
    public final Ec b;
    public final Ec c;

    public N4(L6 l6, Qg qg) {
        C0594te c0594te = new C0594te(l6);
        this.a = new C0685x5(l6);
        this.b = new Ec(c0594te, new M4(qg));
        this.c = new Ec(c0594te, L4.a);
    }

    public final List<F8> a() {
        return CollectionsKt.listOf((Object[]) new F8[]{this.a, this.b});
    }

    public final List<F8> b() {
        return CollectionsKt.listOf(this.c);
    }
}
