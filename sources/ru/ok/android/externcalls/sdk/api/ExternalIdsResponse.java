package ru.ok.android.externcalls.sdk.api;

import java.util.HashMap;
import java.util.Map;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public class ExternalIdsResponse {
    public static final JsonParser INSTANCE = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.ExternalIdsResponse.1
        @Override // ru.ok.android.api.json.JsonParser
        public ExternalIdsResponse parse(JsonReader jsonReader) {
            HashMap map = new HashMap();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strName = jsonReader.name();
                strName.hashCode();
                if (strName.equals("external_ids")) {
                    parseIds(map, jsonReader, false);
                } else if (strName.equals("anonym_ids")) {
                    parseIds(map, jsonReader, true);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return new ExternalIdsResponse(map);
        }

        private void parseIds(Map map, JsonReader jsonReader, boolean z) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strName = jsonReader.name();
                try {
                    map.put(CallParticipant.ParticipantId.fromStringValue(strName), ParticipantId.withoutDeviceId(jsonReader.stringValue(), z));
                } catch (NumberFormatException unused) {
                    GlobalRTCLogger.log("ExternalIdsResponse", "got not parsable internal id '" + strName + "'");
                }
            }
            jsonReader.endObject();
        }
    };
    private final Map internalToExternal;

    public ExternalIdsResponse(Map map) {
        this.internalToExternal = map;
    }

    public Map getMapping() {
        return this.internalToExternal;
    }
}
