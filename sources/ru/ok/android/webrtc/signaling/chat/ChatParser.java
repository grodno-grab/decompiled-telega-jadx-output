package ru.ok.android.webrtc.signaling.chat;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.chat.message.InboundMessage;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatParser {
    public final RTCLog a;

    public ChatParser(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    public final InboundMessage parseChatMessageFromParent(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            CallParticipant.ParticipantId participantIdExtractParticipantIdFromAny = SignalingProtocol.extractParticipantIdFromAny(json);
            Intrinsics.checkNotNullExpressionValue(participantIdExtractParticipantIdFromAny, "extractParticipantIdFromAny(...)");
            String string = json.getString("message");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new InboundMessage(participantIdExtractParticipantIdFromAny, string, json.getBoolean("direct"));
        } catch (JSONException e) {
            this.a.logException("ChatParser", "Can't parse chat message", e);
            return null;
        }
    }
}
