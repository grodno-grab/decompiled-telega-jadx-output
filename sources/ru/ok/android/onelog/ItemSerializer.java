package ru.ok.android.onelog;

import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: loaded from: classes5.dex */
class ItemSerializer {
    public static final ItemSerializer INSTANCE = new ItemSerializer();

    ItemSerializer() {
    }

    public void serialize(JsonWriter jsonWriter, OneLogItem oneLogItem) {
        jsonWriter.beginObject();
        jsonWriter.name("timestamp");
        jsonWriter.value(oneLogItem.timestamp());
        jsonWriter.name(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
        jsonWriter.value(oneLogItem.type());
        jsonWriter.name("operation");
        jsonWriter.value(oneLogItem.operation());
        jsonWriter.name("time");
        jsonWriter.value(oneLogItem.time());
        String strUid = oneLogItem.uid();
        if (strUid != null) {
            jsonWriter.name("uid");
            jsonWriter.value(strUid);
        }
        String strNetwork = oneLogItem.network();
        if (strNetwork != null) {
            jsonWriter.name("network");
            jsonWriter.value(strNetwork);
        }
        if (oneLogItem.count() != 1) {
            jsonWriter.name("count");
            jsonWriter.value(oneLogItem.count());
        }
        int iGroupsCount = oneLogItem.groupsCount();
        if (iGroupsCount > 0) {
            jsonWriter.name("groups");
            jsonWriter.beginArray();
            for (int i = 0; i < iGroupsCount; i++) {
                jsonWriter.nullableValue(oneLogItem.group(i));
            }
            jsonWriter.endArray();
        }
        int iDataCount = oneLogItem.dataCount();
        if (iDataCount > 0) {
            jsonWriter.name("data");
            jsonWriter.beginArray();
            for (int i2 = 0; i2 < iDataCount; i2++) {
                jsonWriter.nullableValue(oneLogItem.datum(i2));
            }
            jsonWriter.endArray();
        }
        int iCustomCount = oneLogItem.customCount();
        if (iCustomCount > 0) {
            jsonWriter.name("custom");
            jsonWriter.beginObject();
            for (int i3 = 0; i3 < iCustomCount; i3++) {
                jsonWriter.name(oneLogItem.customKey(i3));
                jsonWriter.nullableValue(oneLogItem.customValue(i3));
            }
            jsonWriter.endObject();
        }
        jsonWriter.endObject();
    }
}
