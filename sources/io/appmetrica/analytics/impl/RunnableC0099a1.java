package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0099a1 implements Runnable {
    public final /* synthetic */ DeferredDeeplinkListener a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0099a1(C0581t1 c0581t1, DeferredDeeplinkListener deferredDeeplinkListener) {
        this.b = c0581t1;
        this.a = deferredDeeplinkListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        c0705y0.f().a(this.a);
    }
}
