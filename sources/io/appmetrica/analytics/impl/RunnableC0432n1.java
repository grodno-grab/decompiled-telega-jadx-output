package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0432n1 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0432n1(C0581t1 c0581t1, String str) {
        this.b = c0581t1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportEvent(this.a);
    }
}
