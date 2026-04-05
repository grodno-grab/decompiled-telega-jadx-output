package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class Yf implements Wf {
    public final /* synthetic */ C0217eg a;

    public Yf(C0217eg c0217eg) {
        this.a = c0217eg;
    }

    @Override // io.appmetrica.analytics.impl.Wf
    public final void a() {
        C0217eg c0217eg = this.a;
        C0740za c0740za = c0217eg.b;
        Xf xf = new Xf(c0217eg);
        c0740za.getClass();
        try {
            FutureTask futureTask = new FutureTask(new CallableC0715ya(c0740za));
            C0441na.I.d.a.getClass();
            new InterruptionSafeThread(futureTask, "IAA-SHMSR-" + ThreadFactoryC0743zd.a.incrementAndGet()).start();
            C0447ng c0447ng = (C0447ng) futureTask.get(5L, TimeUnit.SECONDS);
            lo.a(c0740za.b);
            C0217eg.a(c0217eg, c0447ng, C0217eg.a(c0217eg));
        } catch (Throwable th) {
            try {
                xf.a(th);
            } finally {
                lo.a(c0740za.b);
            }
        }
    }
}
