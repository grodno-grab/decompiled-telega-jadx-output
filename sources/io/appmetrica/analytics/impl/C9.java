package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: classes4.dex */
public final class C9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0528qm fromModel(B9 b9) {
        C0528qm c0528qm = new C0528qm();
        if (b9 != null) {
            c0528qm.a = b9.a;
        }
        return c0528qm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new B9(((C0528qm) obj).a);
    }

    public final B9 a(C0528qm c0528qm) {
        return new B9(c0528qm.a);
    }
}
