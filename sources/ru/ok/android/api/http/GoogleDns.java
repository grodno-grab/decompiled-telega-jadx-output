package ru.ok.android.api.http;

import android.net.Uri;
import com.fasterxml.jackson.core.JsonFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: GoogleDns.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class GoogleDns {
    public static final GoogleDns INSTANCE = new GoogleDns();

    private GoogleDns() {
    }

    public static /* synthetic */ Answer resolve$default(GoogleDns googleDns, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return googleDns.resolve(str, i, str2);
    }

    public final Answer resolve(String name, int i, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("dns.google.com").appendPath("resolve");
        builderAppendPath.appendQueryParameter("name", name);
        builderAppendPath.appendQueryParameter(Tracker.InviteAnalyticsConstants.PARAM_TYPE, String.valueOf(i));
        if (str != null) {
            builderAppendPath.appendQueryParameter("edns_client_subnet", str);
        }
        String string = builderAppendPath.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return parse(fetch(string));
    }

    private final String fetch(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(3000);
        uRLConnectionOpenConnection.setReadTimeout(3000);
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "conn.getInputStream()");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return text;
        } finally {
        }
    }

    private final Answer parse(String str) throws IOException {
        try {
            return parse(new JSONObject(str));
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    private final Answer parse(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONArray("Answer").getJSONObject(0);
        String name = jSONObject2.getString("name");
        int i = jSONObject2.getInt(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
        int i2 = jSONObject2.getInt("TTL");
        String data = jSONObject2.getString("data");
        Intrinsics.checkNotNullExpressionValue(name, "name");
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return new Answer(name, i, i2, data);
    }

    /* JADX INFO: compiled from: GoogleDns.kt */
    public static final class Answer {
        private final String data;
        private final String name;
        private final int ttl;
        private final int type;

        public Answer(String name, int i, int i2, String data) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            this.name = name;
            this.type = i;
            this.ttl = i2;
            this.data = data;
        }

        public final int getTtlMillis() {
            return this.ttl * 1000;
        }

        public final String getDataUnquoted() {
            String strSubstring = this.data;
            if (StringsKt.startsWith$default((CharSequence) strSubstring, JsonFactory.DEFAULT_QUOTE_CHAR, false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) strSubstring, JsonFactory.DEFAULT_QUOTE_CHAR, false, 2, (Object) null)) {
                strSubstring = strSubstring.substring(1, StringsKt.getLastIndex(strSubstring));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            String str = strSubstring;
            return StringsKt.contains$default((CharSequence) str, (CharSequence) "\"\"", false, 2, (Object) null) ? StringsKt.replace$default(str, "\"\"", "", false, 4, (Object) null) : str;
        }
    }
}
