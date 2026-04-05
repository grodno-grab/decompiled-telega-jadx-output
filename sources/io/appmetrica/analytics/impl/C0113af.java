package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0113af implements ProtobufConverter {
    public final C0496pf a;

    public C0113af() {
        this(new C0496pf());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0421mf fromModel(C0165cf c0165cf) {
        C0421mf c0421mf = new C0421mf();
        if (!TextUtils.isEmpty(c0165cf.a)) {
            c0421mf.a = c0165cf.a;
        }
        c0421mf.b = c0165cf.b.toString();
        c0421mf.c = this.a.fromModel(c0165cf.c).intValue();
        return c0421mf;
    }

    public C0113af(C0496pf c0496pf) {
        this.a = c0496pf;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0165cf toModel(C0421mf c0421mf) {
        JSONObject jSONObject;
        String str = c0421mf.a;
        String str2 = c0421mf.b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new C0165cf(str, jSONObject, this.a.toModel(Integer.valueOf(c0421mf.c)));
    }
}
