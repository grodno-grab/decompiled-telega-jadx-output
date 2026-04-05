package ru.ok.android.webrtc.topology.server.layout;

import java.util.List;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface DisplayLayouts {
    List getLatestDisplayLayouts();

    void removeDisplayLayoutsForParticipant(CallParticipant.ParticipantId participantId);

    void resendLatestDisplayLayouts();

    void updateDisplayLayouts(List list);
}
