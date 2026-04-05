package ru.ok.android.webrtc.connection;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;

/* JADX INFO: loaded from: classes5.dex */
public final class BadConnectionSignaling {
    public static final BadConnectionSignaling INSTANCE = new BadConnectionSignaling();

    public static final SignalingCommand createBadNetMessage(boolean z, CallParticipant.ParticipantId participantId) {
        try {
            SignalingCommand signalingCommandCreateCustomData = SignalingProtocol.createCustomData(participantId, new JSONObject().put("sdk", new JSONObject().put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, "bad-net").put("value", z)));
            Intrinsics.checkNotNull(signalingCommandCreateCustomData);
            return signalingCommandCreateCustomData;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static final SignalingCommand createBadNetMessage(CallParticipant.ParticipantId participantId, double d, double d2, double d3) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, "bad-net").put("loss", d2).put("rtt", d);
            if (!Double.isInfinite(d3) && !Double.isNaN(d3)) {
                jSONObjectPut.put("bitrate", d3);
            }
            SignalingCommand signalingCommandCreateCustomData = SignalingProtocol.createCustomData(participantId, new JSONObject().put("sdk", jSONObjectPut));
            Intrinsics.checkNotNull(signalingCommandCreateCustomData);
            return signalingCommandCreateCustomData;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
