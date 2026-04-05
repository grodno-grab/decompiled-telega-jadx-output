package ru.ok.android.webrtc.topology.direct;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okcalls.r1;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.NetworkChangeDetector;
import org.webrtc.NetworkMonitor;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;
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
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener;
import ru.ok.android.webrtc.listeners.collection.CallListenersCollection;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptationController;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.Peer;
import ru.ok.android.webrtc.protocol.RtcNotificationReceiver;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.notifications.NetworkStatusNotification;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.stat.NegotiationError;
import ru.ok.android.webrtc.stat.data.FirstDataStat;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.topology.StatsObserver;
import ru.ok.android.webrtc.topology.TopologyChangedEvent;
import ru.ok.android.webrtc.topology.TopologyUpgradeRequestHistory;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public final class DirectCallTopology extends CallTopology implements Signaling.Listener, PeerConnectionClient.EventListener, NetworkMonitor.NetworkObserver, Call.PeerConnectionEventListener {
    public static final /* synthetic */ boolean S = true;
    public final ExecutorService A;
    public final HashMap B;
    public final HashMap C;
    public final HashMap D;
    public final r1 E;
    public final HashMap F;
    public final HashMap G;
    public final MappingProcessor H;
    public final TopologyUpgradeRequestHistory I;
    public final RtcNotificationReceiver.Listener J;
    public final TopologyUpgradeStatEventListener K;
    public P2PNetworkStatusReporter L;
    public boolean M;
    public final Call.PeerConnectionEventListener N;
    public boolean O;
    public final Runnable P;
    public final Runnable Q;
    public final boolean R;
    public final AnimojiCore v;
    public final Context w;
    public final Signaling x;
    public final DelayedVideoRendererSource y;
    public final SharedPeerConnectionFactory z;

    public static final class Builder {
        public SharedPeerConnectionFactory a;
        public LocalMediaStreamSource b;
        public DelayedVideoRendererSource c;
        public ExecutorService d;
        public Context e;
        public EglBase f;
        public MutableMediaSettings g;
        public CallParticipants h;
        public Signaling i;
        public CallParams j;
        public RTCLog k;
        public RTCStatistics l;
        public FirstDataStat m;
        public boolean n = false;
        public MappingProcessor o;
        public AnimojiCore p;
        public CallListenersCollection q;
        public MediaAdaptationController r;
        public RtcNotificationReceiver.Listener s;
        public TimeProvider t;
        public ScreenCapturePermissionProvider u;
        public CallTopology.EventListener v;
        public TopologyUpgradeStatEventListener w;
        public Call.PeerConnectionEventListener x;

        public DirectCallTopology build() {
            if (this.a == null || this.e == null || this.h == null || this.g == null || this.i == null || this.j == null || this.k == null || this.l == null || this.f == null || this.c == null || this.b == null || this.o == null || this.q == null || this.t == null || this.w == null) {
                throw new IllegalStateException();
            }
            return new DirectCallTopology(this);
        }

        public Builder setAnimojiCore(AnimojiCore animojiCore) {
            this.p = animojiCore;
            return this;
        }

        public Builder setCallListenersCollection(CallListenersCollection callListenersCollection) {
            this.q = callListenersCollection;
            return this;
        }

        public Builder setCallParams(CallParams callParams) {
            this.j = callParams;
            return this;
        }

        public Builder setCallParticipants(CallParticipants callParticipants) {
            this.h = callParticipants;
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
            this.v = eventListener;
            return this;
        }

        public Builder setExecuterService(ExecutorService executorService) {
            this.d = executorService;
            return this;
        }

        public Builder setFirstDataStat(FirstDataStat firstDataStat) {
            this.m = firstDataStat;
            return this;
        }

        public Builder setForceRelayPolicy(boolean z) {
            this.n = z;
            return this;
        }

        public Builder setLocalMediaStreamSource(LocalMediaStreamSource localMediaStreamSource) {
            this.b = localMediaStreamSource;
            return this;
        }

        public Builder setMappingProcessor(MappingProcessor mappingProcessor) {
            this.o = mappingProcessor;
            return this;
        }

        public Builder setMediaAdaptationController(MediaAdaptationController mediaAdaptationController) {
            this.r = mediaAdaptationController;
            return this;
        }

        public Builder setMediaSettings(MutableMediaSettings mutableMediaSettings) {
            this.g = mutableMediaSettings;
            return this;
        }

        public Builder setNotificationsListener(RtcNotificationReceiver.Listener listener) {
            this.s = listener;
            return this;
        }

        public Builder setPeerConnectionEventListener(Call.PeerConnectionEventListener peerConnectionEventListener) {
            this.x = peerConnectionEventListener;
            return this;
        }

        public Builder setRtcLogger(RTCLog rTCLog) {
            this.k = rTCLog;
            return this;
        }

        public Builder setRtcStatistics(RTCStatistics rTCStatistics) {
            this.l = rTCStatistics;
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

        public Builder setTimeProvider(TimeProvider timeProvider) {
            this.t = timeProvider;
            return this;
        }

        public Builder setTopologyUpgradeStatEventListener(TopologyUpgradeStatEventListener topologyUpgradeStatEventListener) {
            this.w = topologyUpgradeStatEventListener;
            return this;
        }

        public Builder setVideoRendererSource(DelayedVideoRendererSource delayedVideoRendererSource) {
            this.c = delayedVideoRendererSource;
            return this;
        }
    }

    public DirectCallTopology(Builder builder) {
        super(builder.h, builder.g, builder.j, builder.k, builder.l, builder.m, builder.b, builder.q, builder.r, builder.u, builder.t);
        this.B = new HashMap();
        this.C = new HashMap();
        this.D = new HashMap();
        this.F = new HashMap();
        this.G = new HashMap();
        this.M = true;
        this.P = new Runnable() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b();
            }
        };
        this.Q = new Runnable() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        };
        trace(this + " ctor");
        this.H = builder.o;
        this.n = builder.v;
        TopologyUpgradeStatEventListener topologyUpgradeStatEventListener = builder.w;
        this.K = topologyUpgradeStatEventListener;
        this.I = new TopologyUpgradeRequestHistory(topologyUpgradeStatEventListener);
        this.N = builder.x;
        this.E = new r1(builder.k);
        this.w = builder.e;
        Signaling signaling = builder.i;
        this.x = signaling;
        this.z = builder.a;
        this.A = builder.d;
        this.y = builder.c;
        this.R = builder.n;
        this.v = builder.p;
        signaling.addNotificationListener(this);
        this.J = builder.s;
        Iterator it = getParticipants().iterator();
        while (it.hasNext()) {
            this.B.put(((CallParticipant) it.next()).getParticipantId(), a());
        }
        a(this.d.getBadNetworkIndicatorConfig());
        NetworkMonitor.getInstance().addObserver(this);
    }

    public final /* synthetic */ void a(final CallParticipant.ParticipantId participantId, final StatsObserver statsObserver, final StatsReport[] statsReportArr) {
        ArrayList arrayList = new ArrayList();
        for (StatsReport statsReport : statsReportArr) {
            if ("ssrc".equals(statsReport.type)) {
                arrayList.add(statsReport);
            }
        }
        final StatsReport[] statsReportArr2 = (StatsReport[]) arrayList.toArray(new StatsReport[arrayList.size()]);
        this.a.post(new Runnable() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(statsReportArr, statsReportArr2, participantId, statsObserver);
            }
        });
    }

    public final /* synthetic */ void b() {
        if (isActive()) {
            for (Map.Entry entry : this.C.entrySet()) {
                CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getKey();
                if (((PeerConnectionClient) entry.getValue()).getIceConnectionState() != PeerConnection.IceConnectionState.CONNECTED) {
                    CallParticipant participant = getParticipant(participantId);
                    this.b = true;
                    MiscHelper.logCallSpecError(this.e, "DIRECT_CONNECTION_TIMEOUT", participant != null ? participant.getAcceptedCallClientType() : null, participant != null ? participant.getAcceptedCallPlatform() : null);
                    CallTopology.EventListener eventListener = this.n;
                    if (eventListener != null) {
                        eventListener.onTopologyUpgradeProposed(this);
                    }
                    this.I.maybeNotifyTopologyUpgradeStatEvent(new TopologyChangedEvent.Timeouted.NoConnection(this.u));
                    return;
                }
            }
        }
    }

    public final /* synthetic */ void c() {
        CallTopology.EventListener eventListener = this.n;
        if (eventListener != null) {
            eventListener.onTopologyUpgradeProposed(this);
        }
        this.I.maybeNotifyTopologyUpgradeStatEvent(new TopologyChangedEvent.Timeouted.NoData(this.t));
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void clearRemoteVideoRenderers() {
        trace("clearRemoteVideoRenderers");
        MiscHelper.throwIfNotMainThread();
        Iterator it = this.C.values().iterator();
        while (it.hasNext()) {
            ((PeerConnectionClient) it.next()).clearRemoteVideoRenderers();
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void createAnswerFor(CallParticipant.ParticipantId participantId, SessionDescription sessionDescription) {
        debug("createAnswerFor, " + this + ", participant=" + participantId + ", " + sessionDescription.type);
        MiscHelper.throwIfNotMainThread();
        SessionDescription.Type type = sessionDescription.type;
        SessionDescription.Type type2 = SessionDescription.Type.OFFER;
        if (type != type2) {
            throw new IllegalArgumentException(type2 + " expected, but " + sessionDescription.type + " specified");
        }
        CallParticipant participant = getParticipant(participantId);
        if (participant == null) {
            throw new IllegalStateException("Participant(" + participantId + ") not found");
        }
        a aVar = (a) this.G.get(participantId);
        if (aVar != null) {
            if (!aVar.e) {
                error(this + ": unexpected offer (is concurrent call?) from " + participant);
                return;
            }
            this.f.log(getTag(), "Opponent " + participantId + " is requesting for renegotiation, let us accept the request, ");
            this.G.remove(participantId);
        }
        a aVar2 = (a) this.F.get(participantId);
        if (aVar2 != null) {
            SessionDescription sessionDescription2 = aVar2.b;
            if (TextUtils.equals(sessionDescription2 != null ? sessionDescription2.description : "", sessionDescription.description)) {
                this.f.reportException(getTag(), "answer.scheduled", new Exception("answer.creation.already.scheduled"));
                return;
            }
            if (aVar2.d) {
                this.f.reportException(getTag(), "repeated.answer", new Exception("repeated.answer.creation"));
                return;
            }
            warn(this + ": re-schedule answer creation for " + participant);
            this.F.remove(participantId);
        }
        this.F.put(participantId, new a(sessionDescription));
        f();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void createOfferFor(CallParticipant callParticipant, boolean z) {
        trace("createOfferFor, " + this + ", " + callParticipant);
        MiscHelper.throwIfNotMainThread();
        if (!has(callParticipant)) {
            throw new IllegalStateException("Participant not found");
        }
        a aVar = (a) this.G.get(callParticipant.getParticipantId());
        if (aVar == null) {
            this.G.put(callParticipant.getParticipantId(), new a(null));
        } else if (aVar.d) {
            this.f.reportException(getTag(), "offer.scheduled", new Exception("offer.creation.already.scheduled"));
        } else if (z) {
            warn(this + ": re-schedule offer creation for " + callParticipant);
            aVar.e = false;
        } else {
            warn(this + ": offer already created for " + callParticipant);
        }
        g();
    }

    public final /* synthetic */ void d() {
        for (PeerConnectionClient peerConnectionClient : this.C.values()) {
            a(peerConnectionClient, peerConnectionClient.getIceConnectionState());
        }
    }

    public final void e() {
        trace("maybeCreateConnection, " + this);
        if (!isActive()) {
            error(this + ": is not active yet");
            return;
        }
        List iceServers = getIceServers();
        for (PeerConnectionClient peerConnectionClient : this.B.values()) {
            if (!peerConnectionClient.isReady() && !peerConnectionClient.isCreationScheduled()) {
                peerConnectionClient.createPeerConnection(iceServers);
            }
        }
        g();
        f();
    }

    public final void f() {
        PeerConnectionClient peerConnectionClient;
        trace("maybeProcessSelfAnswers");
        if (!isActive()) {
            warn(this + ": is not active yet");
            return;
        }
        for (Map.Entry entry : this.F.entrySet()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getKey();
            a aVar = (a) entry.getValue();
            if (aVar.b == null) {
                throw new IllegalStateException("Offer not found for participant=" + participantId);
            }
            if (!aVar.d && !aVar.e && (peerConnectionClient = (PeerConnectionClient) this.C.get(participantId)) != null) {
                info(this + ": start processing scheduled answer for participant=" + participantId);
                aVar.d = true;
                peerConnectionClient.setRemoteDescription(aVar.b);
            }
        }
    }

    public final void g() {
        PeerConnectionClient peerConnectionClient;
        trace("maybeProcessSelfOffers");
        if (!isActive()) {
            warn(this + ": is not active yet");
            return;
        }
        for (Map.Entry entry : this.G.entrySet()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getKey();
            a aVar = (a) entry.getValue();
            if (!aVar.d && !aVar.e && (peerConnectionClient = (PeerConnectionClient) this.C.get(participantId)) != null) {
                info(this + ": start processing scheduled offer for participant=" + participantId);
                aVar.d = true;
                aVar.a.clear();
                aVar.c = null;
                peerConnectionClient.createOffer(false);
            }
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Runnable getConnectivityControlRunnable() {
        return this.P;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public long getIceGatheringStartTime() {
        MiscHelper.throwIfNotMainThread();
        Iterator it = this.C.values().iterator();
        return it.hasNext() ? ((PeerConnectionClient) it.next()).getIceGatheringStartTime() : super.getIceGatheringStartTime();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Topology getIdentity() {
        return Topology.DIRECT;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void getStats(final StatsObserver statsObserver) {
        MiscHelper.throwIfNotMainThread();
        for (Map.Entry entry : this.C.entrySet()) {
            final CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) entry.getKey();
            ((PeerConnectionClient) entry.getValue()).getStats(new org.webrtc.StatsObserver() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda0
                @Override // org.webrtc.StatsObserver
                public final void onComplete(StatsReport[] statsReportArr) {
                    this.f$0.a(participantId, statsObserver, statsReportArr);
                }
            });
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public String getTag() {
        return "DirectCallTopology";
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void handleIceApplyPermissionChanged(boolean z) {
        debug("handleIceApplyPermissionChanged, " + this + ", isPermitted=" + z);
        this.E.c = z;
        if (z && isActive()) {
            for (Map.Entry entry : this.C.entrySet()) {
                CallParticipant participant = getParticipant((CallParticipant.ParticipantId) entry.getKey());
                if (participant != null) {
                    this.E.a(participant, (PeerConnectionClient) entry.getValue());
                }
            }
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void handleStateChanged(int i) {
        trace("handleStateChanged, " + this + ", state=" + CallTopology.getStateAsString(i));
        if (isActive()) {
            info("enable processing signaling replies in " + CallTopology.getStateAsString(i) + " state");
            this.x.addNotificationListener(this);
            updatePeerVideoSettings(this.r);
        } else {
            warn("disable processing signaling replies in " + CallTopology.getStateAsString(i) + " state");
            this.x.removeNotificationListener(this);
        }
        e();
    }

    public boolean isP2PRelayEnabled() {
        return this.O;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantUpdated(CallActiveSessionRoomParticipantsListener.UpdatedParams updatedParams) {
        onActiveParticipantsRemoved(new CallActiveSessionRoomParticipantsListener.RemovedParams(updatedParams.getOldParticipants(), Collections.EMPTY_LIST, updatedParams.getMe()));
        onActiveParticipantsAdded(new CallActiveSessionRoomParticipantsListener.AddedParams(updatedParams.getNewParticipants(), updatedParams.getNewParticipants(), updatedParams.getMe()));
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsAdded(CallActiveSessionRoomParticipantsListener.AddedParams addedParams) {
        trace("onCallParticipantsAdded, " + this + ", " + addedParams.getAddedParticipants().size());
        for (CallParticipant callParticipant : addedParams.getAddedParticipants()) {
            if (this.B.get(callParticipant.getParticipantId()) != null || this.C.get(callParticipant.getParticipantId()) != null) {
                throw new IllegalStateException("Peer connection is already created for " + callParticipant);
            }
            this.B.put(callParticipant.getParticipantId(), a());
        }
        e();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsChanged(CallActiveSessionRoomParticipantsListener.ChangedParams changedParams) {
        trace("onCallParticipantsChanged, " + changedParams.getChangedParticipants().size());
        for (CallParticipant callParticipant : changedParams.getChangedParticipants()) {
            PeerConnectionClient peerConnectionClient = (PeerConnectionClient) this.C.get(callParticipant.getParticipantId());
            if (peerConnectionClient != null) {
                a(callParticipant);
                this.E.a(callParticipant, peerConnectionClient);
            }
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsDeAnonimized(CallActiveSessionRoomParticipantsListener.DeAnonParams deAnonParams) {
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology, ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsRemoved(CallActiveSessionRoomParticipantsListener.RemovedParams removedParams) {
        trace("onCallParticipantsRemoved, " + this + ", " + removedParams.getRemovedParticipants().size());
        for (CallParticipant callParticipant : removedParams.getRemovedParticipants()) {
            PeerConnectionClient peerConnectionClient = (PeerConnectionClient) this.B.remove(callParticipant.getParticipantId());
            if (peerConnectionClient == null) {
                peerConnectionClient = (PeerConnectionClient) this.C.remove(callParticipant.getParticipantId());
            }
            if (peerConnectionClient != null) {
                peerConnectionClient.setEventListener(null);
                peerConnectionClient.release();
            }
            this.D.remove(callParticipant.getParticipantId());
            this.F.remove(callParticipant.getParticipantId());
            this.G.remove(callParticipant.getParticipantId());
            this.E.a.remove(callParticipant);
        }
    }

    @Override // org.webrtc.NetworkMonitor.NetworkObserver
    public void onConnectionTypeChanged(NetworkChangeDetector.ConnectionType connectionType) {
        trace("onConnectionTypeChanged, " + this + ", type=" + connectionType);
        this.a.post(new Runnable() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        });
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onIceRestart() {
        Call.PeerConnectionEventListener peerConnectionEventListener = this.N;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onIceRestart();
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onNegotiationError(NegotiationError negotiationError) {
        String str = (negotiationError.getType() == NegotiationError.Type.CREATE_ANSWER || negotiationError.getType() == NegotiationError.Type.CREATE_OFFER) ? "direct.topology.create.sdp.failed" : "direct.topology.set.sdp.failed";
        this.f.reportException(getTag(), str, new Exception(str));
        Call.PeerConnectionEventListener peerConnectionEventListener = this.N;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onNegotiationError(negotiationError);
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionAudioTrackAddEvent(PeerConnectionClient peerConnectionClient, String str) {
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionClientFirstDataReceived(PeerConnectionClient peerConnectionClient) {
        onFirstDataReceived(peerConnectionClient);
        this.I.maybeNotifyTopologyUpgradeStatEvent(new TopologyChangedEvent.Timeouted.SuccessAudio(this.t));
        this.a.removeCallbacks(this.Q);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionCreated(PeerConnectionClient peerConnectionClient) {
        CallTopology.EventListener eventListener;
        trace("onPeerConnectionCreated, " + this + ", " + peerConnectionClient);
        Iterator it = this.B.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() == peerConnectionClient) {
                this.B.remove(entry.getKey());
                if (this.r != null) {
                    ((PeerConnectionClient) entry.getValue()).setPeerVideoSettings(this.r);
                }
                this.C.put((CallParticipant.ParticipantId) entry.getKey(), (PeerConnectionClient) entry.getValue());
            }
        }
        onMediaSettingsChanged(getMediaSettings());
        e();
        if (this.B.size() != 0 || (eventListener = this.n) == null) {
            return;
        }
        eventListener.onTopologyCreated(this);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionFingerprintChanged(PeerConnectionClient peerConnectionClient, long j) {
        CallParticipant.ParticipantId participantIdA = a(peerConnectionClient, this.B);
        if (participantIdA == null) {
            participantIdA = a(peerConnectionClient, this.C);
        }
        if (participantIdA != null) {
            CallParticipant participant = getParticipant(participantIdA);
            CallTopology.EventListener eventListener = this.n;
            if (eventListener == null || participant == null) {
                return;
            }
            eventListener.onFingerprintChanged(this, participant, j);
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionIceCandidate(PeerConnectionClient peerConnectionClient, IceCandidate iceCandidate) {
        if (this.O) {
            return;
        }
        trace("onPeerConnectionIceCandidate, " + this + ", " + peerConnectionClient);
        CallParticipant.ParticipantId participantIdA = a(peerConnectionClient, this.C);
        trace("sendIceCandidateRequest, participant=" + participantIdA + ", candidate=" + iceCandidate);
        try {
            this.x.send(SignalingProtocol.createRequestTransmitData(participantIdA, iceCandidate));
        } catch (JSONException unused) {
            this.f.logException(getTag(), "direct.topology.send.add.ice", new Exception("direct.topology.create.add.ice.request"));
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionIceCandidatesRemoved(PeerConnectionClient peerConnectionClient, IceCandidate[] iceCandidateArr) {
        trace("onPeerConnectionIceCandidatesRemoved, " + this + ", " + peerConnectionClient);
        CallParticipant.ParticipantId participantIdA = a(peerConnectionClient, this.C);
        StringBuilder sb = new StringBuilder("sendRemovedIceCandidatesRequest, participant=");
        sb.append(participantIdA);
        trace(sb.toString());
        try {
            this.x.send(SignalingProtocol.createRequestTransmitData(participantIdA, iceCandidateArr));
        } catch (JSONException unused) {
            this.f.logException(getTag(), "direct.topology.send.remove.ice", new Exception("direct.topology.create.remove.ice.request"));
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionIceConnectionChange(PeerConnectionClient peerConnectionClient, PeerConnection.IceConnectionState iceConnectionState) {
        trace("onPeerConnectionIceConnectionChange, " + this + ", state=" + iceConnectionState + ", " + peerConnectionClient);
        a(peerConnectionClient, iceConnectionState);
        CallTopology.EventListener eventListener = this.n;
        if (eventListener != null) {
            eventListener.onTopologyIceConnectionChange(this, iceConnectionState);
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.CONNECTED) {
            stopConnectivityControl();
            this.a.removeCallbacks(this.Q);
            if (this.M) {
                this.I.maybeNotifyTopologyUpgradeStatEvent(new TopologyChangedEvent.Timeouted.SuccessConnection(this.u));
                this.a.postDelayed(this.Q, this.d.getTimeouts().getNoDataTimeout());
            }
            this.t = this.o.getMsSinceBoot();
            this.M = false;
        }
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionLocalDescription(PeerConnectionClient peerConnectionClient, SessionDescription sessionDescription) {
        CallTopology.EventListener eventListener;
        trace("onPeerConnectionLocalDescription, " + this + ", type=" + sessionDescription.type + ", " + peerConnectionClient);
        CallParticipant.ParticipantId participantIdA = a(peerConnectionClient, this.C);
        CallParticipant participant = getParticipant(participantIdA);
        if (participant == null) {
            this.f.logException(getTag(), "local.sdp.npe", new Exception("set.local.sdp.for.died.participant"));
            return;
        }
        SessionDescription.Type type = sessionDescription.type;
        SessionDescription.Type type2 = SessionDescription.Type.OFFER;
        if (type == type2) {
            a aVar = (a) this.G.get(participantIdA);
            if (aVar == null) {
                throw new IllegalStateException();
            }
            aVar.d = false;
            aVar.e = true;
        } else {
            a aVar2 = (a) this.F.get(participantIdA);
            if (aVar2 == null) {
                throw new IllegalStateException();
            }
            aVar2.d = false;
            aVar2.e = true;
        }
        trace("sendOfferAnswerRequest, participant=" + participantIdA + ", sdp type=" + sessionDescription.type.canonicalForm());
        this.x.send(SignalingProtocol.createRequestTransmitData(participantIdA, sessionDescription, this.O));
        if (sessionDescription.type != type2 || (eventListener = this.n) == null) {
            return;
        }
        eventListener.onTopologyOfferCreated(this, participant, sessionDescription);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionRemoteDescription(PeerConnectionClient peerConnectionClient, SessionDescription sessionDescription) {
        trace("onPeerConnectionRemoteDescription, " + this + ", type=" + sessionDescription.type + ", " + peerConnectionClient);
        CallParticipant.ParticipantId participantIdA = a(peerConnectionClient, this.C);
        if (sessionDescription.type != SessionDescription.Type.OFFER || this.F.get(participantIdA) == null) {
            return;
        }
        peerConnectionClient.createAnswer();
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionRemoteVideoTrackAdded(PeerConnectionClient peerConnectionClient, String str) {
        trace("onPeerConnectionRemoteVideoTrackAdded, " + this + ", track=" + str + ", " + peerConnectionClient);
        CallParticipant participant = getParticipant(a(peerConnectionClient, this.C));
        if (participant == null || participant.getParticipantId() == null) {
            warn(this + ": participant not found for " + MiscHelper.identity2(peerConnectionClient));
            return;
        }
        this.D.put(participant.getParticipantId(), str);
        CallParticipant.ParticipantId participantId = participant.getParticipantId();
        if (this.y.isEnabled()) {
            Map remoteVideoRenderers = this.y.getRemoteVideoRenderers(participantId);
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

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionRenegotiationNeeded(PeerConnectionClient peerConnectionClient) {
        trace("onPeerConnectionRenegotiationNeeded, " + this + ", " + peerConnectionClient);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionSignalingState(PeerConnectionClient peerConnectionClient, PeerConnection.SignalingState signalingState) {
        trace("onPeerConnectionSignalingState, " + this + " state=" + signalingState + ", " + peerConnectionClient);
        if (!this.d.getExperiments().getSkipLegacyIceRestartEnabled() && signalingState == PeerConnection.SignalingState.STABLE) {
            a(peerConnectionClient, peerConnectionClient.getIceConnectionState());
        }
        CallParticipant participant = getParticipant(a(peerConnectionClient, this.C));
        if (participant != null) {
            this.E.a(participant, peerConnectionClient);
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onPeerConnectionStateChanged(PeerConnection.PeerConnectionState peerConnectionState) {
        Call.PeerConnectionEventListener peerConnectionEventListener = this.N;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onPeerConnectionStateChanged(peerConnectionState);
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
    public void onResponse(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("notification");
        string.getClass();
        if (string.equals("custom-data")) {
            BadNetworkIndicatorConfig badNetworkIndicatorConfig = this.d.getBadNetworkIndicatorConfig();
            BadNetworkIndicatorConfig.DebugLoggingConfig debugLoggingConfig = badNetworkIndicatorConfig.getDebugLoggingConfig();
            String str = "enabled && reporter != null = " + badNetworkIndicatorConfig.getSignalingConfig().getDcReportNetworkStatEnabled() + " && false";
            debugLoggingConfig.log(this.f, getTag(), "handleCustomDataNotification: " + str);
            return;
        }
        if (string.equals("transmitted-data")) {
            CallParticipant.ParticipantId participantIdExtractParticipantIdFromAny = SignalingProtocol.extractParticipantIdFromAny(jSONObject);
            CallParticipant participant = getParticipant(participantIdExtractParticipantIdFromAny);
            if (participant == null) {
                this.f.reportException(getTag(), "transmitted.data.npe", new Exception("td.unknown.participant.in.p2p"));
                return;
            }
            SessionDescription sessionDescriptionCreateSdp = SignalingProtocol.createSdp(jSONObject.getJSONObject("data").optJSONObject("sdp"));
            if (sessionDescriptionCreateSdp != null) {
                if (sessionDescriptionCreateSdp.type == SessionDescription.Type.ANSWER) {
                    a aVar = (a) this.G.get(participantIdExtractParticipantIdFromAny);
                    if (aVar == null) {
                        StringBuilder sb = new StringBuilder("no.scheduled.offer.found");
                        if (this.F.get(participantIdExtractParticipantIdFromAny) != null) {
                            sb.append(".but.answer.found");
                        }
                        this.f.logException(getTag(), "answer.invariant", new Exception(sb.toString()));
                        return;
                    }
                    if (!aVar.e) {
                        this.f.logException(getTag(), "direct.topology.no.offer.for.answer", new Exception("offer.is.not.ready.yet"));
                        return;
                    }
                    if (aVar.c != null) {
                        error("Answer was already applied from " + participant);
                        return;
                    }
                    Peer peerCreatePeerFromParent = SignalingProtocol.createPeerFromParent(jSONObject);
                    if (peerCreatePeerFromParent != null) {
                        aVar.a.put(peerCreatePeerFromParent, sessionDescriptionCreateSdp);
                        a(participant);
                        return;
                    } else {
                        error("sdp=" + jSONObject.toString());
                        this.f.logException(getTag(), "direct.topology.bad.sdp", new Exception("bad.sdp.answer.from.participant"));
                        return;
                    }
                }
                return;
            }
            r1 r1Var = this.E;
            PeerConnectionClient peerConnectionClient = (PeerConnectionClient) this.C.get(participantIdExtractParticipantIdFromAny);
            r1Var.b.log("IceCandidatesHandler", "handleTransmittedData, " + participant);
            Peer peerCreatePeerFromParent2 = SignalingProtocol.createPeerFromParent(jSONObject);
            if (peerCreatePeerFromParent2 == null) {
                r1Var.b.log("IceCandidatesHandler", "No peer specified for " + participant);
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            IceCandidate iceCandidateCreateIceCandidate = SignalingProtocol.createIceCandidate(jSONObject2.optJSONObject("candidate"));
            List listCreateIceCandidates = SignalingProtocol.createIceCandidates(jSONObject2.optJSONArray("candidates-removed"));
            if (iceCandidateCreateIceCandidate == null && listCreateIceCandidates == null) {
                return;
            }
            Map map = (Map) r1Var.a.get(participant);
            if (map == null) {
                map = new HashMap();
                r1Var.a.put(participant, map);
            }
            Pair pair = (Pair) map.get(peerCreatePeerFromParent2);
            if (pair == null) {
                pair = new Pair(new ArrayList(), new ArrayList());
                map.put(peerCreatePeerFromParent2, pair);
            }
            if (iceCandidateCreateIceCandidate != null) {
                ((List) pair.getFirst()).add(iceCandidateCreateIceCandidate);
            }
            if (listCreateIceCandidates != null) {
                ((List) pair.getSecond()).addAll(listCreateIceCandidates);
            }
            r1Var.a(participant, peerConnectionClient);
        }
    }

    @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
    public void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
        Call.PeerConnectionEventListener peerConnectionEventListener = this.N;
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onSelectedCandidatePairChanged(candidatePairChangeEvent);
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void release() {
        warn(this + " release");
        NetworkMonitor.getInstance().removeObserver(this);
        this.a.removeCallbacksAndMessages(null);
        this.x.removeNotificationListener(this);
        for (PeerConnectionClient peerConnectionClient : this.B.values()) {
            peerConnectionClient.setEventListener(null);
            peerConnectionClient.release();
        }
        for (PeerConnectionClient peerConnectionClient2 : this.C.values()) {
            peerConnectionClient2.setEventListener(null);
            peerConnectionClient2.release();
        }
        this.B.clear();
        this.C.clear();
        this.D.clear();
        this.E.a.clear();
        this.F.clear();
        this.G.clear();
        super.release();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void requestStats(StatsCallback statsCallback) {
        MiscHelper.throwIfNotMainThread();
        Iterator it = this.C.entrySet().iterator();
        while (it.hasNext()) {
            ((PeerConnectionClient) ((Map.Entry) it.next()).getValue()).getStats(statsCallback);
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void setIceServers(List list) {
        trace("setIceServers, " + this);
        super.setIceServers(list);
        List iceServers = getIceServers();
        Iterator it = this.C.values().iterator();
        while (it.hasNext()) {
            ((PeerConnectionClient) it.next()).setConfig(iceServers);
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void setRemoteVideoRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        trace("setRemoteVideoRenderers, " + this + ", " + callVideoTrackParticipantKey);
        MiscHelper.throwIfNotMainThread();
        PeerConnectionClient peerConnectionClient = (PeerConnectionClient) this.C.get(callVideoTrackParticipantKey.getParticipantId());
        if (peerConnectionClient == null) {
            warn("peer connection not found for " + callVideoTrackParticipantKey);
            return;
        }
        String str = (String) this.D.get(callVideoTrackParticipantKey.getParticipantId());
        if (!TextUtils.isEmpty(str)) {
            if (!S && str == null) {
                throw new AssertionError();
            }
            peerConnectionClient.setRemoteVideoRenderers(str, callVideoTrackParticipantKey, list);
            return;
        }
        warn(this + ": video track not found for " + callVideoTrackParticipantKey);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void setUseP2PRelay(boolean z) {
        this.O = z;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void updatePeerVideoSettings(PeerVideoSettings peerVideoSettings) {
        Iterator it = this.C.entrySet().iterator();
        while (it.hasNext()) {
            PeerConnectionClient peerConnectionClient = (PeerConnectionClient) ((Map.Entry) it.next()).getValue();
            if (peerConnectionClient != null) {
                peerConnectionClient.setPeerVideoSettings(peerVideoSettings);
                return;
            }
        }
    }

    public final void a(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, CallParticipant.ParticipantId participantId, StatsObserver statsObserver) {
        StatsObserver.MediaTrackMapping[] mediaTrackMappingArr = new StatsObserver.MediaTrackMapping[statsReportArr2.length];
        CallParticipant currentUserParticipant = getCurrentUserParticipant();
        CallParticipant participant = getParticipant(participantId);
        for (int i = 0; i < statsReportArr2.length; i++) {
            if (statsReportArr2[i].id.endsWith("_recv")) {
                mediaTrackMappingArr[i] = StatsObserver.MediaTrackMapping.forCallParticipant(participant);
            } else {
                mediaTrackMappingArr[i] = StatsObserver.MediaTrackMapping.forCallParticipant(currentUserParticipant);
            }
        }
        statsObserver.onComplete(statsReportArr, statsReportArr2, mediaTrackMappingArr, Collections.EMPTY_MAP, this);
    }

    public final PeerConnectionClient a() {
        debug("> createPeerConnectionClient, " + this);
        PeerConnectionClient peerConnectionClientBuild = new PeerConnectionClient.Builder().setSharedPeerConnectionFactory(this.z).setLocalMediaStreamSource(this.h).setExecutor(this.A).setContext(this.w).setSchema(0).setRtcStat(this.e).setRtcLog(this.f).setCallParams(this.d).setForceRelayPolicy(this.R).setMappingProcessor(this.H).setWebRTCCodecFilteringEnabled(this.d.isWebRTCCodecFilteringEnabled()).setWebRTCAudioCodecs(this.d.getWebRTCAudioCodecs()).setWebRTCVideoCodecs(this.d.getWebRTCVideoCodecs()).setRedEnabled(PeerConnectionClient.isREDEnabledP2P()).setDREDEnabled(PeerConnectionClient.isOpusDREDEnabled(true)).setDtxDisabled(this.d.getExperiments().isDtxDisabled()).setNonOpusRemovalEnabled(this.d.getExperiments().isNonOpusRemovalEnabled()).setAnimojiReceiver(this.v.makeReceiver()).setAnimojiSender(this.v.makeSender(null)).setAnimojiChannelBehavior(this.v.getBehavior()).setSuspendBelowMinBitrate(false).setAudioJitterBufferMaxPackets(this.d.getExperiments().getAudioJitterBufferMaxPackets()).setTimeProvider(this.o).setIceTransportsType(this.d.getExperiments().getIceTransportsType()).setVpnPreference(this.d.getExperiments().getVpnPreference()).setScreenCapturePermissionProvider(this.s).setPeerConnectionEventListener(this).build();
        peerConnectionClientBuild.setEventListener(this);
        peerConnectionClientBuild.createPeerConnectionFactory();
        debug("< createPeerConnectionClient, " + this);
        return peerConnectionClientBuild;
    }

    public final void a(CallParticipant callParticipant) {
        SessionDescription sessionDescription;
        trace("maybeProcessRemoteAnswers, for " + callParticipant);
        if (!callParticipant.isCallAccepted()) {
            warn(callParticipant + " still not accepted call");
            return;
        }
        a aVar = (a) this.G.get(callParticipant.getParticipantId());
        if (aVar == null || !aVar.e || (sessionDescription = (SessionDescription) aVar.a.get(callParticipant.getAcceptedCallPeer())) == null) {
            return;
        }
        info("Found answer for " + callParticipant + ", peerid=" + callParticipant.getAcceptedCallPeer().getId() + ", apply it");
        aVar.c = sessionDescription;
        aVar.a.clear();
        ((PeerConnectionClient) this.C.get(callParticipant.getParticipantId())).setRemoteDescription(sessionDescription);
    }

    public final void a(PeerConnectionClient peerConnectionClient, PeerConnection.IceConnectionState iceConnectionState) {
        trace("maybeRestart, " + this);
        if (!isActive()) {
            warn(this + ": is not active yet");
            return;
        }
        if (!NetworkMonitor.isOnline()) {
            warn("No net connectivity");
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
            debug(peerConnectionClient + " has " + iceConnectionState + " state");
            if (peerConnectionClient.isReady() && peerConnectionClient.isStable()) {
                a aVar = (a) this.G.get(a(peerConnectionClient, this.C));
                if (aVar == null || aVar.d) {
                    return;
                }
                warn("Ice failed, restart " + peerConnectionClient);
                aVar.d = true;
                aVar.e = false;
                aVar.c = null;
                aVar.a.clear();
                peerConnectionClient.createOffer(true);
                return;
            }
            warn(peerConnectionClient + " not ready or not stable");
        }
    }

    public final void a(BadNetworkIndicatorConfig badNetworkIndicatorConfig) {
        final BadNetworkIndicatorConfig.DebugLoggingConfig debugLoggingConfig = this.d.getBadNetworkIndicatorConfig().getDebugLoggingConfig();
        P2PNetworkStatusReporter.create(badNetworkIndicatorConfig, this.f, new Function1() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.a((StatsObserver) obj);
            }
        }, new Function1() { // from class: ru.ok.android.webrtc.topology.direct.DirectCallTopology$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.a(debugLoggingConfig, (Double) obj);
            }
        });
    }

    public final /* synthetic */ Unit a(StatsObserver statsObserver) {
        getStats(statsObserver);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Unit a(BadNetworkIndicatorConfig.DebugLoggingConfig debugLoggingConfig, Double d) {
        Collection participants = getParticipants();
        HashMap map = new HashMap(participants.size());
        Iterator it = participants.iterator();
        while (it.hasNext()) {
            map.put(((CallParticipant) it.next()).getParticipantId(), Float.valueOf(d.floatValue()));
        }
        map.put(getCurrentUserParticipant().getParticipantId(), Float.valueOf(d.floatValue()));
        NetworkStatusNotification networkStatusNotification = new NetworkStatusNotification(map);
        debugLoggingConfig.log(this.f, getTag(), "send 'virtual' NetworkStatusNotification: " + networkStatusNotification);
        this.J.onNotificationReceived(networkStatusNotification);
        return Unit.INSTANCE;
    }

    public static CallParticipant.ParticipantId a(PeerConnectionClient peerConnectionClient, HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == peerConnectionClient) {
                return (CallParticipant.ParticipantId) entry.getKey();
            }
        }
        return null;
    }
}
