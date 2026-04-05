package io.appmetrica.analytics.screenshot.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0756c implements ActivityLifecycleListener {
    public final /* synthetic */ C0757d a;

    public C0756c(C0757d c0757d) {
        this.a = c0757d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    @SuppressLint({"MissingPermission", "NewApi"})
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = AbstractC0755b.a[activityEvent.ordinal()];
        try {
            if (i == 1) {
                C0763j c0763j = this.a.c;
                if (c0763j == null || !c0763j.a) {
                } else {
                    activity.registerScreenCaptureCallback(this.a.a.getContext().getMainExecutor(), C0757d.d(this.a));
                }
            } else if (i != 2) {
            } else {
                activity.unregisterScreenCaptureCallback(C0757d.d(this.a));
            }
        } catch (Throwable unused) {
        }
    }
}
