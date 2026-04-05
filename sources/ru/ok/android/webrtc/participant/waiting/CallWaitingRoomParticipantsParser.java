package ru.ok.android.webrtc.participant.waiting;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;

/* JADX INFO: loaded from: classes5.dex */
public class CallWaitingRoomParticipantsParser {
    public final RTCLog a;

    public CallWaitingRoomParticipantsParser(RTCLog rTCLog) {
        this.a = rTCLog;
    }

    public CallWaitingRoomParticipantsPage parse(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("participants");
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                JSONObject jSONObject3 = jSONObject2.getJSONObject("id");
                arrayList.add(new CallWaitingParticipant(new CallWaitingParticipantId(CallParticipant.ParticipantId.fromStringValue(jSONObject3.getString("id")), jSONObject3.getLong("addedTs")), SignalingProtocol.createExternalIdFromParent(jSONObject2)));
            }
            return new CallWaitingRoomParticipantsPage(arrayList, jSONObject.optInt("totalCount", 0), jSONObject.optBoolean("hasMore", false));
        } catch (JSONException e) {
            this.a.log("WaitingRoomParticipantsParser", "can't parse waiting room participants " + e.getMessage());
            return null;
        }
    }
}
