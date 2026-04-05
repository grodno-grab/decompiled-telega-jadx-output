package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0254g1 implements Runnable {
    public final /* synthetic */ C0581t1 a;

    public RunnableC0254g1(C0581t1 c0581t1) {
        this.a = c0581t1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.getClass();
        C0705y0.c().clearAppEnvironment();
    }
}
