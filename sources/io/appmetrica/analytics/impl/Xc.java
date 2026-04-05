package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Xc extends D2 {
    public final String b;

    public Xc(String str, InterfaceC0626ul interfaceC0626ul) {
        super(interfaceC0626ul);
        this.b = str;
    }

    @Override // io.appmetrica.analytics.impl.D2
    public final String a(String str) {
        return str + '-' + this.b;
    }
}
