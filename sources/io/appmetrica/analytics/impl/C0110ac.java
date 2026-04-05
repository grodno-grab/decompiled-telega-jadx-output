package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0110ac implements InterfaceC0257g4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0257g4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0609u4 a(Context context, C0181d5 c0181d5, P3 p3, C0485p4 c0485p4) {
        C0684x4 c0684x4;
        C0634v4 c0634v4 = new C0634v4(p3.b);
        C0709y4 c0709y4 = new C0709y4();
        synchronized (c0181d5) {
            c0684x4 = (C0684x4) c0181d5.a(c0634v4, c0485p4, c0709y4, c0181d5.b);
        }
        return new C0609u4(context, c0684x4, c0485p4);
    }
}
