package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0199dn implements Ln {
    public final Ln a;
    public final Object b;

    public C0199dn(Ln ln, Object obj) {
        this.a = ln;
        this.b = obj;
    }

    @Override // io.appmetrica.analytics.impl.Ln
    public final Object a(Object obj) {
        return obj != this.a.a(obj) ? this.b : obj;
    }
}
