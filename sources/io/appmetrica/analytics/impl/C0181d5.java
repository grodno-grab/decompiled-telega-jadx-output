package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0181d5 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Context c;

    public C0181d5(Context context) {
        this.c = context.getApplicationContext();
    }

    public final Ga a(Q4 q4, C0485p4 c0485p4, O7 o7, HashMap map) {
        Ga ga = (Ga) map.get(q4.toString());
        if (ga != null) {
            ga.a(c0485p4);
            return ga;
        }
        Ga gaA = o7.a(this.c, q4, c0485p4);
        map.put(q4.toString(), gaA);
        return gaA;
    }
}
