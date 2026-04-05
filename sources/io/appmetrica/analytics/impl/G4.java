package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: loaded from: classes4.dex */
public abstract class G4 extends AbstractC0461o5 {
    public G4(BaseRequestConfig.ComponentLoader<Object, Object, L5> componentLoader, C0249fm c0249fm, BaseRequestConfig.BaseRequestArguments<C0460o4, Object> baseRequestArguments) {
        super(componentLoader, c0249fm, baseRequestArguments);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0461o5
    public final void a(Object obj) {
        C0460o4 c0460o4 = (C0460o4) obj;
        synchronized (this) {
            super.a((Object) c0460o4);
        }
    }

    public final synchronized void a(C0460o4 c0460o4) {
        super.a((Object) c0460o4);
    }
}
