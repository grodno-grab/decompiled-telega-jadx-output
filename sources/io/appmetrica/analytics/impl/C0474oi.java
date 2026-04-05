package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0474oi {
    public final HashMap a = new HashMap();
    public final C0730z0 b;

    public C0474oi(C0730z0 c0730z0) {
        this.b = c0730z0;
    }

    public static C0474oi a() {
        return AbstractC0449ni.a;
    }

    public final C0271gi a(Context context, String str) {
        C0271gi c0271gi = (C0271gi) this.a.get(str);
        if (c0271gi == null) {
            synchronized (this.a) {
                try {
                    c0271gi = (C0271gi) this.a.get(str);
                    if (c0271gi == null) {
                        IHandlerExecutor iHandlerExecutorA = C0128b4.l().c.a();
                        this.b.getClass();
                        if (C0705y0.e == null) {
                            ((C0739z9) iHandlerExecutorA).b.post(new RunnableC0424mi(this, context));
                        }
                        c0271gi = new C0271gi(context.getApplicationContext(), str, new C0730z0());
                        this.a.put(str, c0271gi);
                        c0271gi.c(str);
                    }
                } finally {
                }
            }
        }
        return c0271gi;
    }
}
