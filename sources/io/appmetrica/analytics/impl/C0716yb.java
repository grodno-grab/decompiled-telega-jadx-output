package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0716yb implements ConfigProvider {
    public final X4 a;
    public final Lazy b = LazyKt.lazy(new C0691xb(this));

    public C0716yb(X4 x4) {
        this.a = x4;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0373kh getConfig() {
        return (C0373kh) this.b.getValue();
    }
}
