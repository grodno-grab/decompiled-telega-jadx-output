package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.on, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0479on {
    public final InterfaceC0529qn a;
    public final InterfaceC0529qn b;

    public C0479on(Context context) {
        if (new SafePackageManager().hasSystemFeature(context, "android.hardware.telephony")) {
            this.a = new L2(new C0452nl(context));
            this.b = new L2(new Lc(context));
        } else {
            this.a = new Y7();
            this.b = new Y7();
        }
    }
}
