package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0775w implements InterfaceC0762i {
    public final ClientContext a;
    public final U b;

    public C0775w(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
    }

    @Override // io.appmetrica.analytics.screenshot.impl.InterfaceC0762i
    public final List<T> a() {
        return CollectionsKt.listOf((Object[]) new T[]{new C0757d(this.a, this.b), new C0774v(this.a, this.b), new g0(this.a, this.b)});
    }
}
