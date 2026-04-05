package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0496pf implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer fromModel(S7 s7) {
        int iOrdinal = s7.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 2;
        }
        return 3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final S7 toModel(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return S7.c;
        }
        if (iIntValue == 2) {
            return S7.e;
        }
        if (iIntValue != 3) {
            return S7.b;
        }
        return S7.d;
    }
}
