package ru.ok.android.webrtc.signaling.record.event;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingRecordStopEvent {
    public final SessionRoomId a;
    public final CallParticipant.ParticipantId b;
    public final Long c;

    public SignalingRecordStopEvent(SessionRoomId sessionRoomId, CallParticipant.ParticipantId participantId, Long l) {
        Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
        this.a = sessionRoomId;
        this.b = participantId;
        this.c = l;
    }

    public final CallParticipant.ParticipantId getParticipant() {
        return this.b;
    }

    public final SessionRoomId getSessionRoomId() {
        return this.a;
    }
}
