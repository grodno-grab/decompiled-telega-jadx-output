package ru.ok.android.api.json.org;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.JsonStateException;
import ru.ok.android.api.json.JsonTypeMismatchException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OrgJsonReaders {
    public static JSONObject orgJsonObjectValue(JsonReader jsonReader) {
        try {
            JSONObject jSONObject = new JSONObject();
            jsonReader.beginObject();
            while (jsonReader.peek() != 125) {
                jSONObject.put(jsonReader.name(), orgJsonValue(jsonReader, JSONObject.NULL));
            }
            jsonReader.endObject();
            return jSONObject;
        } catch (JSONException e) {
            throw new AssertionError(e);
        }
    }

    public static JSONArray orgJsonArrayValue(JsonReader jsonReader) {
        JSONArray jSONArray = new JSONArray();
        jsonReader.beginArray();
        while (jsonReader.peek() != 93) {
            jSONArray.put(orgJsonValue(jsonReader, null));
        }
        jsonReader.endArray();
        return jSONArray;
    }

    private static Object orgJsonValue(JsonReader jsonReader, Object obj) {
        try {
            int iPeek = jsonReader.peek();
            if (iPeek == 34) {
                return jsonReader.stringValue();
            }
            if (iPeek == 49) {
                return orgJsonNumberValue(jsonReader);
            }
            if (iPeek == 91) {
                return orgJsonArrayValue(jsonReader);
            }
            if (iPeek == 98) {
                return Boolean.valueOf(jsonReader.booleanValue());
            }
            if (iPeek == 110) {
                jsonReader.skipValue();
                return obj;
            }
            if (iPeek == 123) {
                return orgJsonObjectValue(jsonReader);
            }
            throw JsonStateException.notAtValue(iPeek);
        } catch (JsonTypeMismatchException e) {
            throw new AssertionError(e);
        }
    }

    private static Number orgJsonNumberValue(JsonReader jsonReader) {
        String strJsonValue = jsonReader.jsonValue();
        if (strJsonValue.indexOf(46) < 0 && strJsonValue.indexOf(101) < 0 && strJsonValue.indexOf(69) < 0) {
            long j = Long.parseLong(strJsonValue);
            if (j >= -2147483648L && j <= 2147483647L) {
                return Integer.valueOf((int) j);
            }
            return Long.valueOf(j);
        }
        return Double.valueOf(Double.parseDouble(strJsonValue));
    }
}
