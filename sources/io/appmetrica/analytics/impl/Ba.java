package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: loaded from: classes4.dex */
public interface Ba {
    C0205e4 a();

    void a(AppMetricaConfig appMetricaConfig, Ta ta);

    Handler b();

    S1 c();

    C0367kb d();

    ICommonExecutor getDefaultExecutor();
}
