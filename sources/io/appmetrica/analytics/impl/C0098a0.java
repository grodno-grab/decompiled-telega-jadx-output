package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0098a0 extends SafeRunnable {
    public final /* synthetic */ C0124b0 a;
    public final /* synthetic */ Context b;

    public C0098a0(C0124b0 c0124b0, Context context) {
        this.a = c0124b0;
        this.b = context;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0124b0 c0124b0 = this.a;
        Context context = this.b;
        c0124b0.getClass();
        c0124b0.a(context, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
    }
}
