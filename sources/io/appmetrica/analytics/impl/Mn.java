package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Mn implements InterfaceC0127b3 {
    public final Object a;
    public final InterfaceC0127b3 b;

    public Mn(Object obj, InterfaceC0127b3 interfaceC0127b3) {
        this.a = obj;
        this.b = interfaceC0127b3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0127b3
    public final int getBytesTruncated() {
        return this.b.getBytesTruncated();
    }

    public final String toString() {
        return "TrimmingResult{value=" + this.a + ", metaInfo=" + this.b + '}';
    }
}
