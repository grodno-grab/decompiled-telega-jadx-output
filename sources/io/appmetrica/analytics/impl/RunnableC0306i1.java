package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0306i1 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ StartupParamsCallback b;
    public final /* synthetic */ List c;
    public final /* synthetic */ C0581t1 d;

    public RunnableC0306i1(C0581t1 c0581t1, Context context, StartupParamsCallback startupParamsCallback, List list) {
        this.d = c0581t1;
        this.a = context;
        this.b = startupParamsCallback;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0730z0 c0730z0 = this.d.a;
        Context applicationContext = this.a.getApplicationContext();
        c0730z0.getClass();
        C0705y0 c0705y0A = C0705y0.a(applicationContext);
        c0705y0A.f().a(this.b, this.c);
    }
}
