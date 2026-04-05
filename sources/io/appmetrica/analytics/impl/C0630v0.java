package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0630v0 implements Ba {
    public final Handler a;
    public final IHandlerExecutor b;
    public final C0205e4 c;

    public C0630v0() {
        IHandlerExecutor iHandlerExecutorA = C0128b4.l().g().a();
        this.b = iHandlerExecutorA;
        this.a = iHandlerExecutorA.getHandler();
        this.c = new C0205e4();
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final void a(AppMetricaConfig appMetricaConfig, Ta ta) {
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final Handler b() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final S1 c() {
        return new S1();
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final C0367kb d() {
        return new C0367kb();
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final ICommonExecutor getDefaultExecutor() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final C0205e4 a() {
        return this.c;
    }
}
