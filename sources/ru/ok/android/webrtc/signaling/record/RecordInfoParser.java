package ru.ok.android.webrtc.signaling.record;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.record.RecordType;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordInfo;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordStartEvent;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordStopEvent;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordInfoParser {
    public final RTCLog a;
    public final SessionRoomCommonParser b;

    public RecordInfoParser(RTCLog logger, SessionRoomCommonParser sessionRoomCommonParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        this.a = logger;
        this.b = sessionRoomCommonParser;
    }

    public static SignalingRecordInfo a(JSONObject jSONObject) throws JSONException {
        CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(jSONObject.getString("initiator"));
        Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "fromStringValue(...)");
        long j = jSONObject.getLong("recordMovieId");
        String string = jSONObject.getString("recordType");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new SignalingRecordInfo(j, Intrinsics.areEqual(string, "STREAM") ? RecordType.STREAM : Intrinsics.areEqual(string, "RECORD") ? RecordType.RECORD : RecordType.NOTHING, participantIdFromStringValue, jSONObject.optLong("recordStartTime", System.currentTimeMillis()), JSONExtensionsKt.optStringOrNull(jSONObject, "recordExternalMovieId"), JSONExtensionsKt.optStringOrNull(jSONObject, "recordExternalOwnerId"));
    }

    public static /* synthetic */ SignalingRecordInfo parseRecordInfoFromParent$default(RecordInfoParser recordInfoParser, JSONObject jSONObject, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "recordInfo";
        }
        return recordInfoParser.parseRecordInfoFromParent(jSONObject, str);
    }

    public final SignalingRecordInfo parseRecordInfo(JSONObject info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            return a(info);
        } catch (JSONException e) {
            this.a.logException("RecordInfoParser", "Can't parse record info", e);
            return null;
        }
    }

    public final SignalingRecordInfo parseRecordInfoFromParent(JSONObject parent, String key) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!parent.has(key)) {
                return null;
            }
            JSONObject jSONObject = parent.getJSONObject(key);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            return parseRecordInfo(jSONObject);
        } catch (JSONException e) {
            this.a.logException("RecordInfoParser", "Can't parse record info from parent", e);
            return null;
        }
    }

    public final SignalingRecordStartEvent parseStartNotification(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            JSONObject jSONObject = notification.getJSONObject("recordInfo");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            return new SignalingRecordStartEvent(a(jSONObject), this.b.parseRoomIdUnsafe(notification));
        } catch (JSONException e) {
            this.a.logException("RecordInfoParser", "Can't parse record start info", e);
            return null;
        }
    }

    public final SignalingRecordStopEvent parseStopNotification(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            String strOptStringOrNull = JSONExtensionsKt.optStringOrNull(notification, "participant");
            return new SignalingRecordStopEvent(this.b.parseRoomIdUnsafe(notification), strOptStringOrNull != null ? CallParticipant.ParticipantId.fromStringValue(strOptStringOrNull) : null, JSONExtensionsKt.optLongOrNull(notification, "recordMovieId"));
        } catch (JSONException e) {
            this.a.logException("RecordInfoParser", "Can't parse record stop info", e);
            return null;
        }
    }
}
