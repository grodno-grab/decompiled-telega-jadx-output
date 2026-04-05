package ru.ok.android.webrtc.animoji.stats;

import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface AnimojiStatHandle {
    void onDispatchBgColor(CallParticipant.ParticipantId participantId);

    void onDispatchLandmarks(CallParticipant.ParticipantId participantId);

    void onLandmarksSenderCreated();

    void onMlParams(Boolean bool, String str);

    void onReceiverBytesReceived(int i);

    void onReceiverCreated();

    void onReceiverPackageReceived();

    void onRenderResolutionChanged(CallParticipant.ParticipantId participantId, int i, int i2);

    void onSenderBytesSend(int i);

    void onSenderPackageDropped();

    void onSenderPackageQueued();

    void onSenderPackageSent();
}
