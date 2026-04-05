package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0318id extends SafeRunnable {
    public final /* synthetic */ C0444nd a;
    public final /* synthetic */ ModuleEvent b;

    public C0318id(C0444nd c0444nd, ModuleEvent moduleEvent) {
        this.a = c0444nd;
        this.b = moduleEvent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0444nd.a(this.a).reportEvent(this.b);
    }
}
