package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;
import org.json.JSONObject;
import ru.dahl.messenger.calls.DahlCallRepositoryKt;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: loaded from: classes4.dex */
public final class Og extends Rg {
    public Og(X4 x4) {
        super(x4);
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        String value = p5.getValue();
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (!"open".equals(jSONObject.optString(Tracker.InviteAnalyticsConstants.PARAM_TYPE))) {
                return false;
            }
            xo xoVar = this.a.t;
            synchronized (xoVar) {
                xoVar.c(xoVar.b() + 1);
            }
            if (!a(jSONObject.optString(DahlCallRepositoryKt.QUERY_JOIN_LINK))) {
                return false;
            }
            p5.n = Boolean.TRUE;
            b();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void b() {
        xo xoVar = this.a.t;
        synchronized (xoVar) {
            xoVar.a(xoVar.a() + 1);
        }
        this.a.z();
        M8 m8 = this.a.l;
        if (m8.c == null) {
            m8.a();
        }
        O8 o8 = m8.c;
        o8.getClass();
        o8.b = new HashSet();
        o8.d = 0;
        O8 o82 = m8.c;
        o82.a = true;
        R8 r8 = m8.b;
        IBinaryDataHelper iBinaryDataHelper = r8.c;
        Q8 q8 = r8.b;
        r8.a.getClass();
        iBinaryDataHelper.insert("event_hashes", q8.toByteArray(P8.a(o82)));
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("referrer");
                if (!TextUtils.isEmpty(queryParameter)) {
                    C0408m2 c0408m2 = this.a.t().y;
                    for (String str2 : Uri.decode(queryParameter).split("&")) {
                        String strDecode = Uri.decode(str2);
                        int iIndexOf = strDecode.indexOf("=");
                        if (iIndexOf >= 0 && a(Uri.decode(strDecode.substring(0, iIndexOf)), Uri.decode(strDecode.substring(iIndexOf + 1)), c0408m2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean a(String str, String str2, C0408m2 c0408m2) {
        Object obj;
        if ("reattribution".equals(str) && "1".equals(str2)) {
            return true;
        }
        if (c0408m2 == null) {
            return false;
        }
        for (Pair pair : c0408m2.a) {
            if (lo.a(pair.first, str) && ((obj = pair.second) == null || ((C0383l2) obj).a.equals(str2))) {
                return true;
            }
        }
        return false;
    }
}
