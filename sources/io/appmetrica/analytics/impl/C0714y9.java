package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0714y9 implements ExecutorProvider {
    public final C0376kk a;
    public final IHandlerExecutor b;

    public C0714y9() {
        C0376kk c0376kkW = C0441na.k().w();
        this.a = c0376kkW;
        this.b = c0376kkW.b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getDefaultExecutor() {
        return this.a.a();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final InterruptionSafeThread getInterruptionThread(String str, String str2, Runnable runnable) {
        return new InterruptionSafeThread(runnable, (str + '-' + str2) + "-" + ThreadFactoryC0743zd.a.incrementAndGet());
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getModuleExecutor() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final Executor getReportRunnableExecutor() {
        return this.a.d();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getSupportIOExecutor() {
        C0376kk c0376kk = this.a;
        if (c0376kk.f == null) {
            synchronized (c0376kk) {
                try {
                    if (c0376kk.f == null) {
                        c0376kk.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-SIO");
                        c0376kk.f = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return c0376kk.f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final Executor getUiExecutor() {
        C0376kk c0376kk = this.a;
        if (c0376kk.h == null) {
            synchronized (c0376kk) {
                try {
                    if (c0376kk.h == null) {
                        c0376kk.a.getClass();
                        c0376kk.h = new ExecutorC0324ik(new Handler(Looper.getMainLooper()));
                    }
                } finally {
                }
            }
        }
        return c0376kk.h;
    }
}
