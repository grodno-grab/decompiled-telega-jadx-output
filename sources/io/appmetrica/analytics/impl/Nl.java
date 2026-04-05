package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.StartupParamsCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class Nl implements A6 {
    public final /* synthetic */ StartupParamsCallback a;
    public final /* synthetic */ Ol b;

    public Nl(Ol ol, StartupParamsCallback startupParamsCallback) {
        this.b = ol;
        this.a = startupParamsCallback;
    }

    @Override // io.appmetrica.analytics.impl.A6
    public final void a(int i, Bundle bundle) {
        this.b.b(bundle, this.a);
    }
}
