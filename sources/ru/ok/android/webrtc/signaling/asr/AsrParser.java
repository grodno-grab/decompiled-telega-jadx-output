package ru.ok.android.webrtc.signaling.asr;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class AsrParser {
    public static final Companion Companion = new Companion(null);
    public final RTCLog a;
    public final SessionRoomCommonParser b;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final class StartAsrRecord {
        public final SessionRoomId a;
        public final CallAsrInfo b;

        public StartAsrRecord(SessionRoomId sessionRoomId, CallAsrInfo callAsrInfo) {
            Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
            Intrinsics.checkNotNullParameter(callAsrInfo, "callAsrInfo");
            this.a = sessionRoomId;
            this.b = callAsrInfo;
        }

        public final SessionRoomId component1() {
            return this.a;
        }

        public final CallAsrInfo component2() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartAsrRecord)) {
                return false;
            }
            StartAsrRecord startAsrRecord = (StartAsrRecord) obj;
            return Intrinsics.areEqual(this.a, startAsrRecord.a) && Intrinsics.areEqual(this.b, startAsrRecord.b);
        }

        public int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        public String toString() {
            return "StartAsrRecord(sessionRoomId=" + this.a + ", callAsrInfo=" + this.b + ")";
        }
    }

    public static final class StopAsrRecord {
        public final SessionRoomId a;

        public StopAsrRecord(SessionRoomId sessionRoomId) {
            Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
            this.a = sessionRoomId;
        }

        public final SessionRoomId component1() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StopAsrRecord) && Intrinsics.areEqual(this.a, ((StopAsrRecord) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "StopAsrRecord(sessionRoomId=" + this.a + ")";
        }
    }

    public AsrParser(RTCLog logger, SessionRoomCommonParser sessionRoomCommonParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        this.a = logger;
        this.b = sessionRoomCommonParser;
    }

    public static /* synthetic */ CallAsrInfo parseRecordInfoFromParent$default(AsrParser asrParser, JSONObject jSONObject, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "asrInfo";
        }
        return asrParser.parseRecordInfoFromParent(jSONObject, str);
    }

    public final CallAsrInfo parse(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        CallParticipant.ParticipantId participantIdFromStringValueSafe = CallParticipant.ParticipantId.fromStringValueSafe(json.optString("initiatorId"));
        if (participantIdFromStringValueSafe == null) {
            return null;
        }
        return new CallAsrInfo(participantIdFromStringValueSafe, JSONExtensionsKt.optLongOrNull(json, "movieId"));
    }

    public final CallAsrInfo parseRecordInfoFromParent(JSONObject parent, String key) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!parent.has(key)) {
                return null;
            }
            JSONObject jSONObject = parent.getJSONObject(key);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            return parse(jSONObject);
        } catch (JSONException e) {
            this.a.logException("AsrParser", "Can't parse record info from parent", e);
            return null;
        }
    }

    public final StartAsrRecord parseStartNotification(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            JSONObject jSONObject = notification.getJSONObject("asrInfo");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            CallAsrInfo callAsrInfo = parse(jSONObject);
            if (callAsrInfo == null) {
                return null;
            }
            return new StartAsrRecord(this.b.parseRoomIdUnsafe(notification), callAsrInfo);
        } catch (JSONException e) {
            this.a.logException("AsrParser", "Can't parse record start info", e);
            return null;
        }
    }

    public final StopAsrRecord parseStopNotification(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            return new StopAsrRecord(this.b.parseRoomIdUnsafe(notification));
        } catch (JSONException e) {
            this.a.logException("AsrParser", "Can't parse record stop info", e);
            return null;
        }
    }
}
