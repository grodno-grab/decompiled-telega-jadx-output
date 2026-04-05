package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class uo implements to {
    public final C8 a;

    public uo() {
        this(new C8());
    }

    @Override // io.appmetrica.analytics.impl.to
    public final byte[] a(N8 n8, C0373kh c0373kh) {
        if (!((X4) c0373kh.l).B() && !TextUtils.isEmpty(n8.b)) {
            try {
                JSONObject jSONObject = new JSONObject(n8.b);
                jSONObject.remove("preloadInfo");
                n8.b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.a.a(n8, c0373kh);
    }

    public uo(C8 c8) {
        this.a = c8;
    }
}
