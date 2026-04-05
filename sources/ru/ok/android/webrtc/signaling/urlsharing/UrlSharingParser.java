package ru.ok.android.webrtc.signaling.urlsharing;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingParser {
    public final RTCLog a;
    public final SessionRoomCommonParser b;

    public UrlSharingParser(RTCLog logger, SessionRoomCommonParser sessionRoomCommonParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        this.a = logger;
        this.b = sessionRoomCommonParser;
    }

    public final RoomSignalingUrlSharingInfo parseRoomUrlSharingInfo(JSONObject info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(info.getString("initiatorId"));
            Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "let(...)");
            return new RoomSignalingUrlSharingInfo(participantIdFromStringValue, JSONExtensionsKt.optStringOrNull(info, "sharedUrl"), this.b.parseRoomIdUnsafe(info));
        } catch (JSONException e) {
            this.a.logException("UrlSharingParser", "Can't parse url sharing", e);
            return null;
        }
    }

    public final RoomSignalingUrlSharingInfo parseRoomUrlSharingInfoFromParent(JSONObject info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            if (!info.has("urlSharingInfo")) {
                return null;
            }
            JSONObject jSONObject = info.getJSONObject("urlSharingInfo");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(jSONObject.getString("initiatorId"));
            Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "let(...)");
            return new RoomSignalingUrlSharingInfo(participantIdFromStringValue, JSONExtensionsKt.optStringOrNull(jSONObject, "sharedUrl"), this.b.parseRoomIdUnsafe(jSONObject));
        } catch (JSONException e) {
            this.a.logException("UrlSharingParser", "Can't parse url sharing", e);
            return null;
        }
    }

    public final SignalingUrlSharingInfo parseUrlSharingInfo(JSONObject info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(info.getString("initiatorId"));
            Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "let(...)");
            String string = info.getString("sharedUrl");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new SignalingUrlSharingInfo(participantIdFromStringValue, string);
        } catch (JSONException e) {
            this.a.logException("UrlSharingParser", "Can't parse url sharing", e);
            return null;
        }
    }
}
