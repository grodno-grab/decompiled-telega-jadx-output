package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.Objects;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0542rc extends C0155c5 {
    public C0542rc(Context context, Q4 q4, C0460o4 c0460o4, V4 v4, C0249fm c0249fm, InterfaceC0296hh interfaceC0296hh, ICommonExecutor iCommonExecutor, int i, C0376kk c0376kk, Fb fb, InterfaceC0564s9 interfaceC0564s9) {
        super(context, q4, c0460o4, v4, c0249fm, interfaceC0296hh, iCommonExecutor, i, fb, interfaceC0564s9);
    }

    public final C0497pg a(C0493pc c0493pc) {
        C0370ke c0370ke = new C0370ke(c0493pc);
        Objects.requireNonNull(c0493pc);
        return new C0497pg(c0370ke, new C0468oc(c0493pc), c0493pc);
    }

    @Override // io.appmetrica.analytics.impl.C0155c5
    public final InterfaceC0515q9 a(InterfaceC0639v9 interfaceC0639v9, L6 l6, Qg qg, C0460o4 c0460o4, Q4 q4, We we) {
        return this.l.a(interfaceC0639v9, l6, qg, c0460o4, q4, we).a();
    }
}
