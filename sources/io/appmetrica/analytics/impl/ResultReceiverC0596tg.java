package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class ResultReceiverC0596tg extends ResultReceiver {
    public final InterfaceC0243fg a;

    public ResultReceiverC0596tg(Handler handler, InterfaceC0243fg interfaceC0243fg) {
        super(handler);
        this.a = interfaceC0243fg;
    }

    public static void a(ResultReceiver resultReceiver, C0447ng c0447ng) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("referrer", c0447ng == null ? null : c0447ng.a());
            resultReceiver.send(1, bundle);
        }
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            C0447ng c0447ng = null;
            try {
                byte[] byteArray = bundle.getByteArray("referrer");
                if (byteArray != null && byteArray.length != 0) {
                    c0447ng = new C0447ng(byteArray);
                }
            } catch (Throwable unused) {
            }
            this.a.a(c0447ng);
        }
    }
}
