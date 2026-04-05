package ru.ok.android.externcalls.sdk.video;

import java.util.List;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: compiled from: VideoRenderManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface VideoRenderManager {
    CallOpenGLRenderer getCallRenderer();

    void setRenderers(ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKey, List list);
}
