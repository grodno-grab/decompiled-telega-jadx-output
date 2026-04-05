package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0422mg {
    b(CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE),
    c("gpl"),
    d("hms-content-provider");

    public final String a;

    EnumC0422mg(String str) {
        this.a = str;
    }
}
