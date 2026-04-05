package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Jh implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ C0271gi b;

    public Jh(C0271gi c0271gi, Throwable th) {
        this.b = c0271gi;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportUnhandledException(this.a);
    }
}
