package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0248fl extends ECommerceEvent {
    public final C0169cj a;
    public final InterfaceC0132b8 b;

    public C0248fl(ECommerceScreen eCommerceScreen) {
        this(new C0169cj(eCommerceScreen), new C0274gl());
    }

    public final InterfaceC0132b8 a() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return "shown screen info";
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Kf
    public final List<Di> toProto() {
        return (List) this.b.fromModel(this);
    }

    public final String toString() {
        return "ShownScreenInfoEvent{screen=" + this.a + ", converter=" + this.b + '}';
    }

    public C0248fl(C0169cj c0169cj, InterfaceC0132b8 interfaceC0132b8) {
        this.a = c0169cj;
        this.b = interfaceC0132b8;
    }
}
