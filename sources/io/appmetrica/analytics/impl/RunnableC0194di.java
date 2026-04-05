package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0194di implements Runnable {
    public final /* synthetic */ C0271gi a;

    public RunnableC0194di(C0271gi c0271gi) {
        this.a = c0271gi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.a;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).clearAppEnvironment();
    }
}
