package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientActivator;

/* JADX INFO: loaded from: classes4.dex */
public final class I3 implements ModuleClientActivator {
    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleClientActivator
    public final void activate(Context context) {
        C0124b0 c0124b0B = C0128b4.l().b();
        c0124b0B.c.a().executeDelayed(new C0098a0(c0124b0B, context), c0124b0B.d);
    }
}
