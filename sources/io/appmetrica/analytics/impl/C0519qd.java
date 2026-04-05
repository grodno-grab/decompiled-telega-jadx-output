package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0519qd extends Lambda implements Function1 {
    public final /* synthetic */ C0238fb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0519qd(C0238fb c0238fb) {
        super(1);
        this.a = c0238fb;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Yc yc = (Yc) ((Map.Entry) obj).getValue();
        return yc.b.parse(this.a);
    }
}
