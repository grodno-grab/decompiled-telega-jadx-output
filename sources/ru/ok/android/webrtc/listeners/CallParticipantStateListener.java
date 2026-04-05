package ru.ok.android.webrtc.listeners;

import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface CallParticipantStateListener {
    void onStateChanged(CallParticipant.ParticipantId participantId, CallParticipant.ParticipantState participantState);
}
