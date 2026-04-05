package ru.ok.android.webrtc.protocol.screenshare.recv;

import org.webrtc.VideoFrame;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface ParticipantRendererCollection {
    void deliverScreenCaptureFrame(CallParticipant.ParticipantId participantId, VideoFrame videoFrame);
}
