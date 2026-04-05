package io.appmetrica.analytics.impl;

import android.text.TextUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0122ao extends Rg {
    public C0122ao(X4 x4) {
        super(x4);
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        String strJ = this.a.c.j();
        String str = p5.h;
        this.a.c.j(str).b();
        if (TextUtils.equals(strJ, str)) {
            return false;
        }
        this.a.a(M3.o());
        return false;
    }
}
