package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceConfiguration;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0354jo implements InterfaceC0378km {
    public final UtilityServiceProvider a;

    public C0354jo(UtilityServiceProvider utilityServiceProvider) {
        this.a = utilityServiceProvider;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0378km
    public final void a(C0249fm c0249fm) {
        this.a.updateConfiguration(new UtilityServiceConfiguration(c0249fm.v, c0249fm.u));
    }
}
