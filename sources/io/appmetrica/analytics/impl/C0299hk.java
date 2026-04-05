package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.AppMetricaService;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0299hk {
    public final String a;

    public C0299hk(String str) {
        this.a = str;
    }

    public final String toString() {
        return "ServiceDescription(packageName='" + this.a + "', serviceScheme='appmetrica', serviceClass=" + AppMetricaService.class + ')';
    }
}
