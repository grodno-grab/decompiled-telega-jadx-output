package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0228f1 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C0581t1 c;

    public RunnableC0228f1(C0581t1 c0581t1, String str, String str2) {
        this.c = c0581t1;
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0730z0 c0730z0 = this.c.a;
        String str = this.a;
        String str2 = this.b;
        c0730z0.getClass();
        C0705y0.c().putAppEnvironmentValue(str, str2);
    }
}
