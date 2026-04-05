package ru.ok.android.webrtc.signaling.sessionroom;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.participant.ParticipantListParser;
import ru.ok.android.webrtc.signaling.participant.ParticipantsParser;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomParticipantsUpdate;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomParticipantsUpdateParser {
    public final RTCLog a;
    public final SessionRoomCommonParser b;
    public final ParticipantsParser c;
    public final ParticipantListParser d;

    public SessionRoomParticipantsUpdateParser(RTCLog logger, SessionRoomCommonParser sessionRoomCommonParser, ParticipantsParser participantsParser, ParticipantListParser participantListParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        Intrinsics.checkNotNullParameter(participantsParser, "participantsParser");
        Intrinsics.checkNotNullParameter(participantListParser, "participantListParser");
        this.a = logger;
        this.b = sessionRoomCommonParser;
        this.c = participantsParser;
        this.d = participantListParser;
    }

    public final SessionRoomParticipantsUpdate a(JSONObject jSONObject) {
        List listEmptyList;
        List listEmptyList2;
        SessionRoomId roomIdUnsafe = this.b.parseRoomIdUnsafe(jSONObject);
        int iOptInt = jSONObject.optInt("participantCount", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("addedParticipantIds");
        if (jSONArrayOptJSONArray == null || (listEmptyList = this.c.parseParticipantIds(jSONArrayOptJSONArray)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("removedParticipantMarkers");
        if (jSONArrayOptJSONArray2 == null || (listEmptyList2 = this.c.parseParticipantIdsFromMarkers(jSONArrayOptJSONArray2)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList2;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("addedParticipants");
        return new SessionRoomParticipantsUpdate(roomIdUnsafe, iOptInt, list, jSONArrayOptJSONArray3 != null ? this.d.parseParticipantList(jSONArrayOptJSONArray3, roomIdUnsafe) : null, list2);
    }

    public final SessionRoomParticipantsUpdate parse(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            return a(notification);
        } catch (JSONException e) {
            this.a.logException("RoomPartsUpdateParser", "Room participants update parse error", e);
            return null;
        }
    }
}
