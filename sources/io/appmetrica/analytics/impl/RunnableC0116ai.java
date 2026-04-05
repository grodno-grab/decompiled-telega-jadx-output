package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0116ai implements Runnable {
    public final /* synthetic */ V a;
    public final /* synthetic */ C0271gi b;

    public RunnableC0116ai(C0271gi c0271gi, V v) {
        this.b = c0271gi;
        this.a = v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).a(this.a);
    }
}
