package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Wh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ C0271gi c;

    public Wh(C0271gi c0271gi, String str, byte[] bArr) {
        this.c = c0271gi;
        this.a = str;
        this.b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.c;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).setSessionExtra(this.a, this.b);
    }
}
