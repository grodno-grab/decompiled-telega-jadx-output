package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0274gl implements InterfaceC0132b8 {
    public final Yi a;

    public C0274gl() {
        this(new Yi());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Di> fromModel(C0248fl c0248fl) {
        C0613u8 c0613u8 = new C0613u8();
        c0613u8.a = 1;
        c0613u8.b = new C0588t8();
        Di diFromModel = this.a.fromModel(c0248fl.a);
        c0613u8.b.a = (C0514q8) diFromModel.a;
        C0101a3 c0101a3 = new C0101a3(C0101a3.b(diFromModel));
        diFromModel.b.getBytesTruncated();
        return Collections.singletonList(new Di(c0613u8, c0101a3));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0274gl(Yi yi) {
        this.a = yi;
    }

    public final C0248fl a(List<Di> list) {
        throw new UnsupportedOperationException();
    }
}
