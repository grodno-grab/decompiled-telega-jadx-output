package ru.ok.android.webrtc.signaling.participant.model;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParamsList;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingParticipantListChunk {
    public final boolean a;
    public final int b;
    public final int c;
    public final ParticipantAddOrUpdateParamsList d;

    public SignalingParticipantListChunk(boolean z, int i, int i2, ParticipantAddOrUpdateParamsList participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = participants;
    }

    public final ParticipantAddOrUpdateParamsList getParticipants() {
        return this.d;
    }
}
