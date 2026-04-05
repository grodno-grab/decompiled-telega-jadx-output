package ru.ok.android.webrtc.signaling.contactcall;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.contactcall.event.SignalingDecorativeIdChangedEvent;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class ContactCallParser {
    public static final Companion Companion = new Companion(null);
    public final RTCLog a;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public ContactCallParser(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    public final SignalingDecorativeIdChangedEvent parseChangedDecorativeId(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            CallExternalId callExternalIdCreateExternalIdFromParent = notification.has("decorativeExternalParticipantId") ? SignalingProtocol.createExternalIdFromParent(notification) : null;
            CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(notification.getString("participantId"));
            Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "let(...)");
            String strOptStringOrNull = JSONExtensionsKt.optStringOrNull(notification, "decorativeParticipantId");
            return new SignalingDecorativeIdChangedEvent(participantIdFromStringValue, strOptStringOrNull != null ? CallParticipant.ParticipantId.fromStringValue(strOptStringOrNull) : null, callExternalIdCreateExternalIdFromParent);
        } catch (JSONException e) {
            this.a.logException("ContactCallParser", "Can't parse decorative-id-changed info", e);
            return null;
        }
    }
}
