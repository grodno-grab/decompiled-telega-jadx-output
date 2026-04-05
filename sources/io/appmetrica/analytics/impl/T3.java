package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class T3 {
    public final Am a;
    public final U b;

    public T3(Am am, U u) {
        this.a = am;
        this.b = u;
    }

    public final S3 a(HashMap map) {
        AdvertisingIdsHolder advertisingIdsHolderA;
        C0249fm c0249fmE = this.a.e();
        U u = this.b;
        synchronized (u) {
            advertisingIdsHolderA = u.a(new Xd());
        }
        return new S3(S3.a(c0249fmE.d), S3.a(c0249fmE.a), S3.a(c0249fmE.b), S3.a(c0249fmE.j), S3.a(c0249fmE.i), S3.a(AbstractC0264gb.a(Fm.a(c0249fmE.k))), S3.a(AbstractC0264gb.a(map)), new IdentifiersResult(advertisingIdsHolderA.getGoogle().mAdTrackingInfo == null ? null : advertisingIdsHolderA.getGoogle().mAdTrackingInfo.advId, advertisingIdsHolderA.getGoogle().mStatus, advertisingIdsHolderA.getGoogle().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderA.getHuawei().mAdTrackingInfo == null ? null : advertisingIdsHolderA.getHuawei().mAdTrackingInfo.advId, advertisingIdsHolderA.getHuawei().mStatus, advertisingIdsHolderA.getHuawei().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderA.getYandex().mAdTrackingInfo == null ? null : advertisingIdsHolderA.getYandex().mAdTrackingInfo.advId, advertisingIdsHolderA.getYandex().mStatus, advertisingIdsHolderA.getYandex().mErrorExplanation), S3.a(AbstractC0264gb.a(c0249fmE.h)), In.a(), c0249fmE.o + ((long) c0249fmE.z.a), S3.a(c0249fmE.n.f), new Bundle());
    }
}
