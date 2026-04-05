package ru.ok.android.webrtc.signaling.sessionroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.asr.AsrParser;
import ru.ok.android.webrtc.signaling.asr.CallAsrInfo;
import ru.ok.android.webrtc.signaling.participant.ParticipantListChunkParser;
import ru.ok.android.webrtc.signaling.participant.ParticipantsParser;
import ru.ok.android.webrtc.signaling.participant.model.SignalingParticipantListChunk;
import ru.ok.android.webrtc.signaling.record.RecordInfoParser;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordInfo;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomUpdatedEvent;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomsEventType;
import ru.ok.android.webrtc.signaling.sessionroom.event.SessionRoomsUpdatedEvent;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRoom;
import ru.ok.android.webrtc.signaling.urlsharing.SignalingUrlSharingInfo;
import ru.ok.android.webrtc.signaling.urlsharing.UrlSharingParser;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomUpdateParser {
    public final RTCLog a;
    public final ParticipantsParser b;
    public final ParticipantListChunkParser c;
    public final RecordInfoParser d;
    public final AsrParser e;
    public final UrlSharingParser f;

    public SessionRoomUpdateParser(RTCLog logger, ParticipantsParser participantsParser, ParticipantListChunkParser participantListChunkParser, RecordInfoParser recordInfoParser, AsrParser asrInfoParser, UrlSharingParser urlSharingParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(participantsParser, "participantsParser");
        Intrinsics.checkNotNullParameter(participantListChunkParser, "participantListChunkParser");
        Intrinsics.checkNotNullParameter(recordInfoParser, "recordInfoParser");
        Intrinsics.checkNotNullParameter(asrInfoParser, "asrInfoParser");
        Intrinsics.checkNotNullParameter(urlSharingParser, "urlSharingParser");
        this.a = logger;
        this.b = participantsParser;
        this.c = participantListChunkParser;
        this.d = recordInfoParser;
        this.e = asrInfoParser;
        this.f = urlSharingParser;
    }

    public final SessionRoomUpdatedEvent a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("events");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            SessionRoomsEventType sessionRoomsEventTypeA = a(string);
            if (sessionRoomsEventTypeA != null) {
                linkedHashSet.add(sessionRoomsEventTypeA);
            }
        }
        int i2 = jSONObject.getInt("roomId");
        boolean zOptBoolean = jSONObject.optBoolean("deactivate");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("room");
        return new SessionRoomUpdatedEvent(linkedHashSet, i2, jSONObjectOptJSONObject != null ? parseRoomUpdateUnsafe(jSONObjectOptJSONObject) : null, zOptBoolean);
    }

    public final SessionRoomsUpdatedEvent b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("updates");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            SessionRoomsEventType sessionRoomsEventTypeA = a(next);
            if (sessionRoomsEventTypeA != null) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                if (jSONObject3.has("rooms")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("rooms");
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                    ArrayList arrayList2 = new ArrayList();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject4 = jSONArray.getJSONObject(i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                        arrayList2.add(parseRoomUpdateUnsafe(jSONObject4));
                    }
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        SignalingSessionRoom signalingSessionRoom = (SignalingSessionRoom) obj;
                        arrayList.add(new SessionRoomUpdatedEvent(SetsKt.setOf(sessionRoomsEventTypeA), signalingSessionRoom.getId(), signalingSessionRoom, false));
                    }
                } else {
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("roomIds");
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                    ArrayList arrayList3 = new ArrayList();
                    int length2 = jSONArray2.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        arrayList3.add(Integer.valueOf(jSONArray2.getInt(i3)));
                    }
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        arrayList.add(new SessionRoomUpdatedEvent(SetsKt.setOf(sessionRoomsEventTypeA), ((Number) obj2).intValue(), null, false));
                    }
                }
            }
        }
        return new SessionRoomsUpdatedEvent(arrayList);
    }

    public final SessionRoomUpdatedEvent parseRoomUpdate(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            return a(notification);
        } catch (JSONException e) {
            this.a.logException("SessionRoomParser", "Can't parse room update notification", e);
            return null;
        }
    }

    public final SignalingSessionRoom parseRoomUpdateUnsafe(JSONObject roomObject) throws JSONException {
        Map mapEmptyMap;
        Map map;
        SignalingParticipantListChunk signalingParticipantListChunk;
        Intrinsics.checkNotNullParameter(roomObject, "roomObject");
        int i = roomObject.getInt("id");
        String string = roomObject.getString("name");
        Boolean boolOptBooleanOrNull = JSONExtensionsKt.optBooleanOrNull(roomObject, "active");
        Integer numOptIntOrNull = JSONExtensionsKt.optIntOrNull(roomObject, "countdownSec");
        Long lOptLongOrNull = JSONExtensionsKt.optLongOrNull(roomObject, "timeoutMs");
        int iOptInt = roomObject.optInt("participantCount");
        JSONArray jSONArrayOptJSONArray = roomObject.optJSONArray("participantIds");
        List participantIds = jSONArrayOptJSONArray != null ? this.b.parseParticipantIds(jSONArrayOptJSONArray) : null;
        JSONArray jSONArrayOptJSONArray2 = roomObject.optJSONArray("addParticipantIds");
        List participantIds2 = jSONArrayOptJSONArray2 != null ? this.b.parseParticipantIds(jSONArrayOptJSONArray2) : null;
        JSONArray jSONArrayOptJSONArray3 = roomObject.optJSONArray("removeParticipantIds");
        List participantIds3 = jSONArrayOptJSONArray3 != null ? this.b.parseParticipantIds(jSONArrayOptJSONArray3) : null;
        JSONObject jSONObjectOptJSONObject = roomObject.optJSONObject("recordInfo");
        SignalingRecordInfo recordInfo = jSONObjectOptJSONObject != null ? this.d.parseRecordInfo(jSONObjectOptJSONObject) : null;
        JSONObject jSONObjectOptJSONObject2 = roomObject.optJSONObject("asrInfo");
        CallAsrInfo callAsrInfo = jSONObjectOptJSONObject2 != null ? this.e.parse(jSONObjectOptJSONObject2) : null;
        if (roomObject.has("muteStates")) {
            mapEmptyMap = SignalingProtocol.createMediaOptionStates(roomObject, "muteStates");
            Intrinsics.checkNotNull(mapEmptyMap);
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map2 = mapEmptyMap;
        JSONObject jSONObjectOptJSONObject3 = roomObject.optJSONObject("participants");
        if (jSONObjectOptJSONObject3 != null) {
            map = map2;
            signalingParticipantListChunk = this.c.parse(jSONObjectOptJSONObject3, new SessionRoomId.Room(i));
        } else {
            map = map2;
            signalingParticipantListChunk = null;
        }
        boolean zIsNull = roomObject.isNull("pinnedParticipantId");
        String strOptStringOrNull = JSONExtensionsKt.optStringOrNull(roomObject, "pinnedParticipantId");
        CallParticipant.ParticipantId participantIdFromStringValue = (zIsNull || strOptStringOrNull == null) ? null : CallParticipant.ParticipantId.fromStringValue(strOptStringOrNull);
        JSONObject jSONObjectOptJSONObject4 = roomObject.optJSONObject("urlSharingInfo");
        SignalingUrlSharingInfo urlSharingInfo = jSONObjectOptJSONObject4 != null ? this.f.parseUrlSharingInfo(jSONObjectOptJSONObject4) : null;
        Intrinsics.checkNotNull(string);
        return new SignalingSessionRoom(i, string, boolOptBooleanOrNull, participantIds, participantIds2, participantIds3, numOptIntOrNull, lOptLongOrNull, Integer.valueOf(iOptInt), recordInfo, callAsrInfo, map, signalingParticipantListChunk, participantIdFromStringValue, urlSharingInfo);
    }

    public final SessionRoomsUpdatedEvent parseRoomsUpdate(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            return b(notification);
        } catch (JSONException e) {
            this.a.logException("SessionRoomParser", "Can't parse rooms update notification", e);
            return null;
        }
    }

    public static SessionRoomsEventType a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1881281404) {
            if (str.equals("REMOVE")) {
                return SessionRoomsEventType.REMOVE;
            }
            return null;
        }
        if (iHashCode == -1785516855) {
            if (str.equals("UPDATE")) {
                return SessionRoomsEventType.UPDATE;
            }
            return null;
        }
        if (iHashCode == -873347853) {
            if (str.equals("ACTIVATE")) {
                return SessionRoomsEventType.ACTIVATE;
            }
            return null;
        }
        if (iHashCode == -595928767 && str.equals("TIMEOUT")) {
            return SessionRoomsEventType.TIMEOUT;
        }
        return null;
    }
}
