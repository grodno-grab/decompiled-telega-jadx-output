package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0418mc extends AbstractC0226f {
    public C0418mc(Context context, Bg bg) {
        super(context, bg);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0226f
    public final void b(P5 p5, C0485p4 c0485p4) {
        boolean zBooleanValue = ((Boolean) WrapUtils.getOrDefault(c0485p4.b.b, Boolean.FALSE)).booleanValue();
        Kb kbM = C0441na.I.m();
        kbM.a(zBooleanValue);
        kbM.a(c0485p4.b.c);
        Boolean bool = c0485p4.b.n;
        if (bool != null) {
            C0441na.I.c().b(bool.booleanValue());
        }
        this.b.a(p5, c0485p4);
    }
}
