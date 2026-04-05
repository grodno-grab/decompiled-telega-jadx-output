package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0748zi extends A4 {
    public C0748zi(C0684x4 c0684x4) {
        super(c0684x4);
    }

    @Override // io.appmetrica.analytics.impl.A4
    public final boolean a(P5 p5, C0609u4 c0609u4) {
        Bundle bundle = p5.m;
        this.a.k.a(new C0659w4(bundle != null ? (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver") : null));
        return false;
    }
}
