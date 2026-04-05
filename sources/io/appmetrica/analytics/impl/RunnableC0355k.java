package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0355k implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ C0405m b;

    public RunnableC0355k(C0405m c0405m, Activity activity) {
        this.b = c0405m;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a(this.a);
    }
}
