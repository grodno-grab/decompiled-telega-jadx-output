package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.idsync.impl.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0096g implements ActivationBarrierCallback {
    public final /* synthetic */ h a;

    public C0096g(h hVar) {
        this.a = hVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        C0095f c0095f = this.a.g;
        if (c0095f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("syncRunnable");
            c0095f = null;
        }
        c0095f.run();
    }
}
