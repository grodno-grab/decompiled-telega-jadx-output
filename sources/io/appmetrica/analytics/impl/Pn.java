package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;

/* JADX INFO: loaded from: classes4.dex */
public final class Pn implements to {
    public final H8 a;

    public Pn() {
        this(new H8());
    }

    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        byte[] bArrDecompressBase64GzipAsBytes = new byte[0];
        try {
            bArrDecompressBase64GzipAsBytes = Base64Utils.decompressBase64GzipAsBytes(n8.b);
        } catch (Throwable unused) {
        }
        byte[] bArrA = ((G8) this.a.a.a(n8.o)).a(bArrDecompressBase64GzipAsBytes);
        return bArrA == null ? new byte[0] : bArrA;
    }

    public Pn(H8 h8) {
        this.a = h8;
    }

    public final H8 a() {
        return this.a;
    }
}
