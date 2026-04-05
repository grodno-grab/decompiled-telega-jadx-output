package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.el, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0222el implements InterfaceC0132b8 {
    public final Gf a;
    public final C0269gg b;

    public C0222el() {
        this(new Gf(), new C0269gg());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Di> fromModel(C0197dl c0197dl) {
        Di diFromModel;
        C0613u8 c0613u8 = new C0613u8();
        c0613u8.a = 3;
        c0613u8.d = new C0563s8();
        Di diFromModel2 = this.a.fromModel(c0197dl.a);
        c0613u8.d.a = (C0439n8) diFromModel2.a;
        C0696xg c0696xg = c0197dl.b;
        if (c0696xg != null) {
            diFromModel = this.b.fromModel(c0696xg);
            c0613u8.d.b = (C0489p8) diFromModel.a;
        } else {
            diFromModel = null;
        }
        return Collections.singletonList(new Di(c0613u8, new C0101a3(C0101a3.b(diFromModel2, diFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0222el(Gf gf, C0269gg c0269gg) {
        this.a = gf;
        this.b = c0269gg;
    }

    public final C0197dl a(List<Di> list) {
        throw new UnsupportedOperationException();
    }
}
