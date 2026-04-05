package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: loaded from: classes4.dex */
public final class Oh implements Runnable {
    public final /* synthetic */ Revenue a;
    public final /* synthetic */ C0271gi b;

    public Oh(C0271gi c0271gi, Revenue revenue) {
        this.b = c0271gi;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportRevenue(this.a);
    }
}
