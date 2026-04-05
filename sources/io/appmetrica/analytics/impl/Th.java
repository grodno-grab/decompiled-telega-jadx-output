package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class Th implements Runnable {
    public final /* synthetic */ ReporterConfig a;
    public final /* synthetic */ C0271gi b;

    public Th(C0271gi c0271gi, ReporterConfig reporterConfig) {
        this.b = c0271gi;
        this.a = reporterConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        ReporterConfig reporterConfig = this.a;
        C0730z0 c0730z0 = c0271gi.a;
        Context context = c0271gi.d;
        c0730z0.getClass();
        C0705y0.a(context).f().a(reporterConfig);
    }
}
