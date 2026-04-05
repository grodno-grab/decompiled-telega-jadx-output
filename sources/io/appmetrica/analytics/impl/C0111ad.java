package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0111ad implements ModuleServiceLifecycleController {
    public final J1 a;

    public C0111ad(J1 j1) {
        this.a = j1;
    }

    public static final void a(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onFirstClientConnected();
    }

    public static final void b(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onAllClientsDisconnected();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController
    public final void registerObserver(final ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        this.a.b(new I1() { // from class: io.appmetrica.analytics.impl.ad$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.impl.I1
            public final void a(Intent intent) {
                C0111ad.a(moduleServiceLifecycleObserver, intent);
            }
        });
        this.a.a(new I1() { // from class: io.appmetrica.analytics.impl.ad$$ExternalSyntheticLambda1
            @Override // io.appmetrica.analytics.impl.I1
            public final void a(Intent intent) {
                C0111ad.b(moduleServiceLifecycleObserver, intent);
            }
        });
    }
}
