package io.appmetrica.analytics.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class Zd implements so {
    public final String a;

    public Zd(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final qo a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new qo(this, true, "");
        }
        return new qo(this, false, this.a + " is empty.");
    }
}
