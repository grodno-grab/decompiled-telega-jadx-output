package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: classes4.dex */
public final class Xh implements Runnable {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C0271gi c;

    public Xh(C0271gi c0271gi, AdRevenue adRevenue, boolean z) {
        this.c = c0271gi;
        this.a = adRevenue;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.c;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportAdRevenue(this.a, this.b);
    }
}
