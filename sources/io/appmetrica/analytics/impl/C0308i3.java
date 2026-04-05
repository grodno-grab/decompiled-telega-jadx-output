package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0308i3 implements InterfaceC0132b8 {
    public final C0333j3 a;

    public C0308i3() {
        this(new C0333j3());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Di> fromModel(C0282h3 c0282h3) {
        C0613u8 c0613u8 = new C0613u8();
        c0613u8.e = new C0184d8();
        Di diFromModel = this.a.fromModel(c0282h3.b);
        c0613u8.e.a = (C0209e8) diFromModel.a;
        c0613u8.a = c0282h3.a;
        return Collections.singletonList(new Di(c0613u8, new C0101a3(C0101a3.b(diFromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0308i3(C0333j3 c0333j3) {
        this.a = c0333j3;
    }

    public final C0282h3 a(List<Di> list) {
        throw new UnsupportedOperationException();
    }
}
