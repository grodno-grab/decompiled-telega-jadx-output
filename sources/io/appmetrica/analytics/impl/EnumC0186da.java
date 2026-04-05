package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0186da {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);

    public final int a;

    EnumC0186da(int i) {
        this.a = i;
    }

    public static EnumC0186da a(Integer num) {
        if (num != null) {
            for (EnumC0186da enumC0186da : values()) {
                if (enumC0186da.a == num.intValue()) {
                    return enumC0186da;
                }
            }
        }
        return UNKNOWN;
    }
}
