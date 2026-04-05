package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class P9 extends Q9 {
    @Override // io.appmetrica.analytics.impl.Q9
    public final R9 b(FeatureInfo featureInfo) {
        return new R9(featureInfo.name, -1, (featureInfo.flags & 1) != 0);
    }
}
