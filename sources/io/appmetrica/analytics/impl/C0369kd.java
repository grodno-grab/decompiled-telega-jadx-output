package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0369kd extends SafeRunnable {
    public final /* synthetic */ C0444nd a;
    public final /* synthetic */ boolean b;

    public C0369kd(C0444nd c0444nd, boolean z) {
        this.a = c0444nd;
        this.b = z;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0444nd.a(this.a).a(this.b, false);
    }
}
