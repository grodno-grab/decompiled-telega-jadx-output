package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes4.dex */
public final class Lf implements to, InterfaceC0713y8 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0713y8
    public final int a(I8 i8) {
        return 2;
    }

    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        return TextUtils.isEmpty(n8.b) ? new byte[0] : Base64.decode(n8.b, 0);
    }
}
