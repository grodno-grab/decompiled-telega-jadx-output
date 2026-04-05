package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Ih implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Throwable c;
    public final /* synthetic */ C0271gi d;

    public Ih(C0271gi c0271gi, String str, String str2, Throwable th) {
        this.d = c0271gi;
        this.a = str;
        this.b = str2;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.d;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportError(this.a, this.b, this.c);
    }
}
