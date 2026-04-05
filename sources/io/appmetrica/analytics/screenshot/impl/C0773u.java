package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import android.provider.MediaStore;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0773u implements ActivityLifecycleListener {
    public final /* synthetic */ C0774v a;

    public C0773u(C0774v c0774v) {
        this.a = c0774v;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = AbstractC0772t.a[activityEvent.ordinal()];
        try {
            if (i == 1) {
                C0764k c0764k = this.a.c;
                if (c0764k == null || !c0764k.a) {
                } else {
                    this.a.a.getContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.a.d);
                }
            } else if (i != 2) {
            } else {
                this.a.a.getContext().getContentResolver().unregisterContentObserver(this.a.d);
            }
        } catch (Throwable unused) {
        }
    }
}
