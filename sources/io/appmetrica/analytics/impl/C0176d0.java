package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0176d0 implements ProtobufConverter {
    public final W a;
    public final C0285h6 b;

    public C0176d0() {
        this(new W(new C0703xn()), new C0285h6());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final S5 fromModel(C0150c0 c0150c0) {
        S5 s5 = new S5();
        s5.a = this.a.fromModel(c0150c0.a);
        String str = c0150c0.b;
        if (str != null) {
            s5.b = str;
        }
        s5.c = this.b.a(c0150c0.c);
        return s5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0176d0(W w, C0285h6 c0285h6) {
        this.a = w;
        this.b = c0285h6;
    }

    public final C0150c0 a(S5 s5) {
        throw new UnsupportedOperationException();
    }
}
