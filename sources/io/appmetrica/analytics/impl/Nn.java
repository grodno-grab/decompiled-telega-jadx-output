package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: loaded from: classes4.dex */
public final class Nn extends AbstractCallableC0697xh {
    public final int e;
    public final Bundle f;

    public Nn(C0481p0 c0481p0, Zk zk, int i, Bundle bundle) {
        super(c0481p0, zk);
        this.e = i;
        this.f = bundle;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh
    public final void a(IAppMetricaService iAppMetricaService) throws RemoteException {
        iAppMetricaService.reportData(this.e, this.f);
    }
}
