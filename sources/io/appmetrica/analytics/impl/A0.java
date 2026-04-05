package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class A0 implements InterfaceC0667wc {
    public final /* synthetic */ C0 a;
    public final /* synthetic */ AppMetricaConfig b;
    public final /* synthetic */ PublicLogger c;

    public A0(C0 c0, AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.a = c0;
        this.b = appMetricaConfig;
        this.c = publicLogger;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0667wc
    public final C0291hc a() {
        C0 c0 = this.a;
        C0348ji c0348ji = c0.g;
        AppMetricaConfig appMetricaConfig = this.b;
        PublicLogger publicLogger = this.c;
        D7 d7 = c0.i;
        return c0348ji.a(appMetricaConfig, publicLogger, new C0381l0(d7.j, d7.h));
    }
}
