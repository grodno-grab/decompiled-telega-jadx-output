package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Yh implements Runnable {
    public final /* synthetic */ Qn a;
    public final /* synthetic */ C0271gi b;

    public Yh(C0271gi c0271gi, Qn qn) {
        this.b = c0271gi;
        this.a = qn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).a(this.a);
    }
}
