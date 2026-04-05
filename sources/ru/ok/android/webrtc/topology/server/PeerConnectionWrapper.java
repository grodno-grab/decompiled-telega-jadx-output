package ru.ok.android.webrtc.topology.server;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import org.webrtc.StatsObserver;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.visible.VisibleParticipants;
import ru.ok.android.webrtc.protocol.RtcCommandExecutor;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public interface PeerConnectionWrapper {
    void clearRemoteVideoRenderersForParticipantId(CallParticipant.ParticipantId participantId);

    RtcCommandExecutor getCommandExecutor();

    Map getScreenshareRecvStats();

    void getStats(StatsObserver statsObserver);

    void getStats(StatsCallback statsCallback);

    void handleConnectivityControlTimeout();

    void handleConsumerAnsweredNotify(JSONObject jSONObject);

    void handleMediaSettingsChanged(MutableMediaSettings mutableMediaSettings);

    void handleProducerUpdatedNotify(JSONObject jSONObject);

    void handleTopologyStateChanged(boolean z);

    void onPeerVideoSettingsChange(PeerVideoSettings peerVideoSettings);

    void onVideoQualityUpdate(VideoQualityUpdate videoQualityUpdate);

    void onVisibleSetChanged(VisibleParticipants visibleParticipants);

    void release();

    void setAsrEnabled(boolean z);

    void setRemoteVideoRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list);
}
