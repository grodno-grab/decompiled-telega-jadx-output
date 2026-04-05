package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0386l5 implements Runnable {
    public final /* synthetic */ InterfaceC0112ae a;
    public final /* synthetic */ C0411m5 b;

    public RunnableC0386l5(C0411m5 c0411m5, InterfaceC0112ae interfaceC0112ae) {
        this.b = c0411m5;
        this.a = interfaceC0112ae;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b) {
            try {
                C0411m5 c0411m5 = this.b;
                Object obj = c0411m5.a;
                if (obj == null) {
                    c0411m5.b.add(this.a);
                } else {
                    this.a.consume(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
