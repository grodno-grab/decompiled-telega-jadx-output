package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0739z9 implements IHandlerExecutor {
    public final Looper a;
    public final Handler b;
    public final HandlerThreadC0161cb c;

    public C0739z9(String str) {
        this(a(str));
    }

    public static HandlerThreadC0161cb a(String str) {
        HandlerThreadC0161cb handlerThreadC0161cb = new HandlerThreadC0161cb(str + "-" + ThreadFactoryC0743zd.a.incrementAndGet());
        handlerThreadC0161cb.start();
        return handlerThreadC0161cb;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.b.post(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(Runnable runnable, long j) {
        this.b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    public final Handler getHandler() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    public final Looper getLooper() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final boolean isRunning() {
        boolean z;
        HandlerThreadC0161cb handlerThreadC0161cb = this.c;
        synchronized (handlerThreadC0161cb) {
            z = handlerThreadC0161cb.a;
        }
        return z;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void remove(Runnable runnable) {
        this.b.removeCallbacks(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void removeAll() {
        this.b.removeCallbacksAndMessages(null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final void stopRunning() {
        HandlerThreadC0161cb handlerThreadC0161cb = this.c;
        synchronized (handlerThreadC0161cb) {
            handlerThreadC0161cb.a = false;
            handlerThreadC0161cb.interrupt();
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final <T> Future<T> submit(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.b.post(futureTask);
        return futureTask;
    }

    public C0739z9(HandlerThreadC0161cb handlerThreadC0161cb) {
        this(handlerThreadC0161cb, handlerThreadC0161cb.getLooper(), new Handler(handlerThreadC0161cb.getLooper()));
    }

    public C0739z9(HandlerThreadC0161cb handlerThreadC0161cb, Looper looper, Handler handler) {
        this.c = handlerThreadC0161cb;
        this.a = looper;
        this.b = handler;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(Runnable runnable, long j, TimeUnit timeUnit) {
        this.b.postDelayed(runnable, timeUnit.toMillis(j));
    }
}
