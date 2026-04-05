package ru.ok.android.externcalls.sdk.api;

import java.util.HashMap;
import java.util.Map;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public class BatchInternalIdResponse {
    public static final JsonParser PARSER = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.BatchInternalIdResponse$$ExternalSyntheticLambda0
        @Override // ru.ok.android.api.json.JsonParser
        public final Object parse(JsonReader jsonReader) {
            return BatchInternalIdResponse.parse(jsonReader);
        }
    };
    public final Map externalToInternalIdsMap;

    public BatchInternalIdResponse(Map map) {
        this.externalToInternalIdsMap = map;
    }

    public static BatchInternalIdResponse parse(JsonReader jsonReader) {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.name().equals("ids")) {
                readIdsArray(jsonReader, map);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new BatchInternalIdResponse(map);
    }

    private static void readIdsArray(JsonReader jsonReader, Map map) {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            readIdMapping(jsonReader, map);
        }
        jsonReader.endArray();
    }

    private static void readIdMapping(JsonReader jsonReader, Map map) {
        jsonReader.beginObject();
        CallParticipant.ParticipantId participantIdFromStringValue = null;
        ParticipantId externalId = null;
        while (jsonReader.hasNext()) {
            String strName = jsonReader.name();
            strName.hashCode();
            if (strName.equals("external_user_id")) {
                externalId = readExternalId(jsonReader);
            } else if (strName.equals("ok_user_id")) {
                participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(jsonReader.stringValue());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (participantIdFromStringValue == null || externalId == null) {
            return;
        }
        map.put(externalId, participantIdFromStringValue);
    }

    private static ParticipantId readExternalId(JsonReader jsonReader) {
        jsonReader.beginObject();
        String strStringValue = null;
        Boolean boolValueOf = null;
        while (jsonReader.hasNext()) {
            String strName = jsonReader.name();
            strName.hashCode();
            if (strName.equals("id")) {
                strStringValue = jsonReader.stringValue();
            } else if (strName.equals("ok_anonym")) {
                boolValueOf = Boolean.valueOf(jsonReader.booleanValue());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strStringValue == null || boolValueOf == null) {
            return null;
        }
        return ParticipantId.withoutDeviceId(strStringValue, boolValueOf.booleanValue());
    }
}
