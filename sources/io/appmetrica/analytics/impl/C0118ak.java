package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleCounterReport;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0118ak implements ServiceComponentModuleReporter {
    public final X4 a;
    public final C0600tk b;

    public C0118ak(X4 x4, C0600tk c0600tk) {
        this.a = x4;
        this.b = c0600tk;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter
    public final void handleReport(ServiceModuleCounterReport serviceModuleCounterReport) {
        this.b.getClass();
        this.a.a(C0600tk.a(serviceModuleCounterReport));
    }

    public /* synthetic */ C0118ak(X4 x4, C0600tk c0600tk, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(x4, (i & 2) != 0 ? new C0600tk() : c0600tk);
    }
}
