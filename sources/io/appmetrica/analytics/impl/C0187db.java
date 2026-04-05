package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0187db {
    public static final A9 a(C0187db c0187db, J9 j9, JSONObject jSONObject) {
        int i;
        c0187db.getClass();
        A9 a9 = new A9();
        switch (j9) {
            case UNKNOWN:
                i = 0;
                break;
            case APPSFLYER:
                i = 1;
                break;
            case ADJUST:
                i = 2;
                break;
            case KOCHAVA:
                i = 3;
                break;
            case TENJIN:
                i = 4;
                break;
            case AIRBRIDGE:
                i = 5;
                break;
            case SINGULAR:
                i = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        a9.a = i;
        a9.b = jSONObject.toString().getBytes(Charsets.UTF_8);
        return a9;
    }
}
