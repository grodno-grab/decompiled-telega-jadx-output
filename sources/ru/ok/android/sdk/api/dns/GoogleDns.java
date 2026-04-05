package ru.ok.android.sdk.api.dns;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GoogleDns {
    public static Answer resolve(String str, int i) {
        return resolve(str, i, null);
    }

    public static Answer resolve(String str, int i, String str2) {
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("dns.google.com").appendPath("resolve");
        builderAppendPath.appendQueryParameter("name", str);
        builderAppendPath.appendQueryParameter(Tracker.InviteAnalyticsConstants.PARAM_TYPE, Integer.toString(i));
        if (str2 != null) {
            builderAppendPath.appendQueryParameter("edns_client_subnet", str2);
        }
        return parse(fetch(builderAppendPath.toString()));
    }

    private static String fetch(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(3000);
        uRLConnectionOpenConnection.setReadTimeout(3000);
        return read(new BufferedInputStream(uRLConnectionOpenConnection.getInputStream()));
    }

    private static String read(InputStream inputStream) {
        return Utils.inputStreamToString(inputStream);
    }

    private static Answer parse(String str) throws IOException {
        try {
            return parse(new JSONObject(str));
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    private static Answer parse(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONArray("Answer").getJSONObject(0);
        return new Answer(jSONObject2.getString("name"), jSONObject2.getInt(Tracker.InviteAnalyticsConstants.PARAM_TYPE), jSONObject2.getInt("TTL"), jSONObject2.getString("data"));
    }

    public static final class Answer {
        public final String data;
        public final String name;
        public final int ttl;
        public final int type;

        Answer(String str, int i, int i2, String str2) {
            this.name = str;
            this.type = i;
            this.ttl = i2;
            this.data = str2;
        }
    }
}
