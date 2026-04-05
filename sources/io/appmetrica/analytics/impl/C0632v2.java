package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0632v2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final V1 fromModel(C0682x2 c0682x2) {
        V1 v1 = new V1();
        EnumC0657w2 enumC0657w2 = c0682x2.a;
        if (enumC0657w2 != null) {
            int iOrdinal = enumC0657w2.ordinal();
            if (iOrdinal == 0) {
                v1.a = 6;
            } else if (iOrdinal == 1) {
                v1.a = 1;
            } else if (iOrdinal == 2) {
                v1.a = 2;
            } else if (iOrdinal == 3) {
                v1.a = 3;
            } else if (iOrdinal == 4) {
                v1.a = 4;
            } else if (iOrdinal != 5) {
                v1.a = 0;
            } else {
                v1.a = 5;
            }
        }
        Boolean bool = c0682x2.b;
        if (bool != null) {
            if (bool.booleanValue()) {
                v1.b = 1;
            } else {
                v1.b = 0;
            }
        }
        return v1;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0682x2 toModel(V1 v1) {
        EnumC0657w2 enumC0657w2;
        Boolean bool = null;
        switch (v1.a) {
            case 1:
                enumC0657w2 = EnumC0657w2.ACTIVE;
                break;
            case 2:
                enumC0657w2 = EnumC0657w2.WORKING_SET;
                break;
            case 3:
                enumC0657w2 = EnumC0657w2.FREQUENT;
                break;
            case 4:
                enumC0657w2 = EnumC0657w2.RARE;
                break;
            case 5:
                enumC0657w2 = EnumC0657w2.RESTRICTED;
                break;
            case 6:
                enumC0657w2 = EnumC0657w2.EXEMPTED;
                break;
            default:
                enumC0657w2 = null;
                break;
        }
        int i = v1.b;
        if (i == 0) {
            bool = Boolean.FALSE;
        } else if (i == 1) {
            bool = Boolean.TRUE;
        }
        return new C0682x2(enumC0657w2, bool);
    }
}
