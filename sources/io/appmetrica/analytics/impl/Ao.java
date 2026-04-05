package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class Ao {
    public final Context a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final wo c;
    public final wo d;

    public Ao(Context context) {
        this.a = context;
        C0134ba c0134ba = new C0134ba(context, "appmetrica_vital.dat");
        this.c = new wo(C0441na.k().y(), c0134ba);
        this.d = new wo(new Ze(C0441na.k().B().e(context)), c0134ba);
    }

    public final wo a() {
        return this.c;
    }

    public final wo b() {
        return this.d;
    }
}
