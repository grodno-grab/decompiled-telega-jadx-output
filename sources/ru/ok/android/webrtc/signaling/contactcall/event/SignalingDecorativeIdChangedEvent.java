package ru.ok.android.webrtc.signaling.contactcall.event;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingDecorativeIdChangedEvent {
    public final CallParticipant.ParticipantId a;
    public final CallParticipant.ParticipantId b;
    public final CallExternalId c;

    public SignalingDecorativeIdChangedEvent(CallParticipant.ParticipantId participantId, CallParticipant.ParticipantId participantId2, CallExternalId callExternalId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        this.a = participantId;
        this.b = participantId2;
        this.c = callExternalId;
    }

    public final CallExternalId getDecorativeExternalParticipantId() {
        return this.c;
    }

    public final CallParticipant.ParticipantId getParticipantId() {
        return this.a;
    }
}
