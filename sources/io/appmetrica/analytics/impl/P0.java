package io.appmetrica.analytics.impl;

import android.location.Location;

/* JADX INFO: loaded from: classes4.dex */
public final class P0 implements Runnable {
    public final /* synthetic */ Location a;
    public final /* synthetic */ C0581t1 b;

    public P0(C0581t1 c0581t1, Location location) {
        this.b = c0581t1;
        this.a = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0730z0 c0730z0 = this.b.a;
        Location location = this.a;
        c0730z0.getClass();
        C0705y0.c().a(location);
    }
}
