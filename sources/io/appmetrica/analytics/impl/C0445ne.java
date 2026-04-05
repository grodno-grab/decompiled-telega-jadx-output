package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0445ne extends ECommerceEvent {
    public static final int d = 6;
    public static final int e = 7;
    public final int a;
    public final C0495pe b;
    public final InterfaceC0132b8 c;

    public C0445ne(int i, ECommerceOrder eCommerceOrder) {
        this(i, new C0495pe(eCommerceOrder), new C0470oe());
    }

    public final InterfaceC0132b8 a() {
        return this.c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return "order info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Kf
    public final List<Di> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "OrderInfoEvent{eventType=" + this.a + ", order=" + this.b + ", converter=" + this.c + '}';
    }

    public C0445ne(int i, C0495pe c0495pe, InterfaceC0132b8 interfaceC0132b8) {
        this.a = i;
        this.b = c0495pe;
        this.c = interfaceC0132b8;
    }
}
