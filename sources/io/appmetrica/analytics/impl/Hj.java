package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: loaded from: classes4.dex */
public final class Hj implements Qa {
    public final /* synthetic */ AdRevenue a;
    public final /* synthetic */ boolean b;

    public Hj(AdRevenue adRevenue, boolean z) {
        this.a = adRevenue;
        this.b = z;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportAdRevenue(this.a, this.b);
    }
}
