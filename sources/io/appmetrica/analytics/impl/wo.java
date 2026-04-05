package io.appmetrica.analytics.impl;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class wo {
    public final yo a;

    public wo(Ze ze, C0134ba c0134ba) {
        this.a = new yo(ze, c0134ba, new zo() { // from class: io.appmetrica.analytics.impl.wo$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.impl.zo
            public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
                return wo.a(jSONObject, jSONObject2);
            }
        });
    }

    public static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("device_id", JsonUtils.optStringOrNullable(jSONObject2, "device_id", JsonUtils.optStringOrNull(jSONObject, "device_id")));
        jSONObject3.put("device_id_hash", JsonUtils.optStringOrNullable(jSONObject2, "device_id_hash", JsonUtils.optStringOrNull(jSONObject, "device_id_hash")));
        jSONObject3.put("referrer", JsonUtils.optStringOrNullable(jSONObject2, "referrer", JsonUtils.optStringOrNull(jSONObject, "referrer")));
        jSONObject3.put("referrer_checked", JsonUtils.optBooleanOrNullable(jSONObject2, "referrer_checked", JsonUtils.optBooleanOrNullable(jSONObject, "referrer_checked", Boolean.FALSE)));
        jSONObject3.put("last_migration_api_level", AbstractC0264gb.a(jSONObject2, "last_migration_api_level", AbstractC0264gb.a(jSONObject, "last_migration_api_level", -1)));
        return jSONObject3;
    }

    public final synchronized void b(String str) {
        yo yoVar = this.a;
        yoVar.a(yoVar.a().put("device_id_hash", str));
    }

    public final synchronized boolean c() {
        return this.a.a().optBoolean("referrer_checked", false);
    }

    public final synchronized void d() {
        yo yoVar = this.a;
        yoVar.a(yoVar.a().put("referrer_checked", true));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized io.appmetrica.analytics.impl.C0447ng b() {
        /*
            r2 = this;
            monitor-enter(r2)
            io.appmetrica.analytics.impl.yo r0 = r2.a     // Catch: java.lang.Throwable -> L2a
            org.json.JSONObject r0 = r0.a()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "referrer"
            java.lang.String r0 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r0, r1)     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L27
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L27
            byte[] r0 = r0.getBytes(r1)     // Catch: java.lang.Throwable -> L27
            r1 = 0
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L27
            int r1 = r0.length     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L21
            goto L27
        L21:
            io.appmetrica.analytics.impl.ng r1 = new io.appmetrica.analytics.impl.ng     // Catch: java.lang.Throwable -> L27
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L27
            goto L28
        L27:
            r1 = 0
        L28:
            monitor-exit(r2)
            return r1
        L2a:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.wo.b():io.appmetrica.analytics.impl.ng");
    }

    public final synchronized void a(String str) {
        yo yoVar = this.a;
        yoVar.a(yoVar.a().put("device_id", str));
    }

    public final synchronized String a() {
        return JsonUtils.optStringOrNull(this.a.a(), "device_id_hash");
    }

    public final synchronized void a(C0447ng c0447ng) {
        try {
            yo yoVar = this.a;
            yoVar.a(yoVar.a().put("referrer", c0447ng != null ? new String(Base64.encode(c0447ng.a(), 0), Charsets.UTF_8) : null));
        } catch (Throwable th) {
            throw th;
        }
    }
}
