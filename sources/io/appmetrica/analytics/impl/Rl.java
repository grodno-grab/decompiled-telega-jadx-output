package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class Rl implements NetworkResponseHandler {
    public final Yl a;
    public final V2 b;

    public Rl() {
        this(new Yl(), new V2());
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0198dm handle(ResponseDataHolder responseDataHolder) {
        String strOptString;
        String strOptString2;
        if (200 == responseDataHolder.getResponseCode()) {
            byte[] responseData = responseDataHolder.getResponseData();
            Map<String, List<String>> responseHeaders = responseDataHolder.getResponseHeaders();
            List list = responseHeaders != null ? (List) CollectionUtils.getFromMapIgnoreCase(responseHeaders, "Content-Encoding") : null;
            if (!lo.a((Collection) list) && "encrypted".equals(list.get(0))) {
                responseData = this.b.a(responseDataHolder.getResponseData());
            }
            if (responseData != null) {
                Yl yl = this.a;
                yl.getClass();
                C0198dm c0198dm = new C0198dm();
                try {
                    yl.h.getClass();
                    C0238fb c0238fb = new C0238fb(new String(responseData, "UTF-8"));
                    JSONObject jSONObjectOptJSONObject = c0238fb.optJSONObject("device_id");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("hash");
                        strOptString2 = jSONObjectOptJSONObject.optString("value");
                    } else {
                        strOptString = "";
                        strOptString2 = "";
                    }
                    c0198dm.h = strOptString2;
                    c0198dm.i = strOptString;
                    yl.a(c0198dm, c0238fb);
                    c0198dm.a = TextUtils.isEmpty(c0198dm.i) ? 1 : 2;
                } catch (Throwable unused) {
                    c0198dm = new C0198dm();
                    c0198dm.a = 1;
                }
                if (2 == c0198dm.a) {
                    return c0198dm;
                }
            }
        }
        return null;
    }

    public Rl(Yl yl, V2 v2) {
        this.a = yl;
        this.b = v2;
    }
}
