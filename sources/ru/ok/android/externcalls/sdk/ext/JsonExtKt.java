package ru.ok.android.externcalls.sdk.ext;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonExt.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JsonExtKt {
    public static final String getStringOrDefault(JSONObject jSONObject, String key, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String stringOrNull = getStringOrNull(jSONObject, key);
        return stringOrNull == null ? str : stringOrNull;
    }

    public static final boolean getBooleanOrDefault(JSONObject jSONObject, String key, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean booleanOrNull = getBooleanOrNull(jSONObject, key);
        return booleanOrNull != null ? booleanOrNull.booleanValue() : z;
    }

    public static final Boolean getBooleanOrNull(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (jSONObject.has(key)) {
                return Boolean.valueOf(jSONObject.getBoolean(key));
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final Integer getIntOrNull(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (jSONObject.has(key)) {
                return Integer.valueOf(jSONObject.getInt(key));
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final Long getLongOrNull(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (jSONObject.has(key)) {
                return Long.valueOf(jSONObject.getLong(key));
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final String getStringOrNull(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (jSONObject.has(key)) {
                return jSONObject.getString(key);
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
