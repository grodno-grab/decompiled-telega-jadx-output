package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class T extends Lambda implements Function0 {
    public final /* synthetic */ U a;
    public final /* synthetic */ Gi b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(U u, Gi gi) {
        super(0);
        this.a = u;
        this.b = gi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        U u = this.a;
        N n = u.h;
        Context context = u.a;
        Gi gi = this.b;
        n.getClass();
        return N.a(new M(n, context, gi));
    }
}
