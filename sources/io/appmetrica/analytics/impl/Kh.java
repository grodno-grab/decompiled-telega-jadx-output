package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Kh implements Runnable {
    public final /* synthetic */ C0271gi a;

    public Kh(C0271gi c0271gi) {
        this.a = c0271gi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.a;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).resumeSession();
    }
}
