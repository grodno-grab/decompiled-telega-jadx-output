package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0124b0 {
    public final C0730z0 a;
    public final Wk b;
    public final R3 c;
    public final long d = TimeUnit.SECONDS.toMillis(10);

    public C0124b0(C0730z0 c0730z0, Wk wk, R3 r3) {
        this.a = c0730z0;
        this.b = wk;
        this.c = r3;
    }

    public final synchronized void a(final Context context, final AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        this.a.getClass();
        if (C0730z0.a()) {
            return;
        }
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Session autotracking enabled", new Object[0]);
        this.b.a();
        this.a.getClass();
        C0705y0 c0705y0A = C0705y0.a(context);
        c0705y0A.d.a(null, c0705y0A);
        IHandlerExecutor iHandlerExecutorA = this.c.a();
        ((C0739z9) iHandlerExecutorA).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.b0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C0124b0.a(this.f$0, context, appMetricaLibraryAdapterConfig);
            }
        });
        this.a.getClass();
        C0730z0.b();
    }

    public static final void a(C0124b0 c0124b0, Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        c0124b0.a.getClass();
        C0705y0 c0705y0A = C0705y0.a(context);
        c0705y0A.f().a(appMetricaLibraryAdapterConfig);
        C0128b4.l().c.a().execute(new RunnableC0656w1(c0705y0A.a));
    }
}
