package ru.ok.android.webrtc;

import java.util.Map;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface DelayedVideoRendererSource {
    Map getRemoteVideoRenderers(CallParticipant.ParticipantId participantId);

    boolean isEnabled();
}
