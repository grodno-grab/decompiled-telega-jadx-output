package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class Jk {
    public final Nk a;
    public final Map b;

    public Jk(Context context, Q4 q4) {
        q4.a();
        Nk nk = new Nk(context, q4);
        this.a = nk;
        this.b = MapsKt.toMutableMap(nk.a());
    }
}
