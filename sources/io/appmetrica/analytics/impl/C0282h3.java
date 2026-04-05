package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0282h3 extends ECommerceEvent {
    public static final int d = 4;
    public static final int e = 5;
    public final int a;
    public final C0359k3 b;
    public final InterfaceC0132b8 c;

    public C0282h3(int i, ECommerceCartItem eCommerceCartItem) {
        this(i, new C0359k3(eCommerceCartItem), new C0308i3());
    }

    public final InterfaceC0132b8 a() {
        return this.c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        int i = this.a;
        return i != 4 ? i != 5 ? "unknown cart action info" : "remove cart item info" : "add cart item info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Kf
    public final List<Di> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "CartActionInfoEvent{eventType=" + this.a + ", cartItem=" + this.b + ", converter=" + this.c + '}';
    }

    public C0282h3(int i, C0359k3 c0359k3, InterfaceC0132b8 interfaceC0132b8) {
        this.a = i;
        this.b = c0359k3;
        this.c = interfaceC0132b8;
    }
}
