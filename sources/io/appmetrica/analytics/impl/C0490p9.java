package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0490p9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0440n9 fromModel(C0465o9 c0465o9) {
        C0440n9 c0440n9 = new C0440n9();
        String str = c0465o9.a;
        if (str != null) {
            c0440n9.a = str.getBytes();
        }
        return c0440n9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0465o9 toModel(C0440n9 c0440n9) {
        return new C0465o9(new String(c0440n9.a));
    }
}
