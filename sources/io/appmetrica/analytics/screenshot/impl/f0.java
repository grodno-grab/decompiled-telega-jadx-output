package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements ActivityLifecycleListener {
    public final /* synthetic */ g0 a;

    public f0(g0 g0Var) {
        this.a = g0Var;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = e0.a[activityEvent.ordinal()];
        try {
            if (i == 1) {
                C0767n c0767n = this.a.e;
                if (c0767n == null || !c0767n.a) {
                    return;
                }
                this.a.d = false;
                g0 g0Var = this.a;
                g0Var.c.postDelayed(g0Var.f, 0L);
            } else if (i != 2) {
            } else {
                this.a.d = true;
            }
        } catch (Throwable unused) {
        }
    }
}
