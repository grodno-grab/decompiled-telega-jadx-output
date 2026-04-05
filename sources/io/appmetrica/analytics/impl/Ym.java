package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Ym extends AbstractC0584t4 {
    public final Ln g;

    public Ym(String str, String str2, Ln ln, so soVar, J2 j2) {
        super(0, str, str2, soVar, j2);
        this.g = ln;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0584t4
    public final void a(C0251fo c0251fo) {
        String str = (String) this.g.a((String) this.f);
        c0251fo.d.a = str == null ? new byte[0] : str.getBytes();
    }

    public final Ln h() {
        return this.g;
    }
}
