package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0331j1 implements Runnable {
    public final /* synthetic */ AnrListener a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0331j1(C0581t1 c0581t1, AnrListener anrListener) {
        this.b = c0581t1;
        this.a = anrListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).a(this.a);
    }
}
