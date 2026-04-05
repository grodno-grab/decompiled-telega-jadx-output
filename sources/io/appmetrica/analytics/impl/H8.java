package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class H8 {
    public final Dc a;
    public final Dc b;

    public H8() {
        this(new V7(), new L9(), new C0123b());
    }

    public H8(V7 v7, L9 l9, C0123b c0123b) {
        Dc dc = new Dc(v7);
        this.a = dc;
        dc.a(I8.NONE, v7);
        dc.a(I8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, l9);
        dc.a(I8.AES_VALUE_ENCRYPTION, c0123b);
        this.b = new Dc(v7);
    }
}
