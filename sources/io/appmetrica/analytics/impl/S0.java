package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class S0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C0581t1 b;

    public S0(C0581t1 c0581t1, boolean z) {
        this.b = c0581t1;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0730z0 c0730z0 = this.b.a;
        boolean z = this.a;
        c0730z0.getClass();
        C0705y0.c().setDataSendingEnabled(z);
    }
}
