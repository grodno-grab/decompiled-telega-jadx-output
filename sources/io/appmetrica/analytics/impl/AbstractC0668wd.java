package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0668wd {
    public static C0689x9 a;

    public static final synchronized C0689x9 a(Context context) {
        C0689x9 c0689x9;
        c0689x9 = a;
        if (c0689x9 == null) {
            c0689x9 = new C0689x9(context, "uuid.dat");
            a = c0689x9;
        }
        return c0689x9;
    }
}
