package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class C8 implements to {
    public final H8 a;

    public C8() {
        this(new H8());
    }

    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        String str = n8.b;
        return ((G8) this.a.a.a(n8.o)).a(str != null ? StringUtils.getUTF8Bytes(str) : new byte[0]);
    }

    public C8(H8 h8) {
        this.a = h8;
    }
}
