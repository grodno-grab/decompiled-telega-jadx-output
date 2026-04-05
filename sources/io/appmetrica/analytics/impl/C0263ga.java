package io.appmetrica.analytics.impl;

import android.os.Bundle;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0263ga extends A4 {
    public C0263ga(C0684x4 c0684x4) {
        super(c0684x4);
    }

    @Override // io.appmetrica.analytics.impl.A4
    public final boolean a(P5 p5, C0609u4 c0609u4) {
        Bundle bundle = p5.m;
        Xa xa = bundle != null ? (Xa) bundle.getParcelable("io.appmetrica.analytics.impl.IdentifiersData") : null;
        if (xa != null) {
            if (xa.d) {
                C0460o4 c0460o4 = c0609u4.b.d.a;
                Boolean bool = c0460o4.n;
                Boolean bool2 = c0460o4.i;
                C0441na.I.c().c(bool != null ? bool.booleanValue() : true);
                C0441na.I.h().b(bool2);
            }
        }
        this.a.a(xa);
        return false;
    }
}
