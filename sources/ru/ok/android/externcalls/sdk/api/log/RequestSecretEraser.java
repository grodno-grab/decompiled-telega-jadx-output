package ru.ok.android.externcalls.sdk.api.log;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RequestSecretEraser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RequestSecretEraser {
    private final String erasedSubstitution;
    private final Set secretKeys;

    public RequestSecretEraser(Set secretKeys, String erasedSubstitution) {
        Intrinsics.checkNotNullParameter(secretKeys, "secretKeys");
        Intrinsics.checkNotNullParameter(erasedSubstitution, "erasedSubstitution");
        this.secretKeys = secretKeys;
        this.erasedSubstitution = erasedSubstitution;
    }

    public final String eraseSecrets(String jsonString) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        JSONObject jsonObjectOrNull = getJsonObjectOrNull(jsonString);
        JSONArray jsonArrayOrNull = getJsonArrayOrNull(jsonString);
        if (jsonObjectOrNull != null) {
            eraseSecrets(jsonObjectOrNull);
            String string = jsonObjectOrNull.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (jsonArrayOrNull != null) {
            eraseSecrets(jsonArrayOrNull);
            String string2 = jsonArrayOrNull.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        return this.erasedSubstitution;
    }

    private final JSONArray getJsonArrayOrNull(String str) {
        try {
            return new JSONArray(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject getJsonObjectOrNull(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private final void eraseSecrets(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (this.secretKeys.contains(next)) {
                jSONObject.put(next, this.erasedSubstitution);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                eraseSecrets(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
            if (jSONArrayOptJSONArray != null) {
                eraseSecrets(jSONArrayOptJSONArray);
            }
        }
    }

    private final void eraseSecrets(JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                eraseSecrets(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i);
            if (jSONArrayOptJSONArray != null) {
                eraseSecrets(jSONArrayOptJSONArray);
            }
        }
    }
}
