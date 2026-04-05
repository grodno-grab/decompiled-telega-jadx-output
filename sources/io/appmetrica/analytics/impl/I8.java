package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public enum I8 {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);

    public final int a;

    I8(int i) {
        this.a = i;
    }

    public static I8 a(Integer num) {
        if (num != null) {
            for (I8 i8 : values()) {
                if (i8.a == num.intValue()) {
                    return i8;
                }
            }
        }
        return NONE;
    }
}
