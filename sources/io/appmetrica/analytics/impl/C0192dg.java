package io.appmetrica.analytics.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0192dg extends Lambda implements Function0 {
    public final /* synthetic */ C0217eg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0192dg(C0217eg c0217eg) {
        super(0);
        this.a = c0217eg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new C0166cg(this.a);
    }
}
