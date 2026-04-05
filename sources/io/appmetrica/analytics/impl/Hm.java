package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class Hm implements ProtobufConverter {
    public final C0652vm a(Gm gm) {
        C0652vm c0652vm = new C0652vm();
        c0652vm.a = gm.a;
        return c0652vm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        C0652vm c0652vm = new C0652vm();
        c0652vm.a = ((Gm) obj).a;
        return c0652vm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new Gm(((C0652vm) obj).a);
    }

    public final Gm a(C0652vm c0652vm) {
        return new Gm(c0652vm.a);
    }
}
