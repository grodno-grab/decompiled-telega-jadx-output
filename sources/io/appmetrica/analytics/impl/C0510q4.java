package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0510q4 extends AbstractC0534r4 {
    public C0510q4(C0548ri c0548ri) {
        super(c0548ri);
    }

    public final void a(EnumC0135bb enumC0135bb, List<Rg> list) {
        if (!AbstractC0664w9.h.contains(enumC0135bb)) {
            list.add(this.a.s);
        }
        if (AbstractC0664w9.b.contains(enumC0135bb)) {
            return;
        }
        list.add(this.a.c);
    }
}
