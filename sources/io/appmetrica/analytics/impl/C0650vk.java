package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleConfig;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0650vk implements ServiceModuleReporterComponentContext {
    public final C0118ak a;
    public final Zj b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0650vk(X4 x4, C0460o4 c0460o4) {
        this.a = new C0118ak(x4, null, 2, 0 == true ? 1 : 0);
        this.b = new Zj(c0460o4);
    }

    public final Zj a() {
        return this.b;
    }

    public final C0118ak b() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext
    public final ServiceComponentModuleConfig getConfig() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext
    public final ServiceComponentModuleReporter getReporter() {
        return this.a;
    }
}
