package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceReferrer;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0696xg {
    public final String a;
    public final String b;
    public final C0169cj c;

    public C0696xg(ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new C0169cj(eCommerceReferrer.getScreen()));
    }

    public final String toString() {
        return "ReferrerWrapper{type='" + this.a + "', identifier='" + this.b + "', screen=" + this.c + '}';
    }

    public C0696xg(String str, String str2, C0169cj c0169cj) {
        this.a = str;
        this.b = str2;
        this.c = c0169cj;
    }
}
