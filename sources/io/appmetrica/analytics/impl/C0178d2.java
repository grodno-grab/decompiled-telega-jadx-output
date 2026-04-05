package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0178d2 {
    public final C0265gc a;
    public final ICommonExecutor b;
    public final long c;
    public boolean d = true;
    public final Runnable e = new Runnable() { // from class: io.appmetrica.analytics.impl.d2$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            C0178d2.a(this.f$0);
        }
    };

    public C0178d2(C0265gc c0265gc, IHandlerExecutor iHandlerExecutor, long j) {
        this.a = c0265gc;
        this.b = iHandlerExecutor;
        this.c = j;
    }

    public static final void a(C0178d2 c0178d2) {
        C0291hc c0291hc = c0178d2.a.a;
        C0673wi c0673wi = c0291hc.h;
        c0673wi.c.a(c0291hc.b.a);
    }
}
