package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class Wi extends Rg {
    public final C0595tf b;

    public Wi(X4 x4) {
        this(x4, C0441na.k().t());
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObjectOptJSONObject = new JSONObject(p5.getValue()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        this.b.b(C0521qf.a(jSONObjectOptJSONObject));
        return false;
    }

    public Wi(X4 x4, C0595tf c0595tf) {
        super(x4);
        this.b = c0595tf;
    }
}
