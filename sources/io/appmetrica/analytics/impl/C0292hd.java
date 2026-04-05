package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0292hd extends SafeRunnable {
    public final /* synthetic */ C0444nd a;
    public final /* synthetic */ AdRevenue b;
    public final /* synthetic */ boolean c;

    public C0292hd(C0444nd c0444nd, AdRevenue adRevenue, boolean z) {
        this.a = c0444nd;
        this.b = adRevenue;
        this.c = z;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0444nd.a(this.a).reportAdRevenue(this.b, this.c);
    }
}
