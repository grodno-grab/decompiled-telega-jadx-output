package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0375kj {
    public final String a;
    public final Context b;
    public final CounterConfigurationReporterType c;
    public final C0450nj d;

    public C0375kj(String str, Context context, CounterConfigurationReporterType counterConfigurationReporterType, C0450nj c0450nj) {
        this.a = str;
        this.b = context;
        int i = AbstractC0349jj.a[counterConfigurationReporterType.ordinal()];
        if (i == 1) {
            this.c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MAIN;
        } else if (i != 2) {
            this.c = null;
        } else {
            this.c = CounterConfigurationReporterType.SELF_DIAGNOSTIC_MANUAL;
        }
        this.d = c0450nj;
    }
}
