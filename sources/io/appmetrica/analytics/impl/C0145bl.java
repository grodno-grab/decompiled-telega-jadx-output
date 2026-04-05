package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0145bl extends ECommerceEvent {
    public final Hf a;
    public final C0169cj b;
    public final InterfaceC0132b8 c;

    public C0145bl(ECommerceProduct eCommerceProduct, ECommerceScreen eCommerceScreen) {
        this(new Hf(eCommerceProduct), new C0169cj(eCommerceScreen), new C0171cl());
    }

    public final InterfaceC0132b8 a() {
        return this.c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return "shown product card info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Kf
    public final List<Di> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductCardInfoEvent{product=" + this.a + ", screen=" + this.b + ", converter=" + this.c + '}';
    }

    public C0145bl(Hf hf, C0169cj c0169cj, InterfaceC0132b8 interfaceC0132b8) {
        this.a = hf;
        this.b = c0169cj;
        this.c = interfaceC0132b8;
    }
}
