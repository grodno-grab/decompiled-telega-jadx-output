package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Cg implements O7 {
    public final Y4 a;

    public Cg(Y4 y4) {
        this.a = y4;
    }

    @Override // io.appmetrica.analytics.impl.O7
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Bg a(Context context, Q4 q4, C0485p4 c0485p4) {
        return new Bg(context, q4, c0485p4, this.a, new R4(), Hl.a());
    }

    public final Y4 a() {
        return this.a;
    }
}
