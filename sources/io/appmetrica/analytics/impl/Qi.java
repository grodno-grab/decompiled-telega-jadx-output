package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Qi implements InterfaceC0589t9 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0589t9
    public final Integer a(N8 n8) {
        EnumC0135bb enumC0135bb = n8.h;
        if (enumC0135bb != null) {
            return (Integer) Pf.c.get(enumC0135bb);
        }
        Map map = Pf.a;
        return null;
    }
}
