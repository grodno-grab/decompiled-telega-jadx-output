package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0239fc extends Wn {
    public final AppMetricaConfig b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0239fc(Ta ta, AppMetricaConfig appMetricaConfig) {
        super(ta);
        String str = appMetricaConfig.apiKey;
        this.b = appMetricaConfig;
    }

    public final Ua a() {
        return this.a.a().a(this.b);
    }
}
