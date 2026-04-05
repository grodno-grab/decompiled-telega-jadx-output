package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Hh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ C0271gi c;

    public Hh(C0271gi c0271gi, String str, Throwable th) {
        this.c = c0271gi;
        this.a = str;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.c;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportError(this.a, this.b);
    }
}
