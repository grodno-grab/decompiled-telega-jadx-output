package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class Qh implements Provider {
    public final /* synthetic */ C0730z0 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ReporterConfig c;

    public Qh(C0730z0 c0730z0, Context context, ReporterConfig reporterConfig) {
        this.a = c0730z0;
        this.b = context;
        this.c = reporterConfig;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        C0730z0 c0730z0 = this.a;
        Context context = this.b;
        ReporterConfig reporterConfig = this.c;
        c0730z0.getClass();
        return C0705y0.a(context).f().c(reporterConfig);
    }
}
