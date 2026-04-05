package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: classes4.dex */
public final class X0 implements Runnable {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ C0581t1 b;

    public X0(C0581t1 c0581t1, AdRevenue adRevenue) {
        this.b = c0581t1;
        this.a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportAdRevenue(this.a);
    }
}
