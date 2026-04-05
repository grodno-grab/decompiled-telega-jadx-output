package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0129b5 {
    public final Context a;
    public final Q4 b;
    public final C0725yk c = C0441na.k().B();

    public C0129b5(Context context, Q4 q4) {
        this.a = context;
        this.b = q4;
    }

    public final We a() {
        return new We(this.c.b(this.a, this.b));
    }
}
