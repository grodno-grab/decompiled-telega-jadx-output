package io.appmetrica.analytics.impl;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class Ec implements F8 {
    public final InterfaceC0619ue a;
    public final Function0 b;

    public Ec(InterfaceC0619ue interfaceC0619ue, Function0 function0) {
        this.a = interfaceC0619ue;
        this.b = function0;
    }

    @Override // io.appmetrica.analytics.impl.F8
    public final boolean b() {
        return ((C0594te) this.a).b.get() >= ((long) ((Number) this.b.invoke()).intValue());
    }
}
