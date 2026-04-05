package ru.ok.android.webrtc.topology.server;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.EglBase;
import org.webrtc.PeerConnection;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.DelayedVideoRendererSource;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.PeerConnectionClient;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.StatKeys;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.asr_online.data_channels.AsrOnlineReceiver$Listener;
import ru.ok.android.webrtc.codecs.CodecListEstimator;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener;
import ru.ok.android.webrtc.listeners.collection.CallListenersCollection;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptationController;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.visible.VisibleParticipantsFactory;
import ru.ok.android.webrtc.protocol.RtcCommand;
import ru.ok.android.webrtc.protocol.RtcCommandExecutor;
import ru.ok.android.webrtc.protocol.RtcCommandOnSuccessListener;
import ru.ok.android.webrtc.protocol.RtcNotificationReceiver;
import ru.ok.android.webrtc.protocol.RtcResponse;
import ru.ok.android.webrtc.protocol.commands.ReportNetworkStatCommand;
import ru.ok.android.webrtc.protocol.commands.ReportPerfStatCommand;
import ru.ok.android.webrtc.protocol.commands.ReportPerfStatResponse;
import ru.ok.android.webrtc.protocol.commands.RequestAsrCommand;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.stat.data.FirstDataStat;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.rtc.Ssrc;
import ru.ok.android.webrtc.stat.rtc.SsrcUtils;
import ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.topology.StatsObserver;
import ru.ok.android.webrtc.topology.server.layout.DiffDisplayLayouts;
import ru.ok.android.webrtc.utils.PreferencesHelper;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public final class ServerCallTopology extends CallTopology implements Signaling.Listener {
    public final UnifiedPeerConnection A;
    public final VisibleParticipantsFactory B;
    public final DiffDisplayLayouts C;
    public final PreferencesHelper v;
    public final DelayedVideoRendererSource w;
    public final Signaling x;
    public long y;
    public long z;

    public static final class Builder {
        public ScreenCapturePermissionProvider A;
        public CallTopology.EventListener B;
        public Call.PeerConnectionEventListener C;
        public SharedPeerConnectionFactory a;
        public LocalMediaStreamSource b;
        public DelayedVideoRendererSource c;
        public ExecutorService d;
        public Context e;
        public EglBase f;
        public MutableMediaSettings g;
        public CallParticipants h;
        public Signaling i;
        public CallParams m;
        public CodecListEstimator n;
        public RTCLog o;
        public RTCStatistics p;
        public FirstDataStat q;
        public PreferencesHelper r;
        public MappingProcessor t;
        public AnimojiCore u;
        public CallListenersCollection v;
        public MediaAdaptationController w;
        public ScreenshareFirstFrameStat x;
        public TimeProvider z;
        public final ArrayList j = new ArrayList();
        public final ArrayList k = new ArrayList();
        public final ArrayList l = new ArrayList();
        public boolean s = false;
        public boolean y = true;
        public boolean D = false;

        public Builder addAsrPackageListener(AsrOnlineReceiver$Listener asrOnlineReceiver$Listener) {
            this.l.add(asrOnlineReceiver$Listener);
            return this;
        }

        public Builder addCommandsListener(RtcCommandExecutor.Listener listener) {
            this.j.add(listener);
            return this;
        }

        public Builder addNotificationsListener(RtcNotificationReceiver.Listener listener) {
            this.k.add(listener);
            return this;
        }

        public ServerCallTopology build() {
            if (this.e == null || this.h == null || this.g == null || this.i == null || this.m == null || this.o == null || this.p == null || this.f == null || this.c == null || this.b == null || this.t == null || this.v == null || this.z == null) {
                throw new IllegalStateException();
            }
            return new ServerCallTopology(this);
        }

        public Builder setAnimojiCore(AnimojiCore animojiCore) {
            this.u = animojiCore;
            return this;
        }

        public Builder setCallListenersCollection(CallListenersCollection callListenersCollection) {
            this.v = callListenersCollection;
            return this;
        }

        public Builder setCallParams(CallParams callParams) {
            this.m = callParams;
            return this;
        }

        public Builder setCallParticipants(CallParticipants callParticipants) {
            this.h = callParticipants;
            return this;
        }

        public Builder setCodecListEstimator(CodecListEstimator codecListEstimator) {
            this.n = codecListEstimator;
            return this;
        }

        public Builder setContext(Context context) {
            this.e = context;
            return this;
        }

        public Builder setEglBase(EglBase eglBase) {
            this.f = eglBase;
            return this;
        }

        public Builder setEventListener(CallTopology.EventListener eventListener) {
            this.B = eventListener;
            return this;
        }

        public Builder setExecuterService(ExecutorService executorService) {
            this.d = executorService;
            return this;
        }

        public Builder setFirstDataStat(FirstDataStat firstDataStat) {
            this.q = firstDataStat;
            return this;
        }

        public Builder setLocalMediaStreamSource(LocalMediaStreamSource localMediaStreamSource) {
            this.b = localMediaStreamSource;
            return this;
        }

        public Builder setMappingProcessor(MappingProcessor mappingProcessor) {
            this.t = mappingProcessor;
            return this;
        }

        public Builder setMediaAdaptationController(MediaAdaptationController mediaAdaptationController) {
            this.w = mediaAdaptationController;
            return this;
        }

        public Builder setMediaSettings(MutableMediaSettings mutableMediaSettings) {
            this.g = mutableMediaSettings;
            return this;
        }

        public Builder setPeerConnectionEventListener(Call.PeerConnectionEventListener peerConnectionEventListener) {
            this.C = peerConnectionEventListener;
            return this;
        }

        public Builder setPreferencesHelper(PreferencesHelper preferencesHelper) {
            this.r = preferencesHelper;
            return this;
        }

        public Builder setRestart(boolean z) {
            this.s = z;
            return this;
        }

        public Builder setRtcLogger(RTCLog rTCLog) {
            this.o = rTCLog;
            return this;
        }

        public Builder setRtcStatistics(RTCStatistics rTCStatistics) {
            this.p = rTCStatistics;
            return this;
        }

        public Builder setScreenCapturePermissionProvider(ScreenCapturePermissionProvider screenCapturePermissionProvider) {
            this.A = screenCapturePermissionProvider;
            return this;
        }

        public Builder setScreenshareFirstFrameStat(ScreenshareFirstFrameStat screenshareFirstFrameStat) {
            this.x = screenshareFirstFrameStat;
            return this;
        }

        public Builder setSharedPeerConnectionFactory(SharedPeerConnectionFactory sharedPeerConnectionFactory) {
            this.a = sharedPeerConnectionFactory;
            return this;
        }

        public Builder setSignaling(Signaling signaling) {
            this.i = signaling;
            return this;
        }

        public Builder setSkipRequestReallocEnabled(boolean z) {
            this.D = z;
            return this;
        }

        public Builder setSuspendBelowMinBitrate(Boolean bool) {
            this.y = bool.booleanValue();
            return this;
        }

        public Builder setTimeProvider(TimeProvider timeProvider) {
            this.z = timeProvider;
            return this;
        }

        public Builder setVideoRendererSource(DelayedVideoRendererSource delayedVideoRendererSource) {
            this.c = delayedVideoRendererSource;
            return this;
        }

        public boolean skipRequestReallocEnabled() {
            return this.D;
        }
    }

    public ServerCallTopology(Builder builder) {
        super(builder.h, builder.g, builder.m, builder.o, builder.p, builder.q, builder.b, builder.v, builder.w, builder.A, builder.z);
        trace(this + " ctor");
        Signaling signaling = builder.i;
        this.x = signaling;
        this.w = builder.c;
        this.v = builder.r;
        this.n = builder.B;
        signaling.addNotificationListener(this);
        this.B = new VisibleParticipantsFactory();
        UnifiedPeerConnection unifiedPeerConnection = new UnifiedPeerConnection(builder, this);
        this.A = unifiedPeerConnection;
        this.C = new DiffDisplayLayouts(builder.o, unifiedPeerConnection);
    }

    public final /* synthetic */ void a() {
        if (isActive()) {
            this.A.handleConnectivityControlTimeout();
        }
    }

    public void dispatchPeerConnectionAudioTrackAddEvent(PeerConnectionClient peerConnectionClient, String str) {
        if (str == null || !str.endsWith("audio-mix") || this.n == null) {
            return;
        }
        debug("audio-mix enabled");
    }

    public void dispatchPeerConnectionRemoteVideoTrackAdded(PeerConnectionClient peerConnectionClient, String str) {
        trace("onPeerConnectionRemoteVideoTrackAdded, " + this + ", client=" + peerConnectionClient + ", track=" + str);
        CallParticipant.ParticipantId participantIdParticipantIdFromVideoTrackId = SignalingProtocol.participantIdFromVideoTrackId(str);
        CallParticipant participant = participantIdParticipantIdFromVideoTrackId != null ? getParticipant(participantIdParticipantIdFromVideoTrackId) : null;
        if (participant == null || participant.getParticipantId() == null) {
            error("Cant find participant  for " + str + " video track, " + peerConnectionClient);
            return;
        }
        CallParticipant.ParticipantId participantId = participant.getParticipantId();
        if (this.w.isEnabled()) {
            Map remoteVideoRenderers = this.w.getRemoteVideoRenderers(participantId);
            for (CallVideoTrackParticipantKey callVideoTrackParticipantKey : remoteVideoRenderers.keySet()) {
                List list = (List) remoteVideoRenderers.get(callVideoTrackParticipantKey);
                if (list != null) {
                    peerConnectionClient.setRemoteVideoRenderers(str, callVideoTrackParticipantKey, list);
                }
            }
        }
        CallTopology.EventListener eventListener = this.n;
        if (eventListener != null) {
            eventListener.onTopologyRemoteVideoTrackAdded(this, participant, str);
        }
    }

    public void dispatchTopologyIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
        CallTopology.EventListener eventListener = this.n;
        if (eventListener != null) {
            eventListener.onTopologyIceConnectionChange(this, iceConnectionState);
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Runnable getConnectivityControlRunnable() {
        if (this.d.getTimeouts().getNoPeerConnectionTimeoutMs() > 0) {
            return new Runnable() { // from class: ru.ok.android.webrtc.topology.server.ServerCallTopology$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            };
        }
        return null;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Topology getIdentity() {
        return Topology.SERVER;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Map getScreenshareRecvStats() {
        return this.A.getScreenshareRecvStats();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void getStats(final StatsObserver statsObserver) {
        this.A.getStats(new org.webrtc.StatsObserver() { // from class: ru.ok.android.webrtc.topology.server.ServerCallTopology$$ExternalSyntheticLambda1
            @Override // org.webrtc.StatsObserver
            public final void onComplete(StatsReport[] statsReportArr) {
                this.f$0.a(statsObserver, statsReportArr);
            }
        });
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public String getTag() {
        return "ServerCallTopology";
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void handleStateChanged(int i) {
        trace("handleStateChanged, " + this + ", state = " + CallTopology.getStateAsString(i));
        if (!isActive()) {
            warn("disable processing signaling replies in " + CallTopology.getStateAsString(i) + " state");
            this.x.removeNotificationListener(this);
            return;
        }
        debug("enable processing signaling replies in " + CallTopology.getStateAsString(i) + " state");
        this.x.addNotificationListener(this);
        this.e.log(StatKeys.app_event, "rtc.disable.hw.vpx", (String) null);
        this.A.handleTopologyStateChanged(isActive());
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantUpdated(CallActiveSessionRoomParticipantsListener.UpdatedParams updatedParams) {
        onActiveParticipantsRemoved(new CallActiveSessionRoomParticipantsListener.RemovedParams(updatedParams.getOldParticipants(), Collections.EMPTY_LIST, updatedParams.getMe()));
        onActiveParticipantsAdded(new CallActiveSessionRoomParticipantsListener.AddedParams(updatedParams.getNewParticipants(), updatedParams.getNewParticipants(), updatedParams.getMe()));
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsAdded(CallActiveSessionRoomParticipantsListener.AddedParams addedParams) {
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsChanged(CallActiveSessionRoomParticipantsListener.ChangedParams changedParams) {
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsDeAnonimized(CallActiveSessionRoomParticipantsListener.DeAnonParams deAnonParams) {
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsRemoved(CallActiveSessionRoomParticipantsListener.RemovedParams removedParams) {
        trace("onCallParticipantsRemoved, " + removedParams.getRemovedParticipants().size());
        for (CallParticipant callParticipant : removedParams.getRemovedParticipants()) {
            CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
            if (participantId != null) {
                this.A.clearRemoteVideoRenderersForParticipantId(participantId);
            }
            CallParticipant.ParticipantId participantId2 = callParticipant.getParticipantId();
            if (participantId2 != null) {
                this.C.removeDisplayLayoutsForParticipant(participantId2);
            }
        }
    }

    public void onAllPeerConnectionsReady() {
        trace("resendDisplayLayouts, " + this);
        this.A.onVisibleSetChanged(this.B.createFromDisplayLayout(this.C.getLatestDisplayLayouts()));
        this.C.resendLatestDisplayLayouts();
        CallTopology.EventListener eventListener = this.n;
        if (eventListener != null) {
            eventListener.onTopologyCreated(this);
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.MutableMediaSettings.EventListener
    public void onMediaSettingsChanged(MutableMediaSettings mutableMediaSettings) {
        this.A.handleMediaSettingsChanged(mutableMediaSettings);
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
    public void onResponse(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("notification");
        if (!SignalingProtocol.isProducerUpdatedNotify(string)) {
            if (SignalingProtocol.isConsumerAnsweredNotify(string)) {
                this.A.handleConsumerAnsweredNotify(jSONObject);
                return;
            }
            return;
        }
        this.A.handleProducerUpdatedNotify(jSONObject);
        trace("resendDisplayLayouts, " + this);
        this.A.onVisibleSetChanged(this.B.createFromDisplayLayout(this.C.getLatestDisplayLayouts()));
        this.C.resendLatestDisplayLayouts();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener
    public void onVideoQualityUpdate(CallVideoQualityUpdateListener.VideoQualityUpdateParams videoQualityUpdateParams) {
        this.A.onVideoQualityUpdate(videoQualityUpdateParams.getData());
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void release() {
        warn(this + " release");
        this.a.removeCallbacksAndMessages(null);
        this.x.removeNotificationListener(this);
        this.A.release();
        super.release();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void reportNetworkStat(long j, long j2) {
        ReportNetworkStatCommand reportNetworkStatCommand = new ReportNetworkStatCommand(j, j2);
        this.d.getBadNetworkIndicatorConfig().getDebugLoggingConfig().log(this.f, "ServerCallTopology", "send report-network-stat: " + reportNetworkStatCommand);
        this.A.getCommandExecutor().execute(reportNetworkStatCommand);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void reportStats(RTCStat rTCStat) {
        List listIncomingVideo = SsrcUtils.incomingVideo(rTCStat.ssrcs);
        if (listIncomingVideo.isEmpty()) {
            return;
        }
        Ssrc.VideoRecv videoRecv = (Ssrc.VideoRecv) listIncomingVideo.get(0);
        CandidatePair candidatePairFirstActiveConnection = rTCStat.firstActiveConnection();
        if (candidatePairFirstActiveConnection != null) {
            List listSsrcForConnection = SsrcUtils.ssrcForConnection(listIncomingVideo, candidatePairFirstActiveConnection);
            if (!listSsrcForConnection.isEmpty()) {
                videoRecv = (Ssrc.VideoRecv) listSsrcForConnection.get(0);
            }
        }
        if (this.d.getDisablePerfReport()) {
            return;
        }
        long j = videoRecv.framesDecoded;
        if (j == this.y && videoRecv.framesReceived == this.z) {
            return;
        }
        long j2 = videoRecv.framesReceived;
        if (j2 <= 0 || j <= 0) {
            return;
        }
        this.y = j;
        this.z = j2;
        this.A.getCommandExecutor().execute(new ReportPerfStatCommand(j2, j), new RtcCommandOnSuccessListener() { // from class: ru.ok.android.webrtc.topology.server.ServerCallTopology$$ExternalSyntheticLambda3
            @Override // ru.ok.android.webrtc.protocol.RtcCommandOnSuccessListener
            public final void onRtcCommandSuccess(RtcCommand rtcCommand, RtcResponse rtcResponse) {
                this.f$0.a((ReportPerfStatCommand) rtcCommand, (ReportPerfStatResponse) rtcResponse);
            }
        });
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void requestAsrDataChannel(boolean z) {
        this.A.getCommandExecutor().execute(new RequestAsrCommand(z));
        this.A.setAsrEnabled(z);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void requestStats(StatsCallback statsCallback) {
        this.A.getStats(statsCallback);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void setRemoteVideoRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        this.A.setRemoteVideoRenderers(callVideoTrackParticipantKey, list);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void updateDisplayLayout(List list) {
        trace("updateDisplayLayouts, " + this);
        this.C.updateDisplayLayouts(list);
        this.A.onVisibleSetChanged(this.B.createFromDisplayLayout(list));
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void updatePeerVideoSettings(PeerVideoSettings peerVideoSettings) {
        this.A.onPeerVideoSettingsChange(peerVideoSettings);
    }

    public final void a(final StatsObserver statsObserver, final StatsReport[] statsReportArr) {
        String str;
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        for (StatsReport statsReport : statsReportArr) {
            if ("ssrc".equals(statsReport.type) && "ssrc".equals(statsReport.type)) {
                StatsReport.Value[] valueArr = statsReport.values;
                int length = valueArr.length;
                int i = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    if (i < length) {
                        StatsReport.Value value = valueArr[i];
                        if ("googTrackId".equals(value.name)) {
                            String str2 = value.value;
                            if (str2 != null && str2.endsWith("audio-mix")) {
                                arrayList2.add(new a(null, true, false));
                                arrayList.add(statsReport);
                                break;
                            }
                            CallParticipant.ParticipantId participantIdParticipantIdFromTrackId = SignalingProtocol.participantIdFromTrackId(value.value);
                            if (participantIdParticipantIdFromTrackId != null) {
                                arrayList2.add(new a(participantIdParticipantIdFromTrackId, false, false));
                                arrayList.add(statsReport);
                                break;
                            }
                            LocalMediaStreamSource localMediaStreamSource = this.h;
                            if (localMediaStreamSource != null && (str = value.value) != null && str.startsWith(localMediaStreamSource.getMediaStream().getStreamId())) {
                                arrayList2.add(new a(null, false, true));
                                arrayList.add(statsReport);
                                break;
                            }
                        } else if ("mediaType".equals(value.name) && "audio".equals(value.value)) {
                            z = true;
                        } else if ("packetsReceived".equals(value.name)) {
                            z2 = true;
                        }
                        if (z && z2) {
                            arrayList2.add(new a(null, true, false));
                            arrayList.add(statsReport);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        final StatsReport[] statsReportArr2 = (StatsReport[]) arrayList.toArray(new StatsReport[0]);
        this.a.post(new Runnable() { // from class: ru.ok.android.webrtc.topology.server.ServerCallTopology$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(statsReportArr, statsReportArr2, arrayList2, statsObserver);
            }
        });
    }

    public final void a(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, List list, StatsObserver statsObserver) {
        CallParticipant participant;
        Map screenshareRecvStats = getScreenshareRecvStats();
        StatsObserver.MediaTrackMapping[] mediaTrackMappingArr = new StatsObserver.MediaTrackMapping[statsReportArr2.length];
        for (int i = 0; i < statsReportArr2.length; i++) {
            a aVar = (a) list.get(i);
            if (aVar.b) {
                mediaTrackMappingArr[i] = StatsObserver.MediaTrackMapping.forAudioMix();
            } else {
                if (aVar.c) {
                    participant = getCurrentUserParticipant();
                } else {
                    participant = getParticipant(aVar.a);
                }
                mediaTrackMappingArr[i] = StatsObserver.MediaTrackMapping.forCallParticipant(participant);
            }
        }
        statsObserver.onComplete(statsReportArr, statsReportArr2, mediaTrackMappingArr, screenshareRecvStats, this);
    }

    public final void a(ReportPerfStatCommand reportPerfStatCommand, ReportPerfStatResponse reportPerfStatResponse) {
        Integer num = reportPerfStatResponse.estimatedPerformanceIndex;
        if (num != null) {
            this.v.putEstimatedPerfIndex(num.intValue());
        }
    }
}
