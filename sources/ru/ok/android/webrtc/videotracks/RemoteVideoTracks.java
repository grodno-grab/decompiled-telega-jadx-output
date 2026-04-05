package ru.ok.android.webrtc.videotracks;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import org.webrtc.MediaStream;
import org.webrtc.RtpReceiver;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.screenshare.recv.ParticipantRendererCollection;
import ru.ok.android.webrtc.utils.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RemoteVideoTracks implements ParticipantRendererCollection {
    public final Executor a;
    public final RTCLog b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Listener d;
    public final MappingProcessor e;

    public interface Executor {
        void execute(String str, Runnable runnable);

        void executeWithPeerConnection(String str, Consumer consumer);
    }

    public interface Listener {
        void onPeerConnectionRemoteVideoTrackAdded(String str);
    }

    public RemoteVideoTracks(Executor executor, RTCLog rTCLog, Listener listener, MappingProcessor mappingProcessor, CallParams callParams) {
        this.a = executor;
        this.b = rTCLog;
        this.d = listener;
        this.e = mappingProcessor;
    }

    public abstract void clearRemoteVideoRenderers();

    public abstract void clearRemoteVideoRenderersForParticipant(String str, CallParticipant.ParticipantId participantId);

    public void close() {
        this.c.removeCallbacksAndMessages(null);
    }

    public abstract void handleVideoTracks(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr);

    public abstract void setRemoteVideoRenderers(String str, CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list);
}
