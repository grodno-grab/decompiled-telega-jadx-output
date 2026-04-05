package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class W0 implements Runnable {
    public final /* synthetic */ C0581t1 a;

    public W0(C0581t1 c0581t1) {
        this.a = c0581t1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.a).sendEventsBuffer();
    }
}
