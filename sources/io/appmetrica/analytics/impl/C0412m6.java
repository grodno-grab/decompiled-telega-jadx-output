package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0412m6 {
    public final C0673wi a;
    public final Fh b;

    public C0412m6(Bf bf, D8 d8, C0673wi c0673wi, AppMetricaConfig appMetricaConfig) {
        this.a = c0673wi;
        this.b = new Fh(bf, new CounterConfiguration(appMetricaConfig, CounterConfigurationReporterType.CRASH), d8, appMetricaConfig.userProfileID);
    }

    public final Fh a() {
        return this.b;
    }
}
