package ru.ok.android.webrtc.topology;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.PeerConnectionClient;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener;
import ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener;
import ru.ok.android.webrtc.listeners.collection.CallListenersCollection;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkConditionChange;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptationController;
import ru.ok.android.webrtc.mediaadaptation.NetworkConditionProvider;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.stat.data.FirstDataStat;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallTopology implements CallActiveSessionRoomParticipantsListener, CallVideoQualityUpdateListener, MutableMediaSettings.EventListener, MediaAdaptation$EventListener {
    public boolean b;
    public Runnable c;
    public final CallParams d;
    public final RTCStatistics e;
    public final RTCLog f;
    public final FirstDataStat g;
    public final LocalMediaStreamSource h;
    public final MutableMediaSettings j;
    public final CallParticipants k;
    public final CallListenersCollection l;
    public final MediaAdaptationController m;
    public EventListener n;
    public final TimeProvider o;
    public boolean q;
    public PeerVideoSettings r;
    public final ScreenCapturePermissionProvider s;
    public long t;
    public long u;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final ArrayList i = new ArrayList();
    public int p = 0;

    public interface EventListener {
        void onFingerprintChanged(CallTopology callTopology, CallParticipant callParticipant, long j);

        void onTopologyCreated(CallTopology callTopology);

        void onTopologyIceConnectionChange(CallTopology callTopology, PeerConnection.IceConnectionState iceConnectionState);

        void onTopologyOfferCreated(CallTopology callTopology, CallParticipant callParticipant, SessionDescription sessionDescription);

        void onTopologyRemoteVideoTrackAdded(CallTopology callTopology, CallParticipant callParticipant, String str);

        void onTopologyUpgradeProposed(CallTopology callTopology);
    }

    public CallTopology(CallParticipants callParticipants, MutableMediaSettings mutableMediaSettings, CallParams callParams, RTCLog rTCLog, RTCStatistics rTCStatistics, FirstDataStat firstDataStat, LocalMediaStreamSource localMediaStreamSource, CallListenersCollection callListenersCollection, MediaAdaptationController mediaAdaptationController, ScreenCapturePermissionProvider screenCapturePermissionProvider, TimeProvider timeProvider) {
        MiscHelper.throwIfNotMainThread();
        this.d = callParams;
        this.f = rTCLog;
        this.e = rTCStatistics;
        this.g = firstDataStat;
        this.k = callParticipants;
        this.j = mutableMediaSettings;
        this.l = callListenersCollection;
        callListenersCollection.addActiveSessionRoomParticipantsListener(this);
        callListenersCollection.addVideoQualityUpdateListener(this);
        mutableMediaSettings.addEventListener(this);
        this.h = localMediaStreamSource;
        this.m = mediaAdaptationController;
        this.s = screenCapturePermissionProvider;
        this.o = timeProvider;
    }

    public static String getStateAsString(int i) {
        return i == 0 ? "PASSIVE" : "ACTIVE";
    }

    public void clearRemoteVideoRenderers() {
    }

    public void createAnswerFor(CallParticipant.ParticipantId participantId, SessionDescription sessionDescription) {
    }

    public void createOfferFor(CallParticipant callParticipant, boolean z) {
    }

    public final void debug(String str) {
        this.f.log(getTag(), str);
    }

    public final void error(String str) {
        this.f.log(getTag(), str);
    }

    public abstract Runnable getConnectivityControlRunnable();

    public final CallParticipant getCurrentUserParticipant() {
        return this.k.getCurrentUserParticipant();
    }

    public long getIceGatheringStartTime() {
        return -1L;
    }

    public final List getIceServers() {
        return Collections.unmodifiableList(new ArrayList(this.i));
    }

    public abstract Topology getIdentity();

    public final MutableMediaSettings getMediaSettings() {
        return this.j;
    }

    public NetworkConditionProvider getNetworkConditionProvider() {
        return this.m;
    }

    public final CallParticipant getParticipant(CallParticipant.ParticipantId participantId) {
        if (participantId != null) {
            return this.k.getParticipant(participantId);
        }
        return null;
    }

    public final Collection getParticipants() {
        return this.k.getActiveSessionRoomParticipants();
    }

    public Map getScreenshareRecvStats() {
        return null;
    }

    public void getStats(StatsObserver statsObserver) {
    }

    public abstract String getTag();

    public void handleIceApplyPermissionChanged(boolean z) {
    }

    public void handleStateChanged(int i) {
    }

    public final boolean has(CallParticipant callParticipant) {
        return this.k.has(callParticipant);
    }

    public final void info(String str) {
        this.f.log(getTag(), str);
    }

    public final boolean is(Topology topology) {
        return getIdentity().equals(topology);
    }

    public final boolean isActive() {
        return this.p == 1;
    }

    public void maybeStartConnectivityControl() {
        if (this.b || this.d.getTimeouts().getNoPeerConnectionTimeoutMs() <= 0) {
            return;
        }
        if (this.c == null) {
            this.c = getConnectivityControlRunnable();
        }
        Runnable runnable = this.c;
        if (runnable != null) {
            this.a.postDelayed(runnable, this.d.getTimeouts().getNoPeerConnectionTimeoutMs());
            this.u = this.o.getMsSinceBoot();
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantUpdated(CallActiveSessionRoomParticipantsListener.UpdatedParams updatedParams) {
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsAdded(CallActiveSessionRoomParticipantsListener.AddedParams addedParams) {
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsChanged(CallActiveSessionRoomParticipantsListener.ChangedParams changedParams) {
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsDeAnonimized(CallActiveSessionRoomParticipantsListener.DeAnonParams deAnonParams) {
    }

    @Override // ru.ok.android.webrtc.listeners.CallActiveSessionRoomParticipantsListener
    public void onActiveParticipantsRemoved(CallActiveSessionRoomParticipantsListener.RemovedParams removedParams) {
    }

    public void onFirstDataReceived(PeerConnectionClient peerConnectionClient) {
        FirstDataStat firstDataStat = this.g;
        if (firstDataStat == null || firstDataStat.isReported()) {
            return;
        }
        final FirstDataStat firstDataStat2 = this.g;
        Objects.requireNonNull(firstDataStat2);
        requestStats(new StatsCallback() { // from class: ru.ok.android.webrtc.topology.CallTopology$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.topology.StatsCallback
            public final void onStatsReady(StatsCallback.Stats stats) {
                firstDataStat2.onFirstData(stats);
            }
        });
    }

    @Override // ru.ok.android.webrtc.MutableMediaSettings.EventListener
    public void onMediaSettingsChanged(MutableMediaSettings mutableMediaSettings) {
    }

    @Override // ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$EventListener
    public void onNetworkConditionChanged(MediaAdaptation$NetworkConditionChange mediaAdaptation$NetworkConditionChange) {
        if (isActive()) {
            PeerVideoSettings suggestedVideoSettings = mediaAdaptation$NetworkConditionChange.getSuggestedVideoSettings();
            if (suggestedVideoSettings == null) {
                suggestedVideoSettings = this.r;
            }
            updatePeerVideoSettings(suggestedVideoSettings);
        }
    }

    public void onPeerVideoSettingsChange(PeerVideoSettings peerVideoSettings) {
        this.r = peerVideoSettings;
        MediaAdaptationController mediaAdaptationController = this.m;
        if (mediaAdaptationController != null) {
            mediaAdaptationController.onPeerVideoSettingsChange(peerVideoSettings);
        } else {
            updatePeerVideoSettings(peerVideoSettings);
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallVideoQualityUpdateListener
    public void onVideoQualityUpdate(CallVideoQualityUpdateListener.VideoQualityUpdateParams videoQualityUpdateParams) {
    }

    public final void permitIceApply(boolean z) {
        MiscHelper.throwIfNotMainThread();
        if (z != this.q) {
            this.q = z;
            handleIceApplyPermissionChanged(z);
        }
    }

    public void presetVideoSettings(PeerVideoSettings peerVideoSettings) {
        this.r = peerVideoSettings;
        MediaAdaptationController mediaAdaptationController = this.m;
        if (mediaAdaptationController != null) {
            mediaAdaptationController.onPeerVideoSettingsChange(peerVideoSettings);
        }
    }

    public void release() {
        MiscHelper.throwIfNotMainThread();
        MediaAdaptationController mediaAdaptationController = this.m;
        if (mediaAdaptationController != null) {
            mediaAdaptationController.release();
        }
        this.j.removeEventListener(this);
        this.l.removeActiveSessionRoomParticipantsListener(this);
        this.n = null;
        stopConnectivityControl();
    }

    public void reportNetworkStat(long j, long j2) {
    }

    public void reportStats(RTCStat rTCStat) {
    }

    public void requestAsrDataChannel(boolean z) {
    }

    public void requestStats(StatsCallback statsCallback) {
    }

    public void setIceServers(List list) {
        MiscHelper.throwIfNotMainThread();
        this.i.clear();
        if (list != null) {
            this.i.addAll(list);
        }
    }

    public void setRemoteVideoRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
    }

    public final void setState(int i) {
        MiscHelper.throwIfNotMainThread();
        if (i != this.p) {
            this.p = i;
            handleStateChanged(i);
        }
    }

    public void setUseP2PRelay(boolean z) {
    }

    public void stopConnectivityControl() {
        Runnable runnable = this.c;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
    }

    public String toString() {
        return getTag() + '@' + MiscHelper.identity(this) + '{' + getStateAsString(this.p) + '}';
    }

    public final void trace(String str) {
        this.f.log(getTag(), str);
    }

    public void updateDisplayLayout(List list) {
    }

    public abstract void updatePeerVideoSettings(PeerVideoSettings peerVideoSettings);

    public final void warn(String str) {
        this.f.log(getTag(), str);
    }
}
