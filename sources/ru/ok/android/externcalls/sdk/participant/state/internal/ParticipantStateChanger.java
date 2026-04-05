package ru.ok.android.externcalls.sdk.participant.state.internal;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;

/* JADX INFO: compiled from: ParticipantStateChanger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantStateChanger {
    private final SignalingProvider signalingProvider;

    public ParticipantStateChanger(SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.signalingProvider = signalingProvider;
    }

    public final void changeMyState(Map newState, Signaling.Listener listener, Signaling.Listener listener2) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        Signaling signaling = this.signalingProvider.getSignaling();
        if (signaling == null) {
            return;
        }
        signaling.send(SignalingProtocol.createChangeParticipantState(newState, null), listener, listener2);
    }

    public final void changeParticipantState(CallParticipant.ParticipantId participantId, Map newState, Signaling.Listener listener, Signaling.Listener listener2) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Signaling signaling = this.signalingProvider.getSignaling();
        if (signaling == null) {
            return;
        }
        signaling.send(SignalingProtocol.createChangeParticipantState(newState, participantId), listener, listener2);
    }
}
