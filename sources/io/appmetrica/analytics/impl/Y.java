package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class Y implements Converter {
    public final C0637v7 a;
    public final C0565sa b;

    public Y() {
        this(new C0637v7(), new C0565sa(20));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(Z z) {
        C0158c8 c0158c8 = new C0158c8();
        c0158c8.b = this.a.fromModel(z.a);
        Mn mnA = this.b.a(z.b);
        c0158c8.a = StringUtils.getUTF8Bytes((String) mnA.a);
        return new Di(c0158c8, new C0101a3(C0101a3.b(mnA)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public Y(C0637v7 c0637v7, C0565sa c0565sa) {
        this.a = c0637v7;
        this.b = c0565sa;
    }

    public final Z a(Di di) {
        throw new UnsupportedOperationException();
    }
}
