package ru.ok.android.webrtc;

import java.util.Collections;
import java.util.Map;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements DelayedVideoRendererSource {
    public final /* synthetic */ Call a;

    public i(Call call) {
        this.a = call;
    }

    @Override // ru.ok.android.webrtc.DelayedVideoRendererSource
    public final Map getRemoteVideoRenderers(CallParticipant.ParticipantId participantId) {
        DelayedVideoRendererSource delayedVideoRendererSource = this.a.j0;
        return delayedVideoRendererSource != null ? delayedVideoRendererSource.getRemoteVideoRenderers(participantId) : Collections.EMPTY_MAP;
    }

    @Override // ru.ok.android.webrtc.DelayedVideoRendererSource
    public final boolean isEnabled() {
        return this.a.j0 != null;
    }
}
