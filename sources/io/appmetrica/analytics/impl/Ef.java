package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.app.Application;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;

/* JADX INFO: loaded from: classes4.dex */
@DoNotInline
@TargetApi(28)
public final class Ef implements Cf {
    @Override // io.appmetrica.analytics.impl.Cf
    public String a() {
        return Application.getProcessName();
    }
}
