package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0171cl implements InterfaceC0132b8 {
    public final Yi a;
    public final Gf b;

    public C0171cl() {
        this(new Yi(), new Gf());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Di> fromModel(C0145bl c0145bl) {
        C0613u8 c0613u8 = new C0613u8();
        c0613u8.a = 2;
        c0613u8.c = new C0538r8();
        Di diFromModel = this.a.fromModel(c0145bl.b);
        c0613u8.c.b = (C0514q8) diFromModel.a;
        Di diFromModel2 = this.b.fromModel(c0145bl.a);
        c0613u8.c.a = (C0439n8) diFromModel2.a;
        return Collections.singletonList(new Di(c0613u8, new C0101a3(C0101a3.b(diFromModel, diFromModel2))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0171cl(Yi yi, Gf gf) {
        this.a = yi;
        this.b = gf;
    }

    public final C0145bl a(List<Di> list) {
        throw new UnsupportedOperationException();
    }
}
