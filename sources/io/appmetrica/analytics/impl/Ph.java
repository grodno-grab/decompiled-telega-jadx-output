package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: classes4.dex */
public final class Ph implements Runnable {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ C0271gi b;

    public Ph(C0271gi c0271gi, AdRevenue adRevenue) {
        this.b = c0271gi;
        this.a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportAdRevenue(this.a);
    }
}
