package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueConstants;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.en, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0224en extends Lambda implements Function0 {
    public final /* synthetic */ C0250fn a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0224en(C0250fn c0250fn) {
        super(0);
        this.a = c0250fn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HashMap map = new HashMap();
        C0250fn c0250fn = this.a;
        String strA = c0250fn.a.a();
        if (strA != null) {
        }
        String strA2 = c0250fn.b.a();
        if (strA2 != null) {
            map.put(AdRevenueConstants.PLUGIN_SUPPORTED_SOURCES_KEY, strA2);
        }
        return map;
    }
}
