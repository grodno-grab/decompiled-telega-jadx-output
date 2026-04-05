package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: loaded from: classes4.dex */
public final class Ei extends AbstractCallableC0697xh {
    public final Bf e;

    public Ei(C0481p0 c0481p0, Zk zk, Bf bf) {
        super(c0481p0, zk);
        this.e = bf;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0697xh
    public final void a(IAppMetricaService iAppMetricaService) throws RemoteException {
        Bundle bundle = new Bundle();
        Bf bf = this.e;
        synchronized (bf) {
            bundle.putParcelable("PROCESS_CFG_OBJ", bf);
        }
        iAppMetricaService.resumeUserSession(bundle);
    }
}
