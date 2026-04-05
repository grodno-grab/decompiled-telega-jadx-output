package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0250fn implements InterfaceC0579t {
    public final C0629v b;
    public final C0604u a = new C0604u();
    public final Lazy c = LazyKt.lazy(new C0224en(this));

    public C0250fn(Context context) {
        this.b = new C0629v(context);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0579t
    public final Map<String, String> a(Map<String, String> map) {
        map.putAll((Map) this.c.getValue());
        return map;
    }
}
