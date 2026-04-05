package ru.ok.android.webrtc.log;

import android.net.Uri;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignalingSensitiveFilter {
    public static String filterEndpoint(String str) {
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str2 : queryParameterNames) {
            if (str2.equals("token")) {
                builderClearQuery.appendQueryParameter(str2, "<HIDDEN>");
            } else {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        return builderClearQuery.build().toString();
    }

    public static String filterJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("joinLink")) {
                jSONObject.put("joinLink", "<HIDDEN>");
            }
            if (jSONObject.has("conversation")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("conversation");
                if (jSONObject2.has("joinLink")) {
                    jSONObject2.put("joinLink", "<HIDDEN>");
                }
            }
            if (jSONObject.has("endpoint")) {
                jSONObject.put("endpoint", filterEndpoint(jSONObject.getString("endpoint")));
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return str;
        }
    }
}
