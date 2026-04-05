package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0163cd {
    public final Executor a;
    public final InterfaceC0626ul b;
    public final String c;
    public final SystemTimeProvider d;

    public C0163cd(IHandlerExecutor iHandlerExecutor, AbstractC0718yd abstractC0718yd, String str, SystemTimeProvider systemTimeProvider) {
        this.a = iHandlerExecutor;
        this.b = abstractC0718yd;
        this.c = str;
        this.d = systemTimeProvider;
    }

    public static final void a(C0163cd c0163cd, List list) {
        Qj qj = AbstractC0475oj.a;
        C0214ed c0214ed = new C0214ed(c0163cd.b, c0163cd.c, c0163cd.d, list);
        qj.getClass();
        qj.a(new Ej(c0214ed));
    }

    public final void a(final ArrayList arrayList) {
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.cd$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C0163cd.a(this.f$0, arrayList);
            }
        });
    }
}
