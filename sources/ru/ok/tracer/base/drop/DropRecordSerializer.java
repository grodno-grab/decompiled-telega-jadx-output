package ru.ok.tracer.base.drop;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DropRecordSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DropRecordSerializer {
    public static final DropRecordSerializer INSTANCE = new DropRecordSerializer();

    private DropRecordSerializer() {
    }

    public final JSONArray toJsonArray(Collection records) throws JSONException {
        Intrinsics.checkNotNullParameter(records, "records");
        JSONArray jSONArray = new JSONArray();
        Iterator it = records.iterator();
        while (it.hasNext()) {
            DropRecord dropRecord = (DropRecord) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", dropRecord.getEvent$tracer_base_release());
            jSONObject.put("reason", dropRecord.getReason$tracer_base_release());
            jSONObject.put("count", dropRecord.getCount$tracer_base_release());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final List fromJsonArray$tracer_base_release(JSONArray array) throws JSONException {
        Intrinsics.checkNotNullParameter(array, "array");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int length = array.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = array.getJSONObject(i);
            String string = jSONObject.getString("event");
            Intrinsics.checkNotNullExpressionValue(string, "obj.getString(\"event\")");
            String string2 = jSONObject.getString("reason");
            Intrinsics.checkNotNullExpressionValue(string2, "obj.getString(\"reason\")");
            listCreateListBuilder.add(new DropRecord(string, string2, jSONObject.getInt("count")));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }
}
