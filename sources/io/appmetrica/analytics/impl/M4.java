package io.appmetrica.analytics.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class M4 extends Lambda implements Function0 {
    public final /* synthetic */ Qg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4(Qg qg) {
        super(0);
        this.a = qg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(((C0373kh) this.a.a()).i);
    }
}
