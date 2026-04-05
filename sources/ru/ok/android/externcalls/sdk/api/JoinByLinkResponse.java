package ru.ok.android.externcalls.sdk.api;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: loaded from: classes5.dex */
public final class JoinByLinkResponse {
    public static final JsonParser PARSER = new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.JoinByLinkResponse$$ExternalSyntheticLambda0
        @Override // ru.ok.android.api.json.JsonParser
        public final Object parse(JsonReader jsonReader) {
            return JoinByLinkResponse.lambda$static$0(jsonReader);
        }
    };
    public final String clientType;
    public final int deviceIndex;
    public final String endpoint;
    public final String id;
    public final boolean isP2PForbidden;
    public final List stun;
    public final String token;
    public final List turn;
    public final String wtEndpoint;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JoinByLinkResponse lambda$static$0(JsonReader jsonReader) {
        List listEmptyList = Collections.emptyList();
        List listEmptyList2 = Collections.emptyList();
        jsonReader.beginObject();
        List turn = listEmptyList;
        List stun = listEmptyList2;
        String strStringValue = null;
        String strStringValue2 = null;
        String strStringValue3 = null;
        String strStringValue4 = null;
        String strStringValue5 = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        while (jsonReader.hasNext()) {
            String strName = jsonReader.name();
            strName.hashCode();
            switch (strName) {
                case "client_type":
                    strStringValue5 = jsonReader.stringValue();
                    break;
                case "p2p_forbidden":
                    zBooleanValue = jsonReader.booleanValue();
                    break;
                case "id":
                    strStringValue = jsonReader.stringValue();
                    break;
                case "token":
                    strStringValue4 = jsonReader.stringValue();
                    break;
                case "device_idx":
                    iIntValue = jsonReader.intValue();
                    break;
                case "turn_server":
                    turn = TurnStunParser.parseTurn(jsonReader);
                    break;
                case "wt_endpoint":
                    strStringValue3 = jsonReader.stringValue();
                    break;
                case "stun_server":
                    stun = TurnStunParser.parseStun(jsonReader);
                    break;
                case "endpoint":
                    strStringValue2 = jsonReader.stringValue();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new JoinByLinkResponse(strStringValue, turn, stun, strStringValue2, strStringValue3, strStringValue4, strStringValue5, zBooleanValue, iIntValue);
    }

    public JoinByLinkResponse(String str, List list, List list2, String str2, String str3, String str4, String str5, boolean z, int i) {
        this.id = str;
        this.deviceIndex = i;
        this.turn = list;
        this.endpoint = str2;
        this.wtEndpoint = str3;
        this.token = str4;
        this.isP2PForbidden = z;
        this.stun = list2;
        this.clientType = str5;
    }

    public ConversationParams toParams() {
        ConversationParams conversationParams = new ConversationParams();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.turn);
        linkedList.addAll(this.stun);
        conversationParams.id = this.id;
        conversationParams.clientType = this.clientType;
        conversationParams.endpoint = this.endpoint;
        conversationParams.wtEndpoint = this.wtEndpoint;
        conversationParams.deviceIndex = this.deviceIndex;
        conversationParams.token = this.token;
        conversationParams.stunTurnServers = linkedList;
        conversationParams.isP2PForbidden = this.isP2PForbidden;
        return conversationParams;
    }

    public String toString() {
        return "JoinByLinkResponse{id='" + this.id + "', deviceIndex='" + this.deviceIndex + "', turn=" + this.turn + ", endpoint='" + this.endpoint + "', wtEndpoint='" + this.wtEndpoint + "', token='" + this.token + "'}";
    }
}
