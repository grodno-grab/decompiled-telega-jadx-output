package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0165cf {
    public final String a;
    public final JSONObject b;
    public final S7 c;

    public C0165cf(String str, JSONObject jSONObject, S7 s7) {
        this.a = str;
        this.b = jSONObject;
        this.c = s7;
    }

    public final String toString() {
        return "Candidate{trackingId='" + this.a + "', additionalParams=" + this.b + ", source=" + this.c + '}';
    }
}
