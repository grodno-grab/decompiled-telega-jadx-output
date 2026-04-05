package io.appmetrica.analytics.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class Zf extends Lambda implements Function0 {
    public final /* synthetic */ C0217eg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zf(C0217eg c0217eg) {
        super(0);
        this.a = c0217eg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new Yf(this.a);
    }
}
