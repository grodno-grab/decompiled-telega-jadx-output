package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class L5 extends BaseRequestConfig.DataSource {
    public final C0249fm a;
    public final SdkEnvironmentProvider b;

    public L5(C0249fm c0249fm, SdkEnvironmentProvider sdkEnvironmentProvider, PlatformIdentifiers platformIdentifiers, Object obj) {
        super(new SdkIdentifiers(c0249fm.c(), c0249fm.a(), c0249fm.b()), sdkEnvironmentProvider, platformIdentifiers, obj);
        this.a = c0249fm;
        this.b = sdkEnvironmentProvider;
    }
}
