package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;

/* JADX INFO: loaded from: classes4.dex */
public final class Z0 implements Runnable {
    public final /* synthetic */ DeferredDeeplinkParametersListener a;
    public final /* synthetic */ C0581t1 b;

    public Z0(C0581t1 c0581t1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.b = c0581t1;
        this.a = deferredDeeplinkParametersListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        c0705y0.f().a(this.a);
    }
}
