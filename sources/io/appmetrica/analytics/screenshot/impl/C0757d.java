package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0757d implements T {
    public final ClientContext a;
    public final U b;
    public volatile C0763j c;
    public final Lazy d = LazyKt.lazy(new C0754a(this));

    public C0757d(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
    }

    public static final Activity.ScreenCaptureCallback d(C0757d c0757d) {
        return d$$ExternalSyntheticApiModelOutline0.m(c0757d.d.getValue());
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0766m c0766m) {
        this.c = c0766m != null ? c0766m.a : null;
    }

    public final String b() {
        return "AndroidApiScreenshotCaptor";
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        if (AndroidUtils.isApiAchieved(34)) {
            this.a.getActivityLifecycleRegistry().registerListener(new C0756c(this), ActivityEvent.STARTED, ActivityEvent.STOPPED);
        }
    }
}
