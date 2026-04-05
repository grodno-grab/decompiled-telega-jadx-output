package io.appmetrica.analytics.impl;

import android.util.Base64;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0153c3 implements to {
    public final H8 a;

    public C0153c3() {
        this(new H8());
    }

    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        byte[] bArrDecode = new byte[0];
        String str = n8.b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        H8 h8 = this.a;
        return ((G8) h8.a.a(n8.o)).a(bArrDecode);
    }

    public C0153c3(H8 h8) {
        this.a = h8;
    }
}
