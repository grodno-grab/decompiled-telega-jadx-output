package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface CallContactCallListener {

    public static final class DecorativeParticipantIdChanged {
        public final CallParticipant.ParticipantId a;
        public final CallExternalId b;

        public DecorativeParticipantIdChanged(CallParticipant.ParticipantId originalParticipantId, CallExternalId decorativeExternalParticipantId) {
            Intrinsics.checkNotNullParameter(originalParticipantId, "originalParticipantId");
            Intrinsics.checkNotNullParameter(decorativeExternalParticipantId, "decorativeExternalParticipantId");
            this.a = originalParticipantId;
            this.b = decorativeExternalParticipantId;
        }

        public final CallParticipant.ParticipantId getOriginalParticipantId() {
            return this.a;
        }
    }

    void onDecorativeParticipantIdChanged(DecorativeParticipantIdChanged decorativeParticipantIdChanged);
}
