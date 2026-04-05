package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0774v implements T {
    public final ClientContext a;
    public final U b;
    public volatile C0764k c;
    public final Z d;

    public C0774v(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
        this.d = new Z(clientContext, new C0771s(this));
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0766m c0766m) {
        this.c = c0766m != null ? c0766m.c : null;
        this.d.c = this.c;
    }

    public final String b() {
        return "ContentObserverScreenshotCaptor";
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        this.a.getActivityLifecycleRegistry().registerListener(new C0773u(this), ActivityEvent.RESUMED, ActivityEvent.PAUSED);
    }
}
