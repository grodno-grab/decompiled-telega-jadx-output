package ru.ok.android.api.json.org;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OrgJsonWriters {
    public static void orgJsonValue(JsonWriter jsonWriter, JSONObject jSONObject) {
        jsonWriter.beginObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jsonWriter.name(next);
            orgJsonValue(jsonWriter, jSONObject.opt(next));
        }
        jsonWriter.endObject();
    }

    public static void orgJsonValue(JsonWriter jsonWriter, JSONArray jSONArray) {
        jsonWriter.beginArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            orgJsonValue(jsonWriter, jSONArray.opt(i));
        }
        jsonWriter.endArray();
    }

    private static void orgJsonValue(JsonWriter jsonWriter, Object obj) {
        if (obj == null || (obj instanceof String)) {
            jsonWriter.nullableValue((String) obj);
            return;
        }
        if (obj == JSONObject.NULL) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof Boolean) {
            jsonWriter.value(((Boolean) obj).booleanValue());
            return;
        }
        if ((obj instanceof Double) || (obj instanceof Float)) {
            jsonWriter.value(((Number) obj).doubleValue());
            return;
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Byte)) {
            jsonWriter.value(((Number) obj).longValue());
            return;
        }
        if (obj instanceof JSONObject) {
            orgJsonValue(jsonWriter, (JSONObject) obj);
        } else {
            if (obj instanceof JSONArray) {
                orgJsonValue(jsonWriter, (JSONArray) obj);
                return;
            }
            throw new IllegalArgumentException("Don't know how to write " + obj);
        }
    }
}
