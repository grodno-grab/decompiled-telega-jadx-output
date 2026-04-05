package ru.ok.android.webrtc.signaling.participant;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParamsList;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.participant.model.SignalingParticipantListChunk;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantListChunkParser {
    public final RTCLog a;
    public final ParticipantListParser b;

    public ParticipantListChunkParser(RTCLog logger, ParticipantListParser participantListParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(participantListParser, "participantListParser");
        this.a = logger;
        this.b = participantListParser;
    }

    public final SignalingParticipantListChunk parse(JSONObject chunkObject, SessionRoomId roomId) {
        ParticipantAddOrUpdateParamsList participantAddOrUpdateParamsList;
        Intrinsics.checkNotNullParameter(chunkObject, "chunkObject");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        try {
            boolean zOptBoolean = chunkObject.optBoolean("markerFound");
            int iOptInt = chunkObject.optInt("countBefore");
            int iOptInt2 = chunkObject.optInt("countAfter");
            JSONArray jSONArrayOptJSONArray = chunkObject.optJSONArray("participants");
            if (jSONArrayOptJSONArray == null || (participantAddOrUpdateParamsList = this.b.parseParticipantList(jSONArrayOptJSONArray, roomId)) == null) {
                participantAddOrUpdateParamsList = new ParticipantAddOrUpdateParamsList();
            }
            return new SignalingParticipantListChunk(zOptBoolean, iOptInt, iOptInt2, participantAddOrUpdateParamsList);
        } catch (JSONException e) {
            this.a.logException("ParticipantListChunkParser", "Can't parse participant chunk", e);
            return null;
        }
    }
}
