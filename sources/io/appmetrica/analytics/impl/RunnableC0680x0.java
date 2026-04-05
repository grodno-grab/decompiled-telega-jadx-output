package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0680x0 implements Runnable {
    public final /* synthetic */ C0705y0 a;

    public RunnableC0680x0(C0705y0 c0705y0) {
        this.a = c0705y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0128b4.l().c.a().executeDelayed(new RunnableC0631v1(this.a.a), TimeUnit.SECONDS.toMillis(5L));
    }
}
