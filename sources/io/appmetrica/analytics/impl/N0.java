package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class N0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ C0581t1 b;

    public N0(C0581t1 c0581t1, String str) {
        this.b = c0581t1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.d().b.a(this.a, false);
    }
}
