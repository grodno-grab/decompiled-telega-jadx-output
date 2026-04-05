package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class P1 implements Runnable {
    public final /* synthetic */ InterfaceC0112ae a;
    public final /* synthetic */ C0712y7 b;

    public P1(R1 r1, C0712y7 c0712y7) {
        this.a = r1;
        this.b = c0712y7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.consume(this.b);
    }
}
