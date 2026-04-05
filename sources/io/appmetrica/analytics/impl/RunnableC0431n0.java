package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0431n0 implements Runnable {
    public final /* synthetic */ C0481p0 a;

    public RunnableC0431n0(C0481p0 c0481p0) {
        this.a = c0481p0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0481p0 c0481p0 = this.a;
        synchronized (c0481p0) {
            if (c0481p0.a != null && c0481p0.a()) {
                try {
                    c0481p0.d = null;
                    c0481p0.a.unbindService(c0481p0.j);
                } catch (Throwable unused) {
                }
            }
            c0481p0.d = null;
        }
    }
}
