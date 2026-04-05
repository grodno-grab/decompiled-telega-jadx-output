package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Mh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ C0271gi b;

    public Mh(C0271gi c0271gi, String str) {
        this.b = c0271gi;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).setUserProfileID(this.a);
    }
}
