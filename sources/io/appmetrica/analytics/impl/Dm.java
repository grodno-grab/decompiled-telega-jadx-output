package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class Dm implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0627um fromModel(Cm cm) {
        C0627um c0627um = new C0627um();
        c0627um.a = cm.a;
        return c0627um;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new Cm(((C0627um) obj).a);
    }

    public final Cm a(C0627um c0627um) {
        return new Cm(c0627um.a);
    }
}
