package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0556s1 implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0556s1(C0581t1 c0581t1, Throwable th) {
        this.b = c0581t1;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportUnhandledException(this.a);
    }
}
