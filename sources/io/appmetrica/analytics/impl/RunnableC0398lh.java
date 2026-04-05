package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0398lh implements Runnable {
    public final Context a;
    public final P5 b;
    public final Bundle c;
    public final C0102a4 d;

    public RunnableC0398lh(Context context, P5 p5, Bundle bundle, C0102a4 c0102a4) {
        this.a = context;
        this.b = p5;
        this.c = bundle;
        this.d = c0102a4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            H3 h3A = H3.a(this.a, this.c);
            if (h3A == null) {
                return;
            }
            P3 p3A = P3.a(h3A);
            C0220ej c0220ejV = C0441na.I.v();
            c0220ejV.a(h3A.b.getAppVersion(), h3A.b.getAppBuildNumber());
            c0220ejV.a(h3A.b.getDeviceType());
            C0485p4 c0485p4 = new C0485p4(new Zl(h3A), new C0460o4(h3A.b, AbstractC0264gb.c(h3A.a.a.getAsString("PROCESS_CFG_CLIDS"))), h3A.a.b);
            this.d.a(p3A, c0485p4).a(this.b, c0485p4);
        } catch (Throwable th) {
            Qj qj = AbstractC0475oj.a;
            String str = "Exception during processing event with type: " + this.b.d + " (" + this.b.e + "): " + th.getMessage();
            qj.getClass();
            qj.a(new C0500pj(str, th));
        }
    }
}
