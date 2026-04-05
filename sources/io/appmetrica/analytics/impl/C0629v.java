package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0629v implements InterfaceC0654w {
    public final Context a;

    public C0629v(Context context) {
        this.a = context;
    }

    public final String a() {
        C0128b4 c0128b4L = C0128b4.l();
        Context context = this.a;
        M9 m9 = c0128b4L.t;
        if (m9 == null) {
            synchronized (c0128b4L) {
                try {
                    m9 = c0128b4L.t;
                    if (m9 == null) {
                        m9 = new M9(context);
                        c0128b4L.t = m9;
                    }
                } finally {
                }
            }
        }
        Bundle applicationMetaData = m9.d.getApplicationMetaData(m9.a);
        if (applicationMetaData != null) {
            return applicationMetaData.getString("io.appmetrica.analytics.plugin_supported_ad_revenue_sources");
        }
        return null;
    }
}
