package org.telegram.tgnet.json;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.Utilities;

/* JADX INFO: loaded from: classes3.dex */
public class TLJsonParser {
    private final JSONObject jsonObject;

    public interface Deserializable {
        void deserializeFromJson(TLJsonParser tLJsonParser);
    }

    public TLJsonParser(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
    }

    public Deserializable readObject(String str, Utilities.CallbackReturn callbackReturn) {
        JSONObject jSONObjectOptJSONObject = this.jsonObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            return parse(new TLJsonParser(jSONObjectOptJSONObject), callbackReturn);
        }
        return null;
    }

    public ArrayList readVector(String str, Utilities.CallbackReturn callbackReturn) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = this.jsonObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    Deserializable deserializable = parse(new TLJsonParser(jSONArrayOptJSONArray.getJSONObject(i)), callbackReturn);
                    if (deserializable != null) {
                        arrayList.add(deserializable);
                    }
                } catch (JSONException e) {
                    FileLog.e(e);
                }
            }
        }
        return arrayList;
    }

    public int readInt32(String str, int i) {
        return parseInt32(this.jsonObject.opt(str), i);
    }

    public long readInt64(String str, int i) {
        return parseInt64(this.jsonObject.opt(str), i);
    }

    public String readString(String str) {
        return readString(str, null);
    }

    public String readString(String str, String str2) {
        return parseString(this.jsonObject.opt(str), str2);
    }

    public boolean readBoolean(String str, boolean z) {
        return parseBoolean(this.jsonObject.opt(str), z);
    }

    private String parseString(Object obj, String str) {
        return obj instanceof String ? (String) obj : str;
    }

    private boolean parseBoolean(Object obj, boolean z) {
        try {
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        }
        return z;
    }

    private long parseInt64(Object obj, long j) {
        try {
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            return Long.parseLong((String) obj, 10);
        }
        return j;
    }

    private int parseInt32(Object obj, int i) {
        try {
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            return Integer.parseInt((String) obj, 10);
        }
        return i;
    }

    private static Deserializable parse(TLJsonParser tLJsonParser, Utilities.CallbackReturn callbackReturn) {
        try {
            return (Deserializable) callbackReturn.run(tLJsonParser);
        } catch (Exception e) {
            FileLog.e(e);
            return null;
        }
    }
}
