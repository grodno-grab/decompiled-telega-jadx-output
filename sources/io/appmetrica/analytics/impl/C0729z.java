package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0729z extends Lambda implements Function1 {
    public final /* synthetic */ C0554s a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0729z(C0554s c0554s) {
        super(1);
        this.a = c0554s;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.a.i = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
