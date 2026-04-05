package ru.ok.android.webrtc.topology.server;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.webrtc.IceCandidate;
import org.webrtc.SessionDescription;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.PeerConnectionClient;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.codecs.CodecListEstimator;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.topology.server.ServerCallTopology;
import ru.ok.android.webrtc.utils.PreferencesHelper;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PeerConnectionWrapperBase implements PeerConnectionWrapper, PeerConnectionClient.EventListener {
    public static final Pattern p = Pattern.compile("a=ssrc:(\\d+)");
    public final CallParams a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final RTCStatistics e;
    public final RTCLog f;
    public final Signaling g;
    public final PreferencesHelper h;
    public final SharedPeerConnectionFactory i;
    public final HashSet j = new HashSet();
    public final CodecListEstimator k;
    public final AnimojiCore l;
    public final ServerCallTopology m;
    public PeerVideoSettings n;
    public final boolean o;

    public PeerConnectionWrapperBase(ServerCallTopology.Builder builder, ServerCallTopology serverCallTopology) {
        this.a = builder.m;
        this.b = builder.j;
        this.c = builder.k;
        this.d = builder.l;
        this.m = serverCallTopology;
        this.e = builder.p;
        this.f = builder.o;
        this.g = builder.i;
        this.h = builder.r;
        this.i = builder.a;
        this.l = builder.u;
        this.k = builder.n;
        this.o = builder.skipRequestReallocEnabled();
    }

    public final void debug(String str) {
        this.f.log(getTag(), str);
    }

    public void extractSsrcs(String str) {
        Matcher matcher = p.matcher(str);
        this.j.clear();
        while (matcher.find()) {
            this.j.add(matcher.group(1));
        }
    }

    public abstract String getTag();

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionAudioTrackAddEvent(PeerConnectionClient peerConnectionClient, String str) {
        debug("audio-mix enabled");
        this.m.dispatchPeerConnectionAudioTrackAddEvent(peerConnectionClient, str);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionClientFirstDataReceived(PeerConnectionClient peerConnectionClient) {
        this.m.onFirstDataReceived(peerConnectionClient);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionIceCandidate(PeerConnectionClient peerConnectionClient, IceCandidate iceCandidate) {
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionIceCandidatesRemoved(PeerConnectionClient peerConnectionClient, IceCandidate[] iceCandidateArr) {
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionRemoteVideoTrackAdded(PeerConnectionClient peerConnectionClient, String str) {
        this.m.dispatchPeerConnectionRemoteVideoTrackAdded(peerConnectionClient, str);
    }

    @Override // ru.ok.android.webrtc.PeerConnectionClient.EventListener
    public void onPeerConnectionRenegotiationNeeded(PeerConnectionClient peerConnectionClient) {
        warn("onPeerConnectionRenegotiationNeeded, " + peerConnectionClient);
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void onPeerVideoSettingsChange(PeerVideoSettings peerVideoSettings) {
        this.n = peerVideoSettings;
        updatePeerVideoSettings();
    }

    @Override // ru.ok.android.webrtc.topology.server.PeerConnectionWrapper
    public void onVideoQualityUpdate(VideoQualityUpdate videoQualityUpdate) {
        updateVideoQuality(videoQualityUpdate);
    }

    public void sendRequestAcceptProducer(SessionDescription sessionDescription, String str) {
        trace("sendRequestAcceptProducer," + this + ", sdp=" + sessionDescription.type.canonicalForm());
        try {
            this.g.send(SignalingProtocol.createRequestAcceptProducer(sessionDescription, this.j, str));
        } catch (JSONException unused) {
            this.f.reportException("PeerConnectionWrapperBase", "server.topology.send.accept.producer", new Exception("server.topology.send.accept.producer"));
        }
    }

    public void sendRequestAllocConsumer(SessionDescription sessionDescription) {
        String str;
        int i;
        PeerConnectionWrapperBase peerConnectionWrapperBase = this;
        Integer numValueOf = null;
        peerConnectionWrapperBase.trace("sendRequestAllocConsumer," + peerConnectionWrapperBase + ", sdp=" + (sessionDescription == null ? null : sessionDescription.type.canonicalForm()));
        try {
            int maxH264DecoderInstancesSupported = peerConnectionWrapperBase.k.getMaxH264DecoderInstancesSupported();
            if (peerConnectionWrapperBase.a.isVideoTracksCountEnabled()) {
                try {
                    int videoTracksCount = peerConnectionWrapperBase.a.getVideoTracksCount();
                    peerConnectionWrapperBase.f.log("PeerConnectionWrapperBase", "video tracks count enabled: " + videoTracksCount);
                    i = videoTracksCount;
                } catch (JSONException unused) {
                    str = "PeerConnectionWrapperBase";
                    peerConnectionWrapperBase.f.reportException(str, "server.topology.send.alloc.consumer", new Exception("server.topology.send.alloc.consumer"));
                }
            } else {
                peerConnectionWrapperBase.f.log("PeerConnectionWrapperBase", "video tracks count disabled");
                i = 0;
            }
            Signaling signaling = peerConnectionWrapperBase.g;
            if (!peerConnectionWrapperBase.a.getDisablePerfReport() && peerConnectionWrapperBase.h.containsEstimatedPerfIndex()) {
                numValueOf = Integer.valueOf(peerConnectionWrapperBase.h.getEstimatedPerfIndex());
            }
            str = "PeerConnectionWrapperBase";
            try {
                signaling.send(SignalingProtocol.createRequestAllocConsumer(sessionDescription, maxH264DecoderInstancesSupported, numValueOf, peerConnectionWrapperBase.a.getProducerCommandDataChannelVersion(), peerConnectionWrapperBase.a.isConsumerReapplyEnabled(), peerConnectionWrapperBase.a.isOnDemandTracksEnabled(), peerConnectionWrapperBase.a.isDataChannelScreenshareRecvEnabled(), peerConnectionWrapperBase.a.isDataChannelScreenshareSendEnabled(), PeerConnectionClient.isREDEnabledServer(), peerConnectionWrapperBase.l != null, peerConnectionWrapperBase.a.getAnimojiDataChannelVersion(), peerConnectionWrapperBase.a.getExperiments().isBackendRenderVmojiEnabled(), i, peerConnectionWrapperBase.a.isAsrOnlineEnabled(), peerConnectionWrapperBase.a.isFastScreenCaptureEnabled(), peerConnectionWrapperBase.a.isDeviceAudioShareEnabled()));
            } catch (JSONException unused2) {
                peerConnectionWrapperBase = this;
                peerConnectionWrapperBase.f.reportException(str, "server.topology.send.alloc.consumer", new Exception("server.topology.send.alloc.consumer"));
            }
        } catch (JSONException unused3) {
            str = "PeerConnectionWrapperBase";
        }
    }

    public void sendRequestRealloc() {
        if (this.o) {
            return;
        }
        this.g.send(SignalingProtocol.createRequestRealloc());
    }

    public final void trace(String str) {
        this.f.log(getTag(), str);
    }

    public abstract void updatePeerVideoSettings();

    public abstract void updateVideoQuality(VideoQualityUpdate videoQualityUpdate);

    public final void warn(String str) {
        this.f.log(getTag(), str);
    }
}
