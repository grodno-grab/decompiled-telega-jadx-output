package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0545rf implements ProtobufConverter {
    public final C0496pf a = new C0496pf();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0396lf fromModel(C0521qf c0521qf) {
        C0396lf c0396lf = new C0396lf();
        if (!TextUtils.isEmpty(c0521qf.a)) {
            c0396lf.a = c0521qf.a;
        }
        c0396lf.b = c0521qf.b.toString();
        c0396lf.c = c0521qf.c;
        c0396lf.d = c0521qf.d;
        c0396lf.e = this.a.fromModel(c0521qf.e).intValue();
        return c0396lf;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0521qf toModel(C0396lf c0396lf) {
        JSONObject jSONObject;
        String str = c0396lf.a;
        String str2 = c0396lf.b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new C0521qf(str, jSONObject, c0396lf.c, c0396lf.d, this.a.toModel(Integer.valueOf(c0396lf.e)));
    }
}
