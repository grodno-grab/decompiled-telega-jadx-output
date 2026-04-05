package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: loaded from: classes4.dex */
public final class V0 implements Runnable {
    public final /* synthetic */ Revenue a;
    public final /* synthetic */ C0581t1 b;

    public V0(C0581t1 c0581t1, Revenue revenue) {
        this.b = c0581t1;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportRevenue(this.a);
    }
}
