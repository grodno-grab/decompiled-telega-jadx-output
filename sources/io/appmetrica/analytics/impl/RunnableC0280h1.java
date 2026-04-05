package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0280h1 implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ C0581t1 b;

    public RunnableC0280h1(C0581t1 c0581t1, Activity activity) {
        this.b = c0581t1;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1 c0581t1 = this.b;
        Wk wk = c0581t1.h;
        Activity activity = this.a;
        Ia ia = c0581t1.d().a;
        if (activity != null) {
            wk.f.a(activity);
        }
        if (wk.e.a(activity, EnumC0480p.RESUMED)) {
            ia.a(activity);
        }
    }
}
