package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Sh implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C0271gi b;

    public Sh(C0271gi c0271gi, boolean z) {
        this.b = c0271gi;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).setDataSendingEnabled(this.a);
    }
}
