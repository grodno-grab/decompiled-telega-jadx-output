package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class T0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ C0581t1 b;

    public T0(C0581t1 c0581t1, String str) {
        this.b = c0581t1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0730z0 c0730z0 = this.b.a;
        String str = this.a;
        c0730z0.getClass();
        C0705y0.c().setUserProfileID(str);
    }
}
