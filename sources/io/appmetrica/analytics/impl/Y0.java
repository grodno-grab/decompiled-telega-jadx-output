package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: loaded from: classes4.dex */
public final class Y0 implements Runnable {
    public final /* synthetic */ ECommerceEvent a;
    public final /* synthetic */ C0581t1 b;

    public Y0(C0581t1 c0581t1, ECommerceEvent eCommerceEvent) {
        this.b = c0581t1;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0581t1.a(this.b).reportECommerce(this.a);
    }
}
