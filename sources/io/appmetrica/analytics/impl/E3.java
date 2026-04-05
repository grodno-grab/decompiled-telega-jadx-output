package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;

/* JADX INFO: loaded from: classes4.dex */
public final class E3 extends SimpleThreadSafeToggle {
    public final Ze a;

    public E3(Ze ze) {
        super(ze.e(), "[ClientApiTrackingStatusToggle]");
        this.a = ze;
    }

    public final void a(boolean z) {
        updateState(z);
        this.a.f(z);
    }
}
