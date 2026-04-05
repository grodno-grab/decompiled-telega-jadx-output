package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Vm extends Ci {
    public Vm(Context context, String str) {
        super(context, str, "string");
    }

    @Override // io.appmetrica.analytics.impl.Ci
    public final Object a(int i) {
        return this.a.getString(i);
    }

    public final String b(int i) {
        return this.a.getString(i);
    }
}
