package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter;

/* JADX INFO: loaded from: classes4.dex */
public interface Aa extends SimpleAdvertisingIdGetter, InterfaceC0378km {
    AdvertisingIdsHolder a();

    AdvertisingIdsHolder a(Gi gi);

    @Override // io.appmetrica.analytics.impl.InterfaceC0378km
    /* synthetic */ void a(C0249fm c0249fm);

    void b(boolean z);

    void c(boolean z);

    AdvertisingIdsHolder getIdentifiers();

    void init();
}
