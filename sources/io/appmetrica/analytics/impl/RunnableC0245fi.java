package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0245fi implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C0271gi c;

    public RunnableC0245fi(C0271gi c0271gi, String str, String str2) {
        this.c = c0271gi;
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.c;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportEvent(this.a, this.b);
    }
}
