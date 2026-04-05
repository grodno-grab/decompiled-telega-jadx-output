package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: loaded from: classes4.dex */
public final class Rh implements Runnable {
    public final /* synthetic */ ECommerceEvent a;
    public final /* synthetic */ C0271gi b;

    public Rh(C0271gi c0271gi, ECommerceEvent eCommerceEvent) {
        this.b = c0271gi;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportECommerce(this.a);
    }
}
