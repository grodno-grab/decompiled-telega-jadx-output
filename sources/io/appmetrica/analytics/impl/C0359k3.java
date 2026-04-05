package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import java.math.BigDecimal;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0359k3 {
    public final Hf a;
    public final BigDecimal b;
    public final C0745zf c;
    public final C0696xg d;

    public C0359k3(ECommerceCartItem eCommerceCartItem) {
        this(new Hf(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new C0745zf(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new C0696xg(eCommerceCartItem.getReferrer()));
    }

    public final String toString() {
        return "CartItemWrapper{product=" + this.a + ", quantity=" + this.b + ", revenue=" + this.c + ", referrer=" + this.d + '}';
    }

    public C0359k3(Hf hf, BigDecimal bigDecimal, C0745zf c0745zf, C0696xg c0696xg) {
        this.a = hf;
        this.b = bigDecimal;
        this.c = c0745zf;
        this.d = c0696xg;
    }
}
