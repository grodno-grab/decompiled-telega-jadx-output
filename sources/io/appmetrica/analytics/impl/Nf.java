package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: classes4.dex */
public final class Nf implements to {
    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        if (!TextUtils.isEmpty(n8.b)) {
            try {
                byte[] bArrDecode = Base64.decode(n8.b, 0);
                C0447ng c0447ng = (bArrDecode == null || bArrDecode.length == 0) ? null : new C0447ng(bArrDecode);
                Vf vf = new Vf();
                String str = c0447ng.a;
                vf.a = str == null ? new byte[0] : str.getBytes();
                vf.c = c0447ng.b;
                vf.b = c0447ng.c;
                int iOrdinal = c0447ng.d.ordinal();
                int i = 1;
                if (iOrdinal != 1) {
                    i = 2;
                    if (iOrdinal != 2) {
                        i = 0;
                    }
                }
                vf.d = i;
                return MessageNano.toByteArray(vf);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }
}
