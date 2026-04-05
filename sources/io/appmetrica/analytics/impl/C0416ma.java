package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0416ma implements InterfaceC0401lk {
    @Override // io.appmetrica.analytics.impl.InterfaceC0401lk
    public final void onCreate() {
        NetworkServiceLocator.getInstance().onCreate();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0401lk
    public final void onDestroy() {
        NetworkServiceLocator.getInstance().onDestroy();
    }
}
