package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0333j3 implements Converter {
    public final Gf a;
    public final C0637v7 b;
    public final C0695xf c;
    public final C0269gg d;

    public C0333j3() {
        this(new Gf(), new C0637v7(), new C0695xf(), new C0269gg());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Di fromModel(C0359k3 c0359k3) {
        Di diA;
        C0209e8 c0209e8 = new C0209e8();
        Di diA2 = this.a.fromModel(c0359k3.a);
        c0209e8.a = (C0439n8) diA2.a;
        c0209e8.c = this.b.fromModel(c0359k3.b);
        Di diA3 = this.c.fromModel(c0359k3.c);
        c0209e8.d = (C0414m8) diA3.a;
        C0696xg c0696xg = c0359k3.d;
        if (c0696xg != null) {
            diA = this.d.fromModel(c0696xg);
            c0209e8.b = (C0489p8) diA.a;
        } else {
            diA = null;
        }
        return new Di(c0209e8, new C0101a3(C0101a3.b(diA2, diA3, diA)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0333j3(Gf gf, C0637v7 c0637v7, C0695xf c0695xf, C0269gg c0269gg) {
        this.a = gf;
        this.b = c0637v7;
        this.c = c0695xf;
        this.d = c0269gg;
    }

    public final C0359k3 a(Di di) {
        throw new UnsupportedOperationException();
    }
}
