package ru.ok.android.webrtc.topology.server;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;
import org.webrtc.StatsObserver;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.PeerConnectionClient;
import ru.ok.android.webrtc.animoji.util.AnimojiChannelBehavior;
import ru.ok.android.webrtc.asr_online.data_channels.AsrOnlineReceiver$Listener;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.visible.VisibleParticipants;
import ru.ok.android.webrtc.protocol.RtcCommandExecutor;
import ru.ok.android.webrtc.protocol.RtcNotificationReceiver;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.stat.NegotiationError;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.topology.server.ServerCallTopology;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public class UnifiedPeerConnection extends PeerConnectionWrapperBase implements PeerConnectionWrapper, PeerConnectionClient.EventListener, Call.PeerConnectionEventListener {
    public final Call.PeerConnectionEventListener A;
    public final boolean q;
    public final PeerConnectionClient.Builder r;
    public volatile PeerConnectionClient s;
    public SessionDescription t;
    public boolean u;
    public String v;
    public final CopyOnWriteArraySet w;
    public MutableMediaSettings x;
    public final CallTopology.EventListener y;
    public final boolean z;

    public UnifiedPeerConnection(ServerCallTopology.Builder builder, ServerCallTopology serverCallTopology) {
        super(builder, serverCallTopology);
        this.w = new CopyOnWriteArraySet();
        this.y = builder.B;
        this.q = builder.s;
        this.z = builder.skipRequestReallocEnabled();
        this.A = builder.C;
        this.r = new PeerConnectionClient.Builder().setSharedPeerConnectionFactory(this.i).setLocalMediaStreamSource(builder.b).setSchema(0).setExecutor(builder.d).setContext(builder.e).setRtcStat(this.e).setRtcLog(this.f).setCommandExecutorEnabled(true).setNotificationsReceiverEnabled(true).setCallParams(this.a).setDataChannelScreenshareRecvEnabled(this.a.isDataChannelScreenshareRecvEnabled()).setDataChannelScreenshareSendEnabled(this.a.isDataChannelScreenshareSendEnabled()).setVideoTracksCountEnabled(this.a.isVideoTracksCountEnabled()).setMappingProcessor(builder.t).setWebRTCCodecFilteringEnabled(builder.m.isWebRTCCodecFilteringEnabled()).setWebRTCAudioCodecs(builder.m.getWebRTCAudioCodecs()).setWebRTCVideoCodecs(builder.m.getWebRTCVideoCodecs()).setAnimojiSender(builder.u.makeSender(Integer.valueOf(builder.m.getAnimojiDataChannelVersion()))).setAnimojiReceiver(builder.u.makeReceiver()).setAnimojiChannelBehavior(AnimojiChannelBehavior.CREATE_SENDRECV).setDtxDisabled(this.a.getExperiments().isDtxDisabled()).setNonOpusRemovalEnabled(this.a.getExperiments().isNonOpusRemovalEnabled()).setDREDEnabled(PeerConnectionClient.isOpusDREDEnabled(false)).setRedEnabled(PeerConnectionClient.isREDEnabledServer()).setScreenshareFirstFrameStat(builder.x).setDataChannelAsrRecvEnabled(builder.m.isAsrOnlineEnabled()).setSuspendBelowMinBitrate(builder.y).setAudioJitterBufferMaxPackets(builder.m.getExperiments().getAudioJitterBufferMaxPackets()).setTimeProvider(builder.z).setScreenCapturePermissionProvider(builder.A).setPeerConnectionEventListener(this);
        allocProducer();
        updatePeerVideoSettings();
    }

    public void allocProducer() {
        this.s = this.r.setAsrEnabled(this.u).build();
        this.s.setEventListener(this);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.s.getCommandExecutor().addListener((RtcCommandExecutor.Listener) obj);
        }
        ArrayList arrayList2 = this.c;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            this.s.getNotificationReceiver().addListener((RtcNotificationReceiver.Listener) obj2);
        }
        ArrayList arrayList3 = this.d;
        int size3 = arrayList3.size();
        while (i < size3) {
            Object obj3 = arrayList3.get(i);
            i++;
            AsrOnlineReceiver$Listener asrOnlineReceiver$Listener = (AsrOnlineReceiver$Listener) obj3;
            if (this.s.getAsrOnlineReceiver() != null) {
                this.s.getAsrOnlineReceiver().addListener(asrOnlineReceiver$Listener);
            }
        }
        this.s.createPeerConnectionFactory();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void clearRemoteVideoRenderersForParticipantId(CallParticipant.ParticipantId participantId) {
        if (this.s.isReady()) {
            this.s.clearRemoteVideoRenderersForParticipant(SignalingProtocol.trackIdFromParticipantId(participantId), participantId);
        }
    }

    public void deallocProducer() {
        this.s.setEventListener(null);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.s.getCommandExecutor().removeListener((RtcCommandExecutor.Listener) obj);
        }
        ArrayList arrayList2 = this.c;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            this.s.getNotificationReceiver().removeListener((RtcNotificationReceiver.Listener) obj2);
        }
        ArrayList arrayList3 = this.d;
        int size3 = arrayList3.size();
        while (i < size3) {
            Object obj3 = arrayList3.get(i);
            i++;
            AsrOnlineReceiver$Listener asrOnlineReceiver$Listener = (AsrOnlineReceiver$Listener) obj3;
            if (this.s.getAsrOnlineReceiver() != null) {
                this.s.getAsrOnlineReceiver().removeListener(asrOnlineReceiver$Listener);
            }
        }
        this.s.close();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public RtcCommandExecutor getCommandExecutor() {
        return this.s.getCommandExecutor();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public Map getScreenshareRecvStats() {
        return this.s.getScreenshareRecvStats();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void getStats(StatsObserver statsObserver) {
        if (this.s != null) {
            this.s.getStats(statsObserver);
        }
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapperBase
    public String getTag() {
        return "UnifiedPeerConnection";
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void handleConnectivityControlTimeout() {
        if (this.s.getIceConnectionState() != PeerConnection.IceConnectionState.CONNECTED) {
            MiscHelper.logCallSpecError(this.e, "SERVER_CONNECTION_TIMEOUT", "in", "server");
        }
        updatePeerVideoSettings();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void handleConsumerAnsweredNotify(JSONObject jSONObject) {
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void handleMediaSettingsChanged(MutableMediaSettings mutableMediaSettings) {
        this.s.applyMediaSettings(mutableMediaSettings);
        this.x = mutableMediaSettings;
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void handleProducerUpdatedNotify(JSONObject jSONObject) throws JSONException {
        trace("handleProducerUpdatedNotify, " + this + " " + jSONObject);
        String string = jSONObject.getString("sessionId");
        if (this.w.contains(string)) {
            warn("producer-updated contains expired sessionId: " + string);
            return;
        }
        String string2 = jSONObject.getString("description");
        SessionDescription sessionDescription = new SessionDescription(SessionDescription.Type.OFFER, string2);
        extractSsrcs(string2);
        String str = this.v;
        this.v = string;
        if (str != null && !str.equals(string)) {
            this.w.add(str);
            warn(this.s + " is JUST RECREATED, postpone set remote " + sessionDescription.type.canonicalForm() + " to it");
            this.t = sessionDescription;
            deallocProducer();
            allocProducer();
            updatePeerVideoSettings();
            this.i.disableHWVPX();
            if (this.s.isReady()) {
                return;
            }
            this.s.createPeerConnection(this.a.getShouldCircumventCallBlock() ? this.m.getIceServers() : Collections.EMPTY_LIST);
            return;
        }
        if (this.s.isStable() && this.t != null) {
            warn("producer is stable but offerForProducer exists");
            this.t = null;
        }
        if (this.s.isStable()) {
            debug("set remote sdp=" + sessionDescription.type.canonicalForm() + " to " + this.s);
            this.s.setRemoteDescription(sessionDescription);
            return;
        }
        warn(this.s + " is NOT STABLE, postpone set remote " + sessionDescription.type.canonicalForm() + " to it");
        this.t = sessionDescription;
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void handleTopologyStateChanged(boolean z) {
        if (z) {
            if (this.q) {
                sendRequestRealloc();
            } else {
                sendRequestAllocConsumer(null);
            }
            if (this.s.isReady()) {
                return;
            }
            this.i.disableHWVPX();
            if (this.s.isReady()) {
                return;
            }
            this.s.createPeerConnection(this.a.getShouldCircumventCallBlock() ? this.m.getIceServers() : Collections.EMPTY_LIST);
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onIceRestart() {
        Call.PeerConnectionEventListener peerConnectionEventListener = this.A;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onIceRestart();
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onNegotiationError(NegotiationError negotiationError) {
        String str = (negotiationError.getType() == NegotiationError.Type.CREATE_ANSWER || negotiationError.getType() == NegotiationError.Type.CREATE_OFFER) ? "server.topology.create.sdp.failed" : "server.topology.set.sdp.failed";
        this.f.reportException("UnifiedPeerConnection", str, new Exception(str));
        Call.PeerConnectionEventListener peerConnectionEventListener = this.A;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onNegotiationError(negotiationError);
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionCreated(PeerConnectionClient peerConnectionClient) {
        if (this.s.isReady()) {
            this.m.onAllPeerConnectionsReady();
        }
        if (this.s.isStable() && this.t != null) {
            if (!this.z) {
                debug("apply postponed remote sdp=" + this.t.type.canonicalForm() + " to just created " + peerConnectionClient);
                this.s.setRemoteDescription(this.t);
                this.t = null;
            } else if (this.s.isSetRemoteDescriptionNeeded()) {
                debug("apply postponed remote sdp=" + this.t.type.canonicalForm() + " to just created " + peerConnectionClient);
                this.s.setRemoteDescription(this.t);
            }
        }
        this.s.applyMediaSettings(this.x);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionIceConnectionChange(PeerConnectionClient peerConnectionClient, PeerConnection.IceConnectionState iceConnectionState) {
        trace("onPeerConnectionIceConnectionChange, " + peerConnectionClient + " state=" + iceConnectionState);
        if (this.m.isActive()) {
            if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
                this.w.add(this.v);
                sendRequestRealloc();
            }
            this.m.dispatchTopologyIceConnectionChange(iceConnectionState);
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionLocalDescription(PeerConnectionClient peerConnectionClient, SessionDescription sessionDescription) {
        if (sessionDescription.type == SessionDescription.Type.ANSWER) {
            sendRequestAcceptProducer(sessionDescription, this.v);
        } else {
            this.f.reportException("UnifiedPeerConnection", "server.topology.producer.create.local.sdp", new Exception("answer.expected"));
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionRemoteDescription(PeerConnectionClient peerConnectionClient, SessionDescription sessionDescription) {
        if (sessionDescription.type == SessionDescription.Type.OFFER) {
            if (peerConnectionClient.isStable()) {
                throw new IllegalStateException();
            }
            this.s.createAnswer();
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionSignalingState(PeerConnectionClient peerConnectionClient, PeerConnection.SignalingState signalingState) {
        if (signalingState == PeerConnection.SignalingState.STABLE && this.t != null && this.s.isReady()) {
            if (!this.z) {
                debug("apply postponed remote sdp=" + this.t.type.canonicalForm() + " to " + peerConnectionClient);
                this.s.setRemoteDescription(this.t);
                this.t = null;
                return;
            }
            if (this.s.isSetRemoteDescriptionNeeded()) {
                debug("apply postponed remote sdp=" + this.t.type.canonicalForm() + " to " + peerConnectionClient);
                this.s.setRemoteDescription(this.t);
            }
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onPeerConnectionStateChanged(PeerConnection.PeerConnectionState peerConnectionState) {
        Call.PeerConnectionEventListener peerConnectionEventListener = this.A;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onPeerConnectionStateChanged(peerConnectionState);
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
        Call.PeerConnectionEventListener peerConnectionEventListener = this.A;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onSelectedCandidatePairChanged(candidatePairChangeEvent);
        }
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void onVisibleSetChanged(VisibleParticipants visibleParticipants) {
        this.s.onVisibleSetChanged(visibleParticipants);
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void release() {
        deallocProducer();
        this.s.release();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void setAsrEnabled(boolean z) {
        this.u = z;
        this.s.setAsrEnabled(this.u);
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void setRemoteVideoRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        if (this.s.isReady()) {
            this.s.setRemoteVideoRenderers(SignalingProtocol.trackIdFromParticipantId(callVideoTrackParticipantKey.getParticipantId()), callVideoTrackParticipantKey, list);
        }
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapperBase
    public void updatePeerVideoSettings() {
        if (this.s != null) {
            this.s.setPeerVideoSettings(this.n);
        }
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapperBase
    public void updateVideoQuality(VideoQualityUpdate videoQualityUpdate) {
        if (this.s != null) {
            this.s.updateVideoQuality(videoQualityUpdate);
        }
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void getStats(StatsCallback statsCallback) {
        if (this.s != null) {
            this.s.getStats(statsCallback);
        }
    }
}
