package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0226f implements InterfaceC0231f4 {
    public final Context a;
    public final Bg b;

    public AbstractC0226f(Context context, Bg bg) {
        this.a = context.getApplicationContext();
        this.b = bg;
        bg.a(this);
        C0441na.k().n().b(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0231f4
    public final void a(P5 p5, C0485p4 c0485p4) {
        b(p5, c0485p4);
    }

    public final Bg b() {
        return this.b;
    }

    public abstract void b(P5 p5, C0485p4 c0485p4);

    public final Context c() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0231f4
    public final void a() {
        this.b.b(this);
        C0441na.I.m().a(this);
    }
}
