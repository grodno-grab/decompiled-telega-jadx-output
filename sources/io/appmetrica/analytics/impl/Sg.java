package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: loaded from: classes4.dex */
public final class Sg implements InterfaceC0182d6 {
    public final Context a;
    public final C0102a4 b;
    public final IHandlerExecutor c = C0441na.k().w().d();

    public Sg(Context context, C0102a4 c0102a4) {
        this.a = context;
        this.b = c0102a4;
    }

    public final void a(P5 p5, Bundle bundle) {
        if (p5.m()) {
            return;
        }
        this.c.execute(new RunnableC0398lh(this.a, p5, bundle, this.b));
    }

    public final void a(P3 p3, P5 p5, C0485p4 c0485p4) {
        this.b.a(p3, c0485p4).a(p5, c0485p4);
        this.b.a(p3.b, p3.c, p3.d);
    }
}
