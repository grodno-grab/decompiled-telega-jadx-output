package ru.ok.android.webrtc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.webrtc.AudioTrack;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.DataChannel;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.Loggable;
import org.webrtc.Logging;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLibraryLoader;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RTCStatsReport;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SessionDescription;
import org.webrtc.Size;
import org.webrtc.StatsObserver;
import org.webrtc.VideoEncoderObserver;
import org.webrtc.VideoFrame;
import org.webrtc.VideoTrack;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.FingerprintProcessor;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.PatchedVideoEncoderFactory;
import ru.ok.android.webrtc.PeerConnectionParameters;
import ru.ok.android.webrtc.PeerConnectionWebRtcParams;
import ru.ok.android.webrtc.animoji.recv.AnimojiReceiver;
import ru.ok.android.webrtc.animoji.send.AnimojiSender;
import ru.ok.android.webrtc.animoji.util.AnimojiChannelBehavior;
import ru.ok.android.webrtc.asr_online.data_channels.AsrOnlineReceiverImpl;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.visible.VisibleParticipants;
import ru.ok.android.webrtc.protocol.RtcCommandExecutor;
import ru.ok.android.webrtc.protocol.RtcNotificationReceiver;
import ru.ok.android.webrtc.protocol.commands.RequestAsrCommand;
import ru.ok.android.webrtc.protocol.impl.commands.RtcCommandExecutorImpl;
import ru.ok.android.webrtc.protocol.impl.notifications.RtcNotificationReceiverImpl;
import ru.ok.android.webrtc.protocol.impl.serializers.RtcCommandsJsonSerializer;
import ru.ok.android.webrtc.protocol.impl.serializers.RtcCommandsMsgPackSerializer;
import ru.ok.android.webrtc.protocol.impl.serializers.RtcNotificationsMsgPackSerializer;
import ru.ok.android.webrtc.protocol.impl.transport.DataChannelRtcTransport;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.screenshare.recv.ParticipantRendererCollection;
import ru.ok.android.webrtc.protocol.screenshare.recv.ScreenshareReceiver;
import ru.ok.android.webrtc.rtp.RtpSenderHelper;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.stat.NegotiationError;
import ru.ok.android.webrtc.stat.listener.ConnectionLogger;
import ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.utils.CodecPreferenceUtils;
import ru.ok.android.webrtc.utils.Consumer;
import ru.ok.android.webrtc.utils.IceCandidateLogger;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.utils.PCExecutor;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.video.VideoSettingsCalculator;
import ru.ok.android.webrtc.video.qualityupdate.VideoQualityUpdate;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.DefaultRemoteVideoTracks;
import ru.ok.android.webrtc.videotracks.ParticipantsAgnosticRemoteVideoTracks;
import ru.ok.android.webrtc.videotracks.RemoteVideoTracks;

/* JADX INFO: loaded from: classes5.dex */
public final class PeerConnectionClient implements LocalMediaStreamSource.EventListener, LocalMediaStreamSource.DataChannelScreenCaptureHolder, FingerprintProcessor.FingerprintChangedListener, PatchedVideoEncoderFactory.Listener, ParticipantRendererCollection {
    public static final Pattern q0 = Pattern.compile("^a=rtpmap:(\\d+) H264(/\\d+)+[\r]?$", 8);
    public static final Pattern r0 = Pattern.compile("^a=animoji:(\\d+)", 8);
    public static volatile PeerConnectionParameters s0 = null;
    public static final DefLoggable t0 = new DefLoggable();
    public final PCExecutor A;
    public final int B;
    public final Context C;
    public final RTCStatistics D;
    public final RTCLog E;
    public final CallParams F;
    public final CallParams.Experiments G;
    public final ScreenshareFirstFrameStat H;
    public final IceCandidateLogger I;
    public final RtcCommandExecutorImpl J;
    public final RtcNotificationReceiverImpl K;
    public final FingerprintProcessor L;
    public final boolean M;
    public final String[] N;
    public final String[] O;
    public volatile PeerConnection P;
    public boolean Q;
    public MediaConstraints R;
    public MediaConstraints S;
    public EventListener T;
    public final WeakReference U;
    public RtpSender V;
    public RtpSender W;
    public RtpSender X;
    public List Y;
    public RtpSender Z;
    public final boolean a;
    public final PeerConnection.IceTransportsType b;
    public LocalMediaStreamSource.LocalMediaStream b0;
    public final PeerConnection.VpnPreference c;
    public PeerConnection.IceGatheringState currentGatheringState;
    public final ScreenshareReceiver d;
    public volatile boolean d0;
    public boolean disableTCPCandidates;
    public final AsrOnlineReceiverImpl e;
    public volatile boolean e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public volatile boolean g0;
    public final boolean h;
    public final boolean i;
    public PeerVideoSettings i0;
    public final Integer j;
    public final VideoSettingsCalculator j0;
    public final Integer k;
    public final RemoteVideoTracks k0;
    public final AnimojiSender l;
    public final ScreenCapturePermissionProvider l0;
    public boolean m;
    public final boolean m0;
    public final AnimojiReceiver n;
    public final float n0;
    public final AnimojiChannelBehavior o;
    public final float o0;
    public final boolean p0;
    public final boolean t;
    public final RtpSenderHelper u;
    public final Integer v;
    public final SharedPeerConnectionFactory x;
    public final LocalMediaStreamSource y;
    public final ExecutorService z;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public final Handler w = new Handler(Looper.getMainLooper());
    public long iceGatheringStartTime = -1;
    public final ArrayList a0 = new ArrayList();
    public boolean c0 = true;
    public volatile boolean h0 = true;

    /* JADX INFO: renamed from: ru.ok.android.webrtc.PeerConnectionClient$9, reason: invalid class name */
    class AnonymousClass9 implements VideoEncoderObserver {
        public final /* synthetic */ boolean a;

        public AnonymousClass9(boolean z) {
            this.a = z;
        }

        public final /* synthetic */ void a(VideoEncoderObserver.EncoderInfo encoderInfo, PeerConnection peerConnection) {
            if (encoderInfo.isHardwareAccelerated()) {
                PeerConnectionClient.this.b0.throttleVideoSource(null, null);
            } else {
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                peerConnectionClient.b0.throttleVideoSource(Float.valueOf(peerConnectionClient.n0), Float.valueOf(PeerConnectionClient.this.o0));
            }
        }

        @Override // org.webrtc.VideoEncoderObserver
        public void onEncoderChanged(final VideoEncoderObserver.EncoderInfo encoderInfo) {
            RTCLog rTCLog = PeerConnectionClient.this.E;
            StringBuilder sb = new StringBuilder("Encoder for ");
            sb.append(this.a ? "camera" : "screen share");
            sb.append(" updated: ");
            sb.append(encoderInfo.getEncoderType());
            sb.append(", ");
            sb.append(encoderInfo.getImplementationName());
            sb.append(", isHw: ");
            sb.append(encoderInfo.isHardwareAccelerated());
            rTCLog.log("PCRTCClient", sb.toString());
            if (this.a) {
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                peerConnectionClient.a("onCameraEncoderInfoChanged", new a0(peerConnectionClient, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$9$$ExternalSyntheticLambda0
                    @Override // ru.ok.android.webrtc.utils.Consumer
                    public final void accept(Object obj) {
                        this.f$0.a(encoderInfo, (PeerConnection) obj);
                    }
                }));
            }
        }

        @Override // org.webrtc.VideoEncoderObserver
        public void release() {
            PeerConnectionClient.this.E.log("PCRTCClient", "Encoder observer released isCamera=(" + this.a + ")");
        }
    }

    public static final class Builder {
        public ScreenshareFirstFrameStat B;
        public TimeProvider E;
        public ScreenCapturePermissionProvider F;
        public PeerConnection.IceTransportsType G;
        public PeerConnection.VpnPreference H;
        public Call.PeerConnectionEventListener I;
        public SharedPeerConnectionFactory a;
        public LocalMediaStreamSource b;
        public ExecutorService c;
        public CallParams d;
        public Context e;
        public RTCStatistics f;
        public RTCLog g;
        public MappingProcessor x;
        public AnimojiSender y;
        public AnimojiReceiver z;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public boolean k = false;
        public boolean l = false;
        public boolean m = false;
        public boolean n = false;
        public String[] o = null;
        public String[] p = null;
        public int q = 0;
        public boolean r = false;
        public boolean s = false;
        public boolean t = false;
        public boolean u = false;
        public boolean v = false;
        public boolean w = false;
        public AnimojiChannelBehavior A = AnimojiChannelBehavior.NONE;
        public boolean C = false;
        public Integer D = null;

        public PeerConnectionClient build() {
            if (this.a != null && this.b != null && this.c != null && this.d != null && this.e != null && this.f != null && this.g != null && this.x != null && this.E != null) {
                return new PeerConnectionClient(this);
            }
            throw new IllegalStateException("failed to build peerConnectionClient" + this.a + " " + this.b + " " + this.c + " " + this.d + " " + this.e + " " + this.f + " " + this.g + " " + this.x + " " + this.E);
        }

        public Builder setAnimojiChannelBehavior(AnimojiChannelBehavior animojiChannelBehavior) {
            this.A = animojiChannelBehavior;
            return this;
        }

        public Builder setAnimojiReceiver(AnimojiReceiver animojiReceiver) {
            this.z = animojiReceiver;
            return this;
        }

        public Builder setAnimojiSender(AnimojiSender animojiSender) {
            this.y = animojiSender;
            return this;
        }

        public Builder setAsrEnabled(boolean z) {
            this.l = z;
            return this;
        }

        public Builder setAudioJitterBufferMaxPackets(Integer num) {
            this.D = num;
            return this;
        }

        public Builder setCallParams(CallParams callParams) {
            this.d = callParams;
            return this;
        }

        public Builder setCommandExecutorEnabled(boolean z) {
            this.h = z;
            return this;
        }

        public Builder setContext(Context context) {
            this.e = context;
            return this;
        }

        public Builder setDREDEnabled(boolean z) {
            this.u = z;
            return this;
        }

        public Builder setDataChannelAsrRecvEnabled(boolean z) {
            this.k = z;
            return this;
        }

        public Builder setDataChannelScreenshareRecvEnabled(boolean z) {
            this.j = z;
            return this;
        }

        public Builder setDataChannelScreenshareSendEnabled(boolean z) {
            this.m = z;
            return this;
        }

        public Builder setDtxDisabled(boolean z) {
            this.v = z;
            return this;
        }

        public Builder setExecutor(ExecutorService executorService) {
            this.c = executorService;
            return this;
        }

        public Builder setForceRelayPolicy(boolean z) {
            this.r = z;
            return this;
        }

        public Builder setIceTransportsType(PeerConnection.IceTransportsType iceTransportsType) {
            this.G = iceTransportsType;
            return this;
        }

        public Builder setLocalMediaStreamSource(LocalMediaStreamSource localMediaStreamSource) {
            this.b = localMediaStreamSource;
            return this;
        }

        public Builder setMappingProcessor(MappingProcessor mappingProcessor) {
            this.x = mappingProcessor;
            return this;
        }

        public Builder setNonOpusRemovalEnabled(boolean z) {
            this.w = z;
            return this;
        }

        public Builder setNotificationsReceiverEnabled(boolean z) {
            this.i = z;
            return this;
        }

        public Builder setPeerConnectionEventListener(Call.PeerConnectionEventListener peerConnectionEventListener) {
            this.I = peerConnectionEventListener;
            return this;
        }

        public Builder setRedEnabled(boolean z) {
            this.t = z;
            return this;
        }

        public Builder setRtcLog(RTCLog rTCLog) {
            this.g = rTCLog;
            return this;
        }

        public Builder setRtcStat(RTCStatistics rTCStatistics) {
            this.f = rTCStatistics;
            return this;
        }

        public Builder setSchema(int i) {
            this.q = i;
            return this;
        }

        public Builder setScreenCapturePermissionProvider(ScreenCapturePermissionProvider screenCapturePermissionProvider) {
            this.F = screenCapturePermissionProvider;
            return this;
        }

        public Builder setScreenshareFirstFrameStat(ScreenshareFirstFrameStat screenshareFirstFrameStat) {
            this.B = screenshareFirstFrameStat;
            return this;
        }

        public Builder setSharedPeerConnectionFactory(SharedPeerConnectionFactory sharedPeerConnectionFactory) {
            this.a = sharedPeerConnectionFactory;
            return this;
        }

        public Builder setSuspendBelowMinBitrate(boolean z) {
            this.C = z;
            return this;
        }

        public Builder setTimeProvider(TimeProvider timeProvider) {
            this.E = timeProvider;
            return this;
        }

        public Builder setVideoTracksCountEnabled(boolean z) {
            this.s = z;
            return this;
        }

        public Builder setVpnPreference(PeerConnection.VpnPreference vpnPreference) {
            this.H = vpnPreference;
            return this;
        }

        public Builder setWebRTCAudioCodecs(String[] strArr) {
            this.o = strArr;
            return this;
        }

        public Builder setWebRTCCodecFilteringEnabled(boolean z) {
            this.n = z;
            return this;
        }

        public Builder setWebRTCVideoCodecs(String[] strArr) {
            this.p = strArr;
            return this;
        }
    }

    public static class DefLoggable implements Loggable {
        public WeakReference a;

        @Override // org.webrtc.Loggable
        public void onLogMessage(String str, Logging.Severity severity, String str2) {
            RTCLog rTCLog;
            WeakReference weakReference = this.a;
            if (weakReference == null || str == null || str2 == null || (rTCLog = (RTCLog) weakReference.get()) == null) {
                return;
            }
            rTCLog.log(str2, str);
        }
    }

    public interface EventListener {
        void onPeerConnectionAudioTrackAddEvent(PeerConnectionClient peerConnectionClient, String str);

        void onPeerConnectionClientFirstDataReceived(PeerConnectionClient peerConnectionClient);

        void onPeerConnectionCreated(PeerConnectionClient peerConnectionClient);

        default void onPeerConnectionFingerprintChanged(PeerConnectionClient peerConnectionClient, long j) {
        }

        void onPeerConnectionIceCandidate(PeerConnectionClient peerConnectionClient, IceCandidate iceCandidate);

        void onPeerConnectionIceCandidatesRemoved(PeerConnectionClient peerConnectionClient, IceCandidate[] iceCandidateArr);

        void onPeerConnectionIceConnectionChange(PeerConnectionClient peerConnectionClient, PeerConnection.IceConnectionState iceConnectionState);

        void onPeerConnectionLocalDescription(PeerConnectionClient peerConnectionClient, SessionDescription sessionDescription);

        void onPeerConnectionRemoteDescription(PeerConnectionClient peerConnectionClient, SessionDescription sessionDescription);

        void onPeerConnectionRemoteVideoTrackAdded(PeerConnectionClient peerConnectionClient, String str);

        void onPeerConnectionRenegotiationNeeded(PeerConnectionClient peerConnectionClient);

        void onPeerConnectionSignalingState(PeerConnectionClient peerConnectionClient, PeerConnection.SignalingState signalingState);
    }

    public PeerConnectionClient(Builder builder) {
        SharedPeerConnectionFactory sharedPeerConnectionFactory;
        CallParams callParams;
        RTCLog rTCLog;
        int i = builder.q;
        this.B = i;
        Context applicationContext = builder.e.getApplicationContext();
        this.C = applicationContext;
        RTCStatistics rTCStatistics = builder.f;
        this.D = rTCStatistics;
        RTCLog rTCLog2 = builder.g;
        this.E = rTCLog2;
        CallParams callParams2 = builder.d;
        this.F = callParams2;
        CallParams.Experiments experiments = callParams2.getExperiments();
        this.G = experiments;
        this.u = new RtpSenderHelper(builder.d.getAudioAdaptationParams(), rTCLog2);
        final SharedPeerConnectionFactory sharedPeerConnectionFactory2 = builder.a;
        this.x = sharedPeerConnectionFactory2;
        ExecutorService executor = sharedPeerConnectionFactory2 != null ? sharedPeerConnectionFactory2.getExecutor() : builder.c;
        this.z = executor;
        this.M = builder.n;
        this.N = builder.o;
        this.O = builder.p;
        this.t = builder.C;
        this.v = builder.D;
        this.A = executor == null ? new PCExecutor(rTCStatistics) : null;
        this.y = builder.b;
        this.disableTCPCandidates = callParams2.getDisableTCPCandidates();
        this.I = new IceCandidateLogger(rTCStatistics, rTCLog2, i);
        MappingProcessor mappingProcessor = builder.x;
        if (builder.I != null) {
            this.U = new WeakReference(builder.I);
        }
        if (builder.h) {
            this.J = new RtcCommandExecutorImpl.Builder().setSerializer(callParams2.getProducerCommandDataChannelVersion() == 3 ? new RtcCommandsMsgPackSerializer(mappingProcessor) : new RtcCommandsJsonSerializer(callParams2)).setLog(rTCLog2).build();
        } else {
            this.J = null;
        }
        if (builder.i) {
            this.K = new RtcNotificationReceiverImpl.Builder().setSerializer(new RtcNotificationsMsgPackSerializer(mappingProcessor, rTCLog2)).setLog(rTCLog2).build();
        } else {
            this.K = null;
        }
        this.m0 = experiments.isVideoDegradationForSwCodecEnabled();
        this.n0 = experiments.getSwCodecFrameSizeReduction();
        this.o0 = experiments.getSwCodecFrameRateReduction();
        Future futureSubmit = (executor == null || sharedPeerConnectionFactory2 == null) ? null : executor.submit(new Callable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PeerConnectionClient.a(sharedPeerConnectionFactory2);
            }
        });
        if (!builder.j || futureSubmit == null) {
            this.d = null;
        } else {
            this.d = new ScreenshareReceiver(builder.g, mappingProcessor, futureSubmit, this, builder.E);
        }
        if (builder.k) {
            this.e = new AsrOnlineReceiverImpl(mappingProcessor);
        } else {
            this.e = null;
        }
        this.m = builder.l;
        this.L = new FingerprintProcessor(this);
        PeerConnection.IceTransportsType iceTransportsType = builder.G;
        this.b = iceTransportsType;
        this.c = builder.H;
        this.a = iceTransportsType == null && builder.r;
        this.f = builder.t;
        this.h = builder.u;
        this.g = builder.v;
        this.i = builder.w;
        CallParams.AudioAdaptationParams audioAdaptationParams = callParams2.getAudioAdaptationParams();
        if (audioAdaptationParams != null) {
            this.j = audioAdaptationParams.getPTimeMaxMs();
            this.k = audioAdaptationParams.getPTimeMinMs();
        } else {
            this.j = null;
            this.k = null;
        }
        if (builder.s) {
            sharedPeerConnectionFactory = sharedPeerConnectionFactory2;
            callParams = callParams2;
            rTCLog = rTCLog2;
            this.k0 = new ParticipantsAgnosticRemoteVideoTracks(new x(this), rTCLog2, e(), mappingProcessor, callParams);
        } else {
            sharedPeerConnectionFactory = sharedPeerConnectionFactory2;
            callParams = callParams2;
            rTCLog = rTCLog2;
            this.k0 = new DefaultRemoteVideoTracks(new x(this), rTCLog, e(), mappingProcessor, callParams);
        }
        this.l = builder.y;
        this.n = builder.z;
        this.o = builder.A;
        this.H = builder.B;
        if (sharedPeerConnectionFactory != null) {
            sharedPeerConnectionFactory.addEncoderFactoryListener(this);
        }
        this.j0 = new VideoSettingsCalculator(sharedPeerConnectionFactory, applicationContext, callParams, rTCLog);
        this.l0 = builder.F;
        this.p0 = builder.m;
    }

    public static /* synthetic */ EglBase.Context a(SharedPeerConnectionFactory sharedPeerConnectionFactory) {
        EglBase eglBase = sharedPeerConnectionFactory.getEglBase();
        if (eglBase != null) {
            return eglBase.getEglBaseContext();
        }
        return null;
    }

    public static String getFieldTrials(CallParams.AudioRedundancyParams audioRedundancyParams, CallParams.AudioAdaptationParams audioAdaptationParams, String str) {
        return (s0 == null ? new PeerConnectionWebRtcParams.Builder().build() : s0.getWebRtcParams()).getFieldTrialsAsString(audioRedundancyParams, audioAdaptationParams, str);
    }

    public static void init(Context context, PeerConnectionParameters peerConnectionParameters, NativeLibraryLoader nativeLibraryLoader) {
        if (s0 == null) {
            if (peerConnectionParameters == null) {
                peerConnectionParameters = new PeerConnectionParameters.Builder().build();
            }
            RTCLog logger = peerConnectionParameters.getLogger();
            if (logger != null) {
                DefLoggable defLoggable = t0;
                defLoggable.getClass();
                defLoggable.a = new WeakReference(logger);
            }
            PeerConnectionFactory.InitializationOptions.Builder injectableLogger = PeerConnectionFactory.InitializationOptions.builder(context.getApplicationContext()).setInjectableLogger(t0, Logging.Severity.LS_VERBOSE);
            if (nativeLibraryLoader != null) {
                injectableLogger.setNativeLibraryLoader(nativeLibraryLoader);
            }
            PeerConnectionFactory.initialize(injectableLogger.createInitializationOptions());
            s0 = peerConnectionParameters;
        }
    }

    public static boolean isEarlyAudioRecordingEnabled() {
        return (s0 == null ? new PeerConnectionWebRtcParams.Builder().build() : s0.getWebRtcParams()).isEarlyAudioRecordingEnabled();
    }

    public static boolean isOpusDREDEnabled(boolean z) {
        return (s0 == null ? new PeerConnectionWebRtcParams.Builder().build() : s0.getWebRtcParams()).isOpusDREDEnabled(z);
    }

    public static boolean isREDEnabledP2P() {
        return (s0 == null ? new PeerConnectionWebRtcParams.Builder().build() : s0.getWebRtcParams()).isREDEnabledP2P();
    }

    public static boolean isREDEnabledServer() {
        return (s0 == null ? new PeerConnectionWebRtcParams.Builder().build() : s0.getWebRtcParams()).isREDEnabledServer();
    }

    public void addRemoteIceCandidate(final IceCandidate iceCandidate) {
        this.E.log("PCRTCClient", "addRemoteIceCandidate, " + this);
        a("addRemoteIceCandidate", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda22
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(iceCandidate, (PeerConnection) obj);
            }
        }));
    }

    public void applyMediaSettings(final MutableMediaSettings mutableMediaSettings) {
        final ScreenCapturePermissionProvider screenCapturePermissionProvider = this.l0;
        if (screenCapturePermissionProvider == null) {
            this.E.reportException("PCRTCClient", "No permission provider passed", new IllegalStateException("No permission provider passed"));
            return;
        }
        boolean zIsScreenCaptureEnabled = mutableMediaSettings.isScreenCaptureEnabled();
        if (zIsScreenCaptureEnabled != this.f0) {
            this.f0 = zIsScreenCaptureEnabled;
            a("screenCaptureEnable", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(mutableMediaSettings, screenCapturePermissionProvider);
                }
            });
        }
    }

    public void assertPCExecutorThread() {
        PCExecutor pCExecutor = this.A;
        if ((pCExecutor == null || !pCExecutor.isExecuterThread()) && this.z == null) {
            final RuntimeException runtimeException = new RuntimeException();
            this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda32
                @Override // java.lang.Runnable
                public final void run() {
                    PeerConnectionClient.a(runtimeException);
                }
            });
        }
    }

    public final /* synthetic */ void b(String str) {
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionRemoteVideoTrackAdded(this, str);
        }
    }

    public final /* synthetic */ void c(final String str) {
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(str);
            }
        });
    }

    public void clearRemoteVideoRenderers() {
        this.k0.clearRemoteVideoRenderers();
    }

    public void clearRemoteVideoRenderersForParticipant(String str, CallParticipant.ParticipantId participantId) {
        this.k0.clearRemoteVideoRenderersForParticipant(str, participantId);
    }

    public void close() {
        a(false);
    }

    public void createAnswer() {
        this.E.log("PCRTCClient", "createAnswer, " + this);
        this.h0 = false;
        a("createAnswer", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda48
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a((PeerConnection) obj);
            }
        }));
    }

    public void createOffer(final boolean z) {
        this.E.log("PCRTCClient", "createOffer, " + this + " iceRestart=" + z);
        if (z) {
            this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g();
                }
            });
        }
        this.h0 = false;
        a("createOffer", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda4
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(z, (PeerConnection) obj);
            }
        }));
    }

    public void createPeerConnection(final List list) {
        if (s0 == null) {
            this.E.log("PCRTCClient", "Creating peer connection without initializing factory.");
            return;
        }
        if (!this.e0) {
            this.e0 = true;
            a("createPeerConnection", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.f$0.b(list);
                }
            });
            return;
        }
        this.E.log("PCRTCClient", this + ": creation of a peer connection is already scheduled");
    }

    public void createPeerConnectionFactory() {
        this.P = null;
        this.Q = false;
        this.V = null;
        this.W = null;
        this.X = null;
        this.Z = null;
        a("createPeerConnectionFactoryInternal", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void d() {
        this.E.log("PCRTCClient", "createPeerConnectionInternal, " + this);
        if (this.Q) {
            this.E.log("PCRTCClient", this + ": fatal error occurred");
            return;
        }
        PeerConnectionFactory factory = this.x.getFactory();
        if (factory == null) {
            this.E.log("PCRTCClient", this + ": no peer connection factory");
            return;
        }
        this.E.log("PCRTCClient", this + ": peer connection constraints: " + this.R.toString());
        PeerConnection.RTCConfiguration rTCConfigurationA = a(this.Y);
        assertPCExecutorThread();
        final ConnectionLogger connectionLogger = new ConnectionLogger(this.E);
        this.P = factory.createPeerConnection(rTCConfigurationA, this.R, new PeerConnection.Observer() { // from class: ru.ok.android.webrtc.PeerConnectionClient.2
            @Override // org.webrtc.PeerConnection.Observer
            public void onAddStream(MediaStream mediaStream) {
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                peerConnectionClient.E.log("PCRTCClient", "handlePeerConnectionAddStream, " + peerConnectionClient + ", stream =" + MiscHelper.identity2(mediaStream) + ", video tracks=" + MiscHelper.identity((List) mediaStream.videoTracks));
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                peerConnectionClient.E.log("PCRTCClient", "handlePeerConnectionAddTrack, " + peerConnectionClient + ", receiver=" + rtpReceiver + ", streams=" + MiscHelper.identity((Object[]) mediaStreamArr));
                peerConnectionClient.a(rtpReceiver);
                peerConnectionClient.k0.handleVideoTracks(rtpReceiver, mediaStreamArr);
                peerConnectionClient.a(mediaStreamArr);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onConnectionChange(PeerConnection.PeerConnectionState peerConnectionState) {
                PeerConnectionClient.this.a(peerConnectionState);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onDataChannel(DataChannel dataChannel) {
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                peerConnectionClient.getClass();
                if ("animoji".equals(dataChannel.label()) && peerConnectionClient.o == AnimojiChannelBehavior.EXPECT_SENDRECV) {
                    DataChannelRtcTransport dataChannelRtcTransport = new DataChannelRtcTransport(dataChannel, peerConnectionClient.E);
                    AnimojiReceiver animojiReceiver = peerConnectionClient.n;
                    if (animojiReceiver != null) {
                        animojiReceiver.setTransport(dataChannelRtcTransport);
                    }
                    AnimojiSender animojiSender = peerConnectionClient.l;
                    if (animojiSender != null) {
                        animojiSender.setTransport(dataChannelRtcTransport);
                    }
                }
                peerConnectionClient.E.log("handlePeerConnectionDataChannel", "created channel: " + dataChannel.label() + "/" + dataChannel.id());
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onIceCandidate(IceCandidate iceCandidate) {
                PeerConnectionClient.this.a(iceCandidate);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
                PeerConnectionClient.this.a(iceCandidateArr);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
                PeerConnectionClient.this.a(iceConnectionState);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onIceConnectionReceivingChange(boolean z) {
                PeerConnectionClient.this.getClass();
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState) {
                PeerConnectionClient.this.a(iceGatheringState);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onRemoveStream(MediaStream mediaStream) {
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                peerConnectionClient.E.log("PCRTCClient", "handlePeerConnectionRemoveStream, " + peerConnectionClient + ", stream=" + MiscHelper.identity2(mediaStream));
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onRenegotiationNeeded() {
                PeerConnectionClient.this.f();
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
                connectionLogger.onSelectedCandidatePairChanged(candidatePairChangeEvent);
                PeerConnectionClient.this.a(candidatePairChangeEvent);
            }

            @Override // org.webrtc.PeerConnection.Observer
            public void onSignalingChange(PeerConnection.SignalingState signalingState) {
                PeerConnectionClient.this.a(signalingState);
            }
        });
        if (this.P == null) {
            throw new IllegalStateException("peerconnection is null");
        }
        if (this.B != 2) {
            LocalMediaStreamSource.LocalMediaStream mediaStream = this.y.getMediaStream();
            this.b0 = mediaStream;
            if (mediaStream != null) {
                this.E.log("PCRTCClient", this + ": has " + MiscHelper.identity2(this.b0));
                Size cameraVideoSize = this.b0.getCameraVideoSize();
                this.r = cameraVideoSize.width;
                this.s = cameraVideoSize.height;
                this.q = this.b0.getScreenShareVideoHeight();
                this.p = this.b0.getScreenShareVideoWidth();
                this.j0.setCameraHeight(this.s);
                this.j0.setCameraWidth(this.r);
                this.j0.setScreenShareHeight(this.b0.getScreenShareVideoHeight());
                this.j0.setScreenShareWidth(this.b0.getScreenShareVideoWidth());
                PeerConnection peerConnection = this.P;
                LocalMediaStreamSource.LocalMediaStream localMediaStream = this.b0;
                List<String> listSingletonList = Collections.singletonList(localMediaStream.getStreamId());
                AudioTrack audioTrack = localMediaStream.getAudioTrack();
                if (audioTrack != null) {
                    this.W = this.u.setUpAudioSender(peerConnection.addTrack(audioTrack, listSingletonList));
                }
                VideoTrack cameraTrack = localMediaStream.getCameraTrack();
                if (cameraTrack != null) {
                    this.V = this.u.setUpVideoSender(peerConnection.addTrack(cameraTrack, listSingletonList));
                }
                c(peerConnection);
                RtpSender rtpSender = this.V;
                if (this.m0 && rtpSender != null) {
                    rtpSender.setVideoEncoderObserver(new AnonymousClass9(true));
                }
                this.E.log("PCRTCClient", this + ": " + MiscHelper.identity2(this.W) + "(audio) created");
                this.E.log("PCRTCClient", this + ": " + MiscHelper.identity2(this.V) + "(video) created");
                l();
                this.b0.addEventListener(this);
                if (this.p0) {
                    this.b0.initDataChannelScreenShareSender(this, a("consumerScreenShare", new DataChannel.Init()));
                }
            }
        }
        if (this.J != null) {
            this.J.setTransport(a("producerCommand", new DataChannel.Init()));
        }
        if (this.K != null) {
            this.K.setTransport(a("producerNotification", new DataChannel.Init()));
        }
        ScreenshareReceiver screenshareReceiver = this.d;
        if (screenshareReceiver != null) {
            screenshareReceiver.setTransport(a("producerScreenShare", new DataChannel.Init()));
        }
        if (this.e != null) {
            this.e.setTransport(a("asr", new DataChannel.Init()));
        }
        AnimojiChannelBehavior animojiChannelBehavior = this.o;
        if (animojiChannelBehavior == AnimojiChannelBehavior.CREATE_SENDRECV || animojiChannelBehavior == AnimojiChannelBehavior.CREATE_FIXED_ID) {
            DataChannel.Init init = new DataChannel.Init();
            if (this.o == AnimojiChannelBehavior.CREATE_FIXED_ID) {
                init.id = 1;
                init.negotiated = true;
            }
            DataChannelRtcTransport dataChannelRtcTransportA = a("animoji", init);
            AnimojiSender animojiSender = this.l;
            if (animojiSender != null) {
                animojiSender.setTransport(dataChannelRtcTransportA);
            }
            AnimojiReceiver animojiReceiver = this.n;
            if (animojiReceiver != null) {
                animojiReceiver.setTransport(dataChannelRtcTransportA);
            }
        }
        this.E.log("PCRTCClient", this + ": peer connection created");
    }

    @Override // ru.ok.android.webrtc.protocol.screenshare.recv.ParticipantRendererCollection
    public void deliverScreenCaptureFrame(CallParticipant.ParticipantId participantId, VideoFrame videoFrame) {
        ScreenshareFirstFrameStat screenshareFirstFrameStat = this.H;
        if (screenshareFirstFrameStat != null) {
            screenshareFirstFrameStat.onScreenShareFrame(participantId, videoFrame);
        }
        this.k0.deliverScreenCaptureFrame(participantId, videoFrame);
    }

    public final RemoteVideoTracks.Listener e() {
        return new RemoteVideoTracks.Listener() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda27
            @Override // ru.ok.android.webrtc.videotracks.RemoteVideoTracks.Listener
            public final void onPeerConnectionRemoteVideoTrackAdded(String str) {
                this.f$0.c(str);
            }
        };
    }

    public final void f() {
        this.E.log("PCRTCClient", "handlePeerConnectionRenegotiationNeeded, " + this);
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda41
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i();
            }
        });
    }

    public final void g() {
        WeakReference weakReference = this.U;
        Call.PeerConnectionEventListener peerConnectionEventListener = weakReference == null ? null : (Call.PeerConnectionEventListener) weakReference.get();
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onIceRestart();
        }
    }

    public AsrOnlineReceiverImpl getAsrOnlineReceiver() {
        return this.e;
    }

    public RtcCommandExecutor getCommandExecutor() {
        RtcCommandExecutorImpl rtcCommandExecutorImpl = this.J;
        if (rtcCommandExecutorImpl != null) {
            return rtcCommandExecutorImpl;
        }
        throw new IllegalStateException("Command executor is not enabled");
    }

    public PeerConnection.IceConnectionState getIceConnectionState() {
        PeerConnection peerConnection = this.P;
        if (peerConnection == null) {
            return null;
        }
        try {
            return peerConnection.iceConnectionState();
        } catch (Exception e) {
            this.E.reportException("PCRTCClient", "pc.conn.state", e);
            return null;
        }
    }

    public long getIceGatheringStartTime() {
        return this.iceGatheringStartTime;
    }

    public RtcNotificationReceiver getNotificationReceiver() {
        RtcNotificationReceiverImpl rtcNotificationReceiverImpl = this.K;
        if (rtcNotificationReceiverImpl != null) {
            return rtcNotificationReceiverImpl;
        }
        throw new IllegalStateException("Notifications receiver is not enabled");
    }

    public Map getScreenshareRecvStats() {
        ScreenshareReceiver screenshareReceiver = this.d;
        if (screenshareReceiver == null) {
            return null;
        }
        return screenshareReceiver.getStats();
    }

    public void getStats(final StatsObserver statsObserver) {
        a("getStats.legacy", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda21
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(statsObserver, (PeerConnection) obj);
            }
        }));
    }

    public final /* synthetic */ void h() {
        this.e0 = false;
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionCreated(this);
        }
    }

    public final /* synthetic */ void i() {
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionRenegotiationNeeded(this);
        }
    }

    public boolean isCreationScheduled() {
        return this.e0;
    }

    public boolean isReady() {
        return (this.d0 || this.e0 || this.P == null) ? false : true;
    }

    public boolean isReadyForIceCandidates() {
        return this.g0;
    }

    public boolean isSetRemoteDescriptionNeeded() {
        return this.P != null && this.P.signalingState() == PeerConnection.SignalingState.STABLE && this.P.getRemoteDescription() == null;
    }

    public boolean isStable() {
        return this.h0;
    }

    public final /* synthetic */ void j() {
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionClientFirstDataReceived(this);
        }
    }

    public final /* synthetic */ void k() {
        this.Q = true;
    }

    public final void l() {
        LocalMediaStreamSource.LocalMediaStream localMediaStream = this.b0;
        if (localMediaStream != null) {
            this.E.log("PCRTCClient", "maybeUpdateSenders, " + this + ", " + MiscHelper.identity2(localMediaStream));
            if (n() != null) {
                localMediaStream.bindTracksWith(this.W, this.V);
            }
        }
    }

    public final void m() {
        a();
        AnimojiSender animojiSender = this.l;
        if (animojiSender != null) {
            animojiSender.release();
        }
        AnimojiReceiver animojiReceiver = this.n;
        if (animojiReceiver != null) {
            animojiReceiver.release();
        }
        this.E.log("PCRTCClient", this + ": " + MiscHelper.identity2(this) + " was released");
    }

    public final PeerConnection n() {
        if (this.P != null && !this.d0 && !this.Q) {
            return this.P;
        }
        StringBuilder sb = new StringBuilder();
        if (this.P == null) {
            sb.append("No web-rtc peer connection");
        }
        if (this.Q) {
            if (sb.length() > 0) {
                sb.append(", fatal error occurred");
            } else {
                sb.append("Fatal error occurred");
            }
        }
        if (this.d0) {
            this.E.log("PCRTCClient", this + ": (closed) " + ((Object) sb));
            return null;
        }
        this.E.log("PCRTCClient", this + ": (unclosed null peer connection) " + ((Object) sb));
        return null;
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamSource.DataChannelScreenCaptureHolder
    public void onDataChannelScreenCapturerBound() {
        this.E.log("PCRTCClient", "Data channel screen capturer bound to " + this);
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamSource.DataChannelScreenCaptureHolder
    public void onDataChannelScreenCapturerUnbound() {
        this.E.log("PCRTCClient", "Data channel screen capturer unbound from " + this);
    }

    @Override // ru.ok.android.webrtc.FingerprintProcessor.FingerprintChangedListener
    public void onFingerprintChanged(long j) {
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionFingerprintChanged(this, j);
        }
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamSource.EventListener
    public void onLocalMediaStreamChanged(LocalMediaStreamSource.LocalMediaStream localMediaStream) {
        this.E.log("PCRTCClient", "onLocalMediaStreamChanged, " + this + " ms=" + MiscHelper.identity2(localMediaStream));
        final Size cameraVideoSize = localMediaStream.getCameraVideoSize();
        final int screenShareVideoWidth = localMediaStream.getScreenShareVideoWidth();
        final int screenShareVideoHeight = localMediaStream.getScreenShareVideoHeight();
        a("maybeUpdateSenders", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda5
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(cameraVideoSize, screenShareVideoWidth, screenShareVideoHeight, (PeerConnection) obj);
            }
        }));
    }

    @Override // ru.ok.android.webrtc.PatchedVideoEncoderFactory.Listener
    public void onNewCodecIsCreating(String str) {
        a("onNewCodecIsCreating", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda2
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.b((PeerConnection) obj);
            }
        }));
    }

    public void onVisibleSetChanged(VisibleParticipants visibleParticipants) {
        ScreenshareReceiver screenshareReceiver = this.d;
        if (screenshareReceiver != null) {
            screenshareReceiver.setVisibleParticipants(visibleParticipants);
        }
    }

    public void release() {
        a(true);
    }

    public void removeRemoteIceCandidates(final IceCandidate[] iceCandidateArr) {
        this.E.log("PCRTCClient", "removeRemoteIceCandidates, " + this);
        a("removeRemoteIceCandidates", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda20
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ((PeerConnection) obj).removeIceCandidates(iceCandidateArr);
            }
        }));
    }

    public void setAsrEnabled(boolean z) {
        this.m = z;
    }

    public void setConfig(final List list) {
        this.E.log("PCRTCClient", "setConfig, servers=" + list + ", " + this);
        a("setConfig", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda11
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(list, (PeerConnection) obj);
            }
        }));
    }

    public void setEventListener(EventListener eventListener) {
        this.T = eventListener;
    }

    public void setPeerVideoSettings(PeerVideoSettings peerVideoSettings) {
        if (peerVideoSettings == null || peerVideoSettings.equals(this.i0)) {
            return;
        }
        PeerVideoSettings peerVideoSettings2 = this.i0;
        final boolean z = (peerVideoSettings2 == null || Objects.equals(peerVideoSettings2.getSource(), peerVideoSettings.getSource())) ? false : true;
        this.i0 = peerVideoSettings;
        this.j0.setPeerVideoSettings(peerVideoSettings);
        this.E.log("PCRTCClient", "setPeerVideoSettings, " + this + " settings=" + peerVideoSettings.toString());
        a("setPeerVideoSettings", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda8
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.b(z, (PeerConnection) obj);
            }
        }));
    }

    public void setRemoteDescription(final SessionDescription sessionDescription) {
        this.E.log("PCRTCClient", "setRemoteDescription, " + this + ", sdp=" + sessionDescription.type);
        this.h0 = false;
        this.g0 = false;
        this.I.markIceStart();
        a("setRemoteDescription", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda12
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.b(sessionDescription, (PeerConnection) obj);
            }
        }));
    }

    public void setRemoteVideoRenderers(String str, CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        this.k0.setRemoteVideoRenderers(str, callVideoTrackParticipantKey, list);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(MiscHelper.identity(this));
        sb.append('@');
        int i = this.B;
        sb.append(i != 0 ? i != 1 ? i != 2 ? "?" : "Receive" : "Send" : "SendReceive");
        sb.append("PeerConnection@");
        sb.append(MiscHelper.identity(this.P));
        return sb.toString();
    }

    public void updateVideoQuality(final VideoQualityUpdate videoQualityUpdate) {
        if (videoQualityUpdate.equals(this.j0.getVideoQualityUpdateBySource(videoQualityUpdate.getSource()))) {
            return;
        }
        this.j0.setVideoQualityUpdate(videoQualityUpdate);
        this.E.log("PCRTCClient", "updateVideoQuality, " + this + " update=" + videoQualityUpdate);
        a("updateVideoQuality", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda34
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(videoQualityUpdate, (PeerConnection) obj);
            }
        }));
    }

    public final void c() {
        this.E.log("PCRTCClient", "createPeerConnectionFactoryInternal, " + this);
        this.Q = false;
    }

    public final /* synthetic */ void e(String str) {
        a("set sdp error " + str, "set.sdp2");
        this.D.log(StatKeys.callError, "setSdpFailed", (String) null);
    }

    public final void a(Size size, int i, int i2, PeerConnection peerConnection) {
        l();
        int i3 = size.width;
        int i4 = size.height;
        if (this.r != i3 || this.s != i4) {
            this.j0.setCameraHeight(i4);
            this.j0.setCameraWidth(i3);
            this.E.log("PCRTCClient", "Camera video size changed: " + this.r + "x" + this.s + " -> " + i3 + "x" + i4);
            this.r = i3;
            this.s = i4;
            b(peerConnection, false);
        }
        if (this.p == i && this.q == i2) {
            return;
        }
        this.j0.setScreenShareWidth(i);
        this.j0.setScreenShareHeight(i2);
        this.p = i;
        this.q = i2;
        a(peerConnection, false);
    }

    public final /* synthetic */ void b(PeerConnection peerConnection) {
        b(peerConnection, false);
        a(peerConnection, false);
    }

    public void getStats(final StatsCallback statsCallback) {
        a("getStats.new", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda9
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ((PeerConnection) obj).getStats(new RTCStatsCollectorCallback() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda23
                    @Override // org.webrtc.RTCStatsCollectorCallback
                    public final void onStatsDelivered(RTCStatsReport rTCStatsReport) {
                        statsCallback.onStatsReady(new StatsCallback.Stats(rTCStatsReport));
                    }
                });
            }
        }));
    }

    public final /* synthetic */ void c(final NegotiationError negotiationError) {
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda38
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(negotiationError);
            }
        });
    }

    public final /* synthetic */ void e(final NegotiationError negotiationError) {
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda42
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(negotiationError);
            }
        });
    }

    public final /* synthetic */ void b(boolean z, PeerConnection peerConnection) {
        b(peerConnection, z);
        a(peerConnection, z);
    }

    public final void c(SessionDescription sessionDescription) {
        FingerprintProcessor fingerprintProcessor = this.L;
        String str = sessionDescription.description;
        if (fingerprintProcessor.a) {
            fingerprintProcessor.localFp = 0L;
            fingerprintProcessor.remoteFp = 0L;
            fingerprintProcessor.a = false;
        }
        long jA = FingerprintProcessor.a(str);
        fingerprintProcessor.remoteFp = jA;
        long j = fingerprintProcessor.localFp;
        if (j != 0 && jA != 0) {
            fingerprintProcessor.a = true;
            fingerprintProcessor.b.onFingerprintChanged(jA ^ j);
        }
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionRemoteDescription(this, sessionDescription);
        }
    }

    public final void b(PeerConnection peerConnection, boolean z) {
        try {
            a(peerConnection, z, false, this.V);
        } catch (IllegalStateException e) {
            this.E.log("PCRTCClient", "IllegalStateException, " + this + " ex=" + e);
        } catch (Exception e2) {
            this.E.log("PCRTCClient", "Exception, " + this + " ex=" + e2);
        }
    }

    public final void b(List list) throws Exception {
        try {
            if (this.P != null) {
                this.E.log("PCRTCClient", toString() + ": peer connection is already created");
                return;
            }
            this.Y = list;
            b();
            d();
            this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.h();
                }
            });
        } catch (Exception e) {
            this.Q = true;
            this.E.reportException("PCRTCClient", "pc.create", e);
            throw e;
        }
    }

    public final void a(PeerConnection peerConnection, boolean z) {
        try {
            a(peerConnection, z, true, this.Z);
        } catch (IllegalStateException e) {
            this.E.log("PCRTCClient", "IllegalStateException, " + this + " ex=" + e);
        } catch (Exception e2) {
            this.E.log("PCRTCClient", "Exception, " + this + " ex=" + e2);
        }
    }

    public final void c(PeerConnection peerConnection) {
        int audioMinBitrate = this.u.getAudioMinBitrate();
        int senderMaxBitrate = this.u.getSenderMaxBitrate(this.Z) + this.u.getSenderMaxBitrate(this.V) + this.u.getSenderMaxBitrate(this.X) + this.u.getSenderMaxBitrate(this.W);
        peerConnection.setBitrate(Integer.valueOf(audioMinBitrate), null, Integer.valueOf(senderMaxBitrate));
        this.E.log("PCRTCClient", "Bitrate constraints were set to [" + audioMinBitrate + StringUtils.PROCESS_POSTFIX_DELIMITER + senderMaxBitrate + "]");
    }

    public final void a(boolean z) {
        this.d0 = true;
        this.h0 = false;
        this.g0 = false;
        this.T = null;
        this.k0.close();
        SharedPeerConnectionFactory sharedPeerConnectionFactory = this.x;
        if (sharedPeerConnectionFactory != null) {
            sharedPeerConnectionFactory.removeEncoderFactoryListener(this);
        }
        this.w.removeCallbacksAndMessages(null);
        if (z) {
            a("releaseInternal", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m();
                }
            });
        } else {
            a("closeInternal", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }
    }

    public final void b() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        this.R = mediaConstraints;
        mediaConstraints.optional.add(new MediaConstraints.KeyValuePair("DtlsSrtpKeyAgreement", "true"));
        if (this.B == 2) {
            this.E.log("PCRTCClient", this + ": video capture is disabled.");
        }
        this.S = new MediaConstraints();
    }

    public final /* synthetic */ void a(VideoQualityUpdate videoQualityUpdate, PeerConnection peerConnection) {
        if (videoQualityUpdate.isForCamera()) {
            b(peerConnection, false);
        } else {
            a(peerConnection, false);
        }
    }

    public final void b(final IceCandidate iceCandidate, PeerConnection peerConnection) {
        this.I.logCandidate(iceCandidate);
        if (this.iceGatheringStartTime != -1) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.C.getSystemService("connectivity");
            TelephonyManager telephonyManager = (TelephonyManager) this.C.getSystemService("phone");
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.iceGatheringStartTime;
            HashMap map = new HashMap();
            map.put("vcid", this.D.conversationId);
            map.put("candidate_sdp", iceCandidate.sdp);
            map.put("candidate_sdp_mid", iceCandidate.sdpMid);
            map.put("candidate_sdp_m_line_index", String.valueOf(iceCandidate.sdpMLineIndex));
            map.put("stat_time_delta", String.valueOf(jElapsedRealtime));
            map.put("network_type", MiscHelper.getNetworkType(connectivityManager, telephonyManager));
            this.D.log(RTCStatistics.COLLECTOR_WEBRTC, "callStatCandidate", map);
        }
        this.a0.add(iceCandidate);
        this.E.log("PCRTCClient", "❄ -> ice candidate: " + iceCandidate);
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda46
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(iceCandidate);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(org.webrtc.PeerConnection r10, boolean r11, boolean r12, org.webrtc.RtpSender r13) {
        /*
            r9 = this;
            ru.ok.android.webrtc.PeerVideoSettings r0 = r9.i0
            if (r0 != 0) goto Le
            ru.ok.android.webrtc.RTCLog r0 = r9.E
            java.lang.String r1 = "PCRTCClient"
            java.lang.String r2 = "updatePVS(), no video settings, ignore this update"
            r0.log(r1, r2)
            return
        Le:
            if (r12 == 0) goto L17
            ru.ok.android.webrtc.video.VideoSettingsCalculator r1 = r9.j0
            ru.ok.android.webrtc.LocalMediaStreamSource$LocalMediaStream r3 = r9.b0
            r1.maybeUpdateEncodedFastScreenShareVideoSize(r3, r0)
        L17:
            int r1 = r0.getTemporalLayersCount()
            int r3 = r0.getMaxFrameRate()
            int r4 = r0.getMaxDimension()
            if (r12 != 0) goto L2c
            ru.ok.android.webrtc.video.VideoSettingsCalculator r5 = r9.j0
            ru.ok.android.webrtc.LocalMediaStreamSource$LocalMediaStream r6 = r9.b0
            r5.maybeUpdateEncodedVideoSize(r6, r4)
        L2c:
            ru.ok.android.webrtc.video.VideoSettingsCalculator r4 = r9.j0
            ru.ok.android.webrtc.video.VideoSettingsCalculator$BitRates r4 = r4.getMaxBitrates(r12)
            int r4 = r4.getBitrateVideo()
            ru.ok.android.webrtc.rtp.RtpSenderHelper r5 = r9.u
            r6 = 0
            if (r4 <= 0) goto L40
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L41
        L40:
            r4 = r6
        L41:
            if (r1 <= 0) goto L49
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7 = r1
            goto L4a
        L49:
            r7 = r6
        L4a:
            if (r3 <= 0) goto L51
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r6 = r1
        L51:
            java.lang.String r0 = r0.getDegradationPreference()
            if (r12 == 0) goto L5b
            org.webrtc.RtpParameters$DegradationPreference r0 = org.webrtc.RtpParameters.DegradationPreference.MAINTAIN_FRAMERATE
        L59:
            r8 = r0
            goto La1
        L5b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L9e
            java.lang.String r0 = r0.toLowerCase()
            r0.getClass()
            r1 = -1
            int r3 = r0.hashCode()
            switch(r3) {
                case 270940796: goto L87;
                case 1250482734: goto L7c;
                case 1330699787: goto L71;
                default: goto L70;
            }
        L70:
            goto L91
        L71:
            java.lang.String r3 = "maintain-framerate"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L7a
            goto L91
        L7a:
            r1 = 2
            goto L91
        L7c:
            java.lang.String r3 = "maintain-resolution"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L85
            goto L91
        L85:
            r1 = 1
            goto L91
        L87:
            java.lang.String r3 = "disabled"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L90
            goto L91
        L90:
            r1 = 0
        L91:
            switch(r1) {
                case 0: goto L9b;
                case 1: goto L98;
                case 2: goto L95;
                default: goto L94;
            }
        L94:
            goto L9e
        L95:
            org.webrtc.RtpParameters$DegradationPreference r0 = org.webrtc.RtpParameters.DegradationPreference.MAINTAIN_FRAMERATE
            goto L59
        L98:
            org.webrtc.RtpParameters$DegradationPreference r0 = org.webrtc.RtpParameters.DegradationPreference.MAINTAIN_RESOLUTION
            goto L59
        L9b:
            org.webrtc.RtpParameters$DegradationPreference r0 = org.webrtc.RtpParameters.DegradationPreference.DISABLED
            goto L59
        L9e:
            org.webrtc.RtpParameters$DegradationPreference r0 = org.webrtc.RtpParameters.DegradationPreference.BALANCED
            goto L59
        La1:
            r0 = r5
            r1 = r13
            r2 = r12
            r3 = r11
            r5 = r7
            r7 = r8
            r0.updateVideoSender(r1, r2, r3, r4, r5, r6, r7)
            r9.c(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.PeerConnectionClient.a(org.webrtc.PeerConnection, boolean, boolean, org.webrtc.RtpSender):void");
    }

    public final /* synthetic */ void b(IceCandidate iceCandidate) {
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionIceCandidate(this, iceCandidate);
        }
    }

    public final /* synthetic */ void b(IceCandidate[] iceCandidateArr) {
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionIceCandidatesRemoved(this, iceCandidateArr);
        }
    }

    public final /* synthetic */ void b(PeerConnection.IceConnectionState iceConnectionState) {
        if (iceConnectionState == PeerConnection.IceConnectionState.CONNECTED) {
            a("maybeUpdateSenders", new y(this));
        }
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionIceConnectionChange(this, iceConnectionState);
        }
    }

    public final /* synthetic */ void b(MediaStream[] mediaStreamArr) {
        if (this.T != null) {
            Iterator<AudioTrack> it = mediaStreamArr[0].audioTracks.iterator();
            while (it.hasNext()) {
                this.T.onPeerConnectionAudioTrackAddEvent(this, it.next().id());
            }
        }
    }

    public final /* synthetic */ void b(PeerConnection.SignalingState signalingState) {
        this.g0 = signalingState == PeerConnection.SignalingState.HAVE_REMOTE_OFFER || signalingState == PeerConnection.SignalingState.HAVE_REMOTE_PRANSWER || signalingState == PeerConnection.SignalingState.STABLE;
        boolean z = signalingState == PeerConnection.SignalingState.STABLE;
        this.h0 = z;
        if (z) {
            a("maybeUpdateSenders", new z(this));
        }
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionSignalingState(this, signalingState);
        }
    }

    public final void b(PeerConnection.PeerConnectionState peerConnectionState) {
        WeakReference weakReference = this.U;
        Call.PeerConnectionEventListener peerConnectionEventListener = weakReference == null ? null : (Call.PeerConnectionEventListener) weakReference.get();
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onPeerConnectionStateChanged(peerConnectionState);
        }
    }

    public final DataChannelRtcTransport a(String str, DataChannel.Init init) {
        init.ordered = true;
        init.maxRetransmitTimeMs = 10000000;
        DataChannel dataChannelCreateDataChannel = this.P.createDataChannel(str, init);
        this.E.log("PCRTCClient", "DATACH create data channel: name: " + str + ", id: " + dataChannelCreateDataChannel.id());
        return new DataChannelRtcTransport(dataChannelCreateDataChannel, this.E);
    }

    public final void b(NegotiationError negotiationError) {
        WeakReference weakReference = this.U;
        Call.PeerConnectionEventListener peerConnectionEventListener = weakReference == null ? null : (Call.PeerConnectionEventListener) weakReference.get();
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onNegotiationError(negotiationError);
        }
    }

    public final PeerConnection.RTCConfiguration a(List list) {
        PeerConnection.IceTransportsType iceTransportsType;
        ArrayList arrayList = new ArrayList();
        int tcpTurnCount = this.F.getTcpTurnCount();
        boolean z = this.disableTCPCandidates;
        Iterator it = list.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            PeerConnection.IceServer iceServer = (PeerConnection.IceServer) it.next();
            String str = iceServer.uri;
            if (str != null && iceServer.password != null && iceServer.username != null) {
                if (str.startsWith("turn")) {
                    if (!iceServer.username.isEmpty() && !iceServer.password.isEmpty()) {
                        arrayList.add(iceServer);
                        if (!z && tcpTurnCount > 0) {
                            arrayList.add(PeerConnection.IceServer.builder(iceServer.uri.concat("?transport=tcp")).setUsername(iceServer.username).setPassword(iceServer.password).setTlsCertPolicy(iceServer.tlsCertPolicy).setHostname(iceServer.hostname).createIceServer());
                            tcpTurnCount--;
                        }
                        z2 = true;
                    }
                } else if (iceServer.uri.startsWith("stun")) {
                    arrayList.add(iceServer);
                    z3 = true;
                }
            } else {
                throw new NullPointerException(iceServer.toString());
            }
        }
        if (!z2 || !z3) {
            this.E.log("PCRTCClient", this + ": stun or turn servers are absent");
        }
        this.E.log("PCRTCClient", this + ": iceServers=" + arrayList);
        PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(arrayList);
        if (!z) {
            rTCConfiguration.tcpCandidatePolicy = PeerConnection.TcpCandidatePolicy.ENABLED;
        } else {
            rTCConfiguration.tcpCandidatePolicy = PeerConnection.TcpCandidatePolicy.DISABLED;
        }
        rTCConfiguration.bundlePolicy = PeerConnection.BundlePolicy.MAXBUNDLE;
        rTCConfiguration.rtcpMuxPolicy = PeerConnection.RtcpMuxPolicy.REQUIRE;
        rTCConfiguration.continualGatheringPolicy = PeerConnection.ContinualGatheringPolicy.GATHER_CONTINUALLY;
        rTCConfiguration.keyType = PeerConnection.KeyType.ECDSA;
        if (this.a) {
            iceTransportsType = PeerConnection.IceTransportsType.RELAY;
        } else {
            iceTransportsType = this.b;
            if (iceTransportsType == null) {
                iceTransportsType = PeerConnection.IceTransportsType.ALL;
            }
        }
        rTCConfiguration.iceTransportsType = iceTransportsType;
        PeerConnection.VpnPreference vpnPreference = this.c;
        if (vpnPreference != null) {
            rTCConfiguration.vpnPreference = vpnPreference;
        }
        rTCConfiguration.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
        rTCConfiguration.suspendBelowMinBitrate = this.t;
        Integer num = this.v;
        if (num != null) {
            rTCConfiguration.audioJitterBufferMaxPackets = num.intValue();
            this.E.log("PCRTCClient", "Jitter buffer size set to " + rTCConfiguration.audioJitterBufferMaxPackets);
        }
        return rTCConfiguration;
    }

    public final void b(CandidatePairChangeEvent candidatePairChangeEvent) {
        WeakReference weakReference = this.U;
        Call.PeerConnectionEventListener peerConnectionEventListener = weakReference == null ? null : (Call.PeerConnectionEventListener) weakReference.get();
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onSelectedCandidatePairChanged(candidatePairChangeEvent);
        }
    }

    public final void b(SessionDescription sessionDescription) {
        FingerprintProcessor fingerprintProcessor = this.L;
        String str = sessionDescription.description;
        if (fingerprintProcessor.a) {
            fingerprintProcessor.localFp = 0L;
            fingerprintProcessor.remoteFp = 0L;
            fingerprintProcessor.a = false;
        }
        long jA = FingerprintProcessor.a(str);
        fingerprintProcessor.localFp = jA;
        if (jA != 0) {
            long j = fingerprintProcessor.remoteFp;
            if (j != 0) {
                fingerprintProcessor.a = true;
                fingerprintProcessor.b.onFingerprintChanged(jA ^ j);
            }
        }
        EventListener eventListener = this.T;
        if (eventListener != null) {
            eventListener.onPeerConnectionLocalDescription(this, sessionDescription);
        }
    }

    public final void b(SessionDescription sessionDescription, PeerConnection peerConnection) {
        String strGroup;
        String str = sessionDescription.description;
        CodecPreferenceUtils.dumpCodecs(str, false, this.E);
        if (!this.m0 && this.b0 != null) {
            if (q0.matcher(str).find()) {
                this.E.log("PCRTCClient", toString() + ": remote sdp supports h264 decoding");
            } else {
                this.E.log("PCRTCClient", toString() + ": remote does not support h264 decoding");
                this.b0.throttleVideoSource(Float.valueOf(this.n0), Float.valueOf(this.o0));
            }
        }
        final SessionDescription sessionDescription2 = new SessionDescription(sessionDescription.type, a(str, false));
        if (!this.l.isVersionSpecified()) {
            Matcher matcher = r0.matcher(sessionDescription.description);
            int i = 1;
            if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                i = Integer.parseInt(strGroup);
            }
            int animojiDataChannelVersion = this.F.getAnimojiDataChannelVersion();
            int iMin = Math.min(i, animojiDataChannelVersion);
            this.E.log("PCRTCClient", toString() + ": set animoji protocol version: " + iMin + "(local: " + animojiDataChannelVersion + ", remote: " + i + ")");
            this.l.setVersion(iMin);
        }
        this.E.log("PCRTCClient", toString() + ": set remote sdp from " + sessionDescription.type);
        if (this.G.isNegotiationErrorStatEnabled()) {
            NegotiationError.Type emulatedNegotiationErrorType = this.G.getEmulatedNegotiationErrorType();
            if (NegotiationError.Type.isOneOfSetRemote(emulatedNegotiationErrorType) && emulatedNegotiationErrorType != null) {
                sessionDescription2 = new SessionDescription(NegotiationError.Type.mapToSdpType(emulatedNegotiationErrorType), "fake sdp");
            }
        }
        peerConnection.setRemoteDescription(new SdpObserverAdapter() { // from class: ru.ok.android.webrtc.PeerConnectionClient.8
            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onSetFailure(String str2) {
                if (!PeerConnectionClient.this.G.isNegotiationErrorStatEnabled()) {
                    PeerConnectionClient.this.a(sessionDescription2, false, str2);
                    return;
                }
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                SessionDescription sessionDescription3 = sessionDescription2;
                peerConnectionClient.a(new NegotiationError(NegotiationError.Type.from(sessionDescription3.type, false), str2, peerConnectionClient.P.getLocalDescription(), sessionDescription3), false, sessionDescription3);
            }

            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onSetSuccess() {
                PeerConnectionClient.this.a(sessionDescription2, false);
            }
        }, sessionDescription2);
    }

    public final /* synthetic */ void d(String str) {
        a("create sdp error " + str, "create.sdp2");
        this.D.log(StatKeys.callError, "onCreateSDPFailed", (String) null);
    }

    public final void d(NegotiationError negotiationError) {
        WeakReference weakReference = this.U;
        Call.PeerConnectionEventListener peerConnectionEventListener = weakReference == null ? null : (Call.PeerConnectionEventListener) weakReference.get();
        if (peerConnectionEventListener != null) {
            peerConnectionEventListener.onNegotiationError(negotiationError);
        }
    }

    public final void a() {
        this.E.log("PCRTCClient", "closeInternal, " + this);
        this.W = null;
        this.V = null;
        this.X = null;
        this.Z = null;
        LocalMediaStreamSource.LocalMediaStream localMediaStream = this.b0;
        if (localMediaStream != null) {
            localMediaStream.releaseDataChannelScreenShareSender(this);
            this.b0.removeEventListener(this);
            this.b0 = null;
        }
        RtcCommandExecutorImpl rtcCommandExecutorImpl = this.J;
        if (rtcCommandExecutorImpl != null) {
            rtcCommandExecutorImpl.dispose(false);
        }
        RtcNotificationReceiverImpl rtcNotificationReceiverImpl = this.K;
        if (rtcNotificationReceiverImpl != null) {
            rtcNotificationReceiverImpl.dispose(false);
        }
        AsrOnlineReceiverImpl asrOnlineReceiverImpl = this.e;
        if (asrOnlineReceiverImpl != null) {
            asrOnlineReceiverImpl.release();
        }
        RtcCommandExecutorImpl rtcCommandExecutorImpl2 = this.J;
        if (rtcCommandExecutorImpl2 != null) {
            try {
                rtcCommandExecutorImpl2.awaitTermination(500L);
            } catch (InterruptedException e) {
                this.E.reportException("PCRTCClient", "command.exec.shutdown", e);
            }
        }
        RtcNotificationReceiverImpl rtcNotificationReceiverImpl2 = this.K;
        if (rtcNotificationReceiverImpl2 != null) {
            try {
                rtcNotificationReceiverImpl2.awaitTermination(500);
            } catch (InterruptedException e2) {
                this.E.reportException("PCRTCClient", "notif.recv.shutdown", e2);
            }
        }
        ScreenshareReceiver screenshareReceiver = this.d;
        if (screenshareReceiver != null) {
            screenshareReceiver.dispose();
        }
        AnimojiReceiver animojiReceiver = this.n;
        if (animojiReceiver != null) {
            animojiReceiver.clearTransport();
        }
        AnimojiSender animojiSender = this.l;
        if (animojiSender != null) {
            animojiSender.clearTransport();
        }
        AnimojiSender animojiSender2 = this.l;
        if (animojiSender2 != null) {
            animojiSender2.clearTransport();
        }
        AnimojiReceiver animojiReceiver2 = this.n;
        if (animojiReceiver2 != null) {
            animojiReceiver2.clearTransport();
        }
        if (this.P != null) {
            this.P.dispose();
            this.E.log("PCRTCClient", this + ": " + MiscHelper.identity2(this.P) + " was disposed");
            this.P = null;
        }
        this.E.log("PCRTCClient", this + ": " + MiscHelper.identity2(this) + " was closed");
    }

    public final void a(StatsObserver statsObserver, PeerConnection peerConnection) {
        if (peerConnection.getStats(statsObserver, (MediaStreamTrack) null)) {
            return;
        }
        this.E.log("PCRTCClient", toString() + ": failed to get stats");
    }

    public final void a(final IceCandidate iceCandidate) {
        this.E.log("PCRTCClient", "handlePeerConnectionIceCandidate, " + this);
        a("onIceCandidate", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda31
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.b(iceCandidate, (PeerConnection) obj);
            }
        }));
    }

    public final void a(final IceCandidate[] iceCandidateArr) {
        this.E.log("PCRTCClient", "handlePeerConnectionIceCandidatesRemoved, " + this);
        a("onIceCandidatesRemoved", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda37
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(iceCandidateArr, (PeerConnection) obj);
            }
        }));
    }

    public final /* synthetic */ void a(final IceCandidate[] iceCandidateArr, PeerConnection peerConnection) {
        this.E.log("PCRTCClient", "❄ -> removed ice candidates: " + Arrays.toString(iceCandidateArr));
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(iceCandidateArr);
            }
        });
    }

    public final void a(final PeerConnection.IceConnectionState iceConnectionState) {
        this.E.log("PCRTCClient", "handlePeerConnectionIceConnectionChange, " + this + " state=" + iceConnectionState);
        PeerConnection.IceConnectionState iceConnectionState2 = PeerConnection.IceConnectionState.CONNECTED;
        if (iceConnectionState == iceConnectionState2) {
            this.I.logConnection(true);
        } else if (iceConnectionState == PeerConnection.IceConnectionState.CLOSED) {
            this.I.logConnection(false);
        }
        if (iceConnectionState == iceConnectionState2 && this.m) {
            RequestAsrCommand requestAsrCommand = new RequestAsrCommand(true);
            RtcCommandExecutorImpl rtcCommandExecutorImpl = this.J;
            if (rtcCommandExecutorImpl != null) {
                rtcCommandExecutorImpl.execute(requestAsrCommand);
            }
        }
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(iceConnectionState);
            }
        });
    }

    public final void a(final PeerConnection.IceGatheringState iceGatheringState) {
        this.E.log("PCRTCClient", "handlePeerConnectionIceGatheringChange, " + this + ", state=" + iceGatheringState);
        if (iceGatheringState == PeerConnection.IceGatheringState.GATHERING) {
            this.I.markGatheringStart();
        }
        a("onIceGatheringChange", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda30
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(iceGatheringState, (PeerConnection) obj);
            }
        }));
    }

    public final void a(PeerConnection.IceGatheringState iceGatheringState, PeerConnection peerConnection) {
        this.currentGatheringState = iceGatheringState;
        if (iceGatheringState == PeerConnection.IceGatheringState.GATHERING) {
            this.iceGatheringStartTime = SystemClock.elapsedRealtime();
        }
        if (iceGatheringState == PeerConnection.IceGatheringState.COMPLETE) {
            this.E.log("PCRTCClient", toString() + ": iceGatheringState=" + this.a0.size() + " " + this.a0);
            if (this.c0) {
                int i = 0;
                this.c0 = false;
                ArrayList arrayList = this.a0;
                int size = arrayList.size();
                boolean z = false;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IceCandidate iceCandidate = (IceCandidate) obj;
                    if (iceCandidate.sdp.contains("typ srflx") || iceCandidate.sdp.contains("typ prflx") || iceCandidate.sdp.contains("typ relay")) {
                        z = true;
                    }
                }
                if (z) {
                    return;
                }
                this.D.log(StatKeys.app_event, "rtc.no.stun.candidates", (String) null);
            }
        }
    }

    public final void a(final MediaStream[] mediaStreamArr) {
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda40
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(mediaStreamArr);
            }
        });
    }

    public final void a(RtpReceiver rtpReceiver) {
        rtpReceiver.SetObserver(new RtpReceiver.Observer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda28
            @Override // org.webrtc.RtpReceiver.Observer
            public final void onFirstPacketReceived(MediaStreamTrack.MediaType mediaType) {
                this.f$0.a(mediaType);
            }
        });
    }

    public final /* synthetic */ void a(MediaStreamTrack.MediaType mediaType) {
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.j();
            }
        });
    }

    public final void a(final PeerConnection.SignalingState signalingState) {
        this.E.log("PCRTCClient", "handlePeerConnectionSignalingChange, " + this + ", state=" + signalingState);
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(signalingState);
            }
        });
    }

    public final void a(final CandidatePairChangeEvent candidatePairChangeEvent) {
        RTCLog rTCLog = this.E;
        StringBuilder sb = new StringBuilder("handleSelectedCandidatePairChanged, ");
        sb.append(this);
        sb.append(", event=");
        sb.append("CandidatePairChangeEvent\nlocal=" + candidatePairChangeEvent.local + "\nremote=" + candidatePairChangeEvent.remote + "\nlastDataReceivedMs=" + candidatePairChangeEvent.lastDataReceivedMs + "\nreason=" + candidatePairChangeEvent.reason + "\nestimatedDisconnectedTimeMs=" + candidatePairChangeEvent.estimatedDisconnectedTimeMs);
        rTCLog.log("PCRTCClient", sb.toString());
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(candidatePairChangeEvent);
            }
        });
    }

    public final void a(final SessionDescription sessionDescription) {
        this.E.log("PCRTCClient", "handleSdpCreateSuccess, " + this + ", sdp=" + sessionDescription.type);
        a("handleSdpCreateSuccess", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda18
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(sessionDescription, (PeerConnection) obj);
            }
        }));
    }

    public final void a(SessionDescription sessionDescription, PeerConnection peerConnection) {
        String str;
        String strA = sessionDescription.description;
        CodecPreferenceUtils.dumpCodecs(strA, true, this.E);
        if (this.B != 2) {
            strA = a(strA, true);
        }
        String strPreferCodec3 = strA;
        if (this.i) {
            List listM = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{"opus", "red"});
            if (!CodecPreferenceUtils.hasAnyCodec(strPreferCodec3, listM, true, this.E)) {
                this.E.reportException("PCRTCClient", "SDP has no 'Opus' codec; cannot remove others", new IllegalArgumentException("SDP has no 'Opus' codec; cannot remove others"));
            } else {
                strPreferCodec3 = CodecPreferenceUtils.preferCodec3(strPreferCodec3, true, listM, null, this.D, this.E);
            }
        }
        String strPreferCodec2 = strPreferCodec3;
        if (this.h) {
            strPreferCodec2 = CodecPreferenceUtils.preferCodec2(CodecPreferenceUtils.addFmtpParam(strPreferCodec2, "opus", "audio", "dred", "100", true, this.D, this.E), Collections.singletonList("opus"), "audio", this.D, this.E);
        }
        String strAddFmtpParam = strPreferCodec2;
        Integer num = this.j;
        if (num != null) {
            strAddFmtpParam = CodecPreferenceUtils.addFmtpParam(strAddFmtpParam, "opus", "audio", "minptime", String.valueOf(num.intValue()), true, this.D, this.E);
        }
        String strPreferCodec22 = strAddFmtpParam;
        Integer num2 = this.k;
        if (num2 != null) {
            strPreferCodec22 = CodecPreferenceUtils.addFmtpParam(strPreferCodec22, "opus", "audio", "maxptime", String.valueOf(num2.intValue()), true, this.D, this.E);
        }
        if (this.f) {
            strPreferCodec22 = CodecPreferenceUtils.preferCodec2(strPreferCodec22, Collections.singletonList("red"), "audio", this.D, this.E);
        }
        if (strPreferCodec22.endsWith("\n")) {
            str = "";
        } else {
            str = "\r\n";
        }
        String strAddFmtpParam2 = strPreferCodec22 + str + "a=animoji:2\r\n";
        if (!this.g) {
            strAddFmtpParam2 = CodecPreferenceUtils.addFmtpParam(strAddFmtpParam2, "opus", "audio", "usedtx", String.valueOf(1), true, this.D, this.E);
        }
        final SessionDescription sessionDescription2 = new SessionDescription(sessionDescription.type, strAddFmtpParam2);
        this.E.log("PCRTCClient", toString() + ": set local sdp from " + sessionDescription2.type);
        if (this.G.isNegotiationErrorStatEnabled()) {
            NegotiationError.Type emulatedNegotiationErrorType = this.G.getEmulatedNegotiationErrorType();
            if (NegotiationError.Type.isOneOfSetLocal(emulatedNegotiationErrorType) && emulatedNegotiationErrorType != null) {
                sessionDescription2 = new SessionDescription(NegotiationError.Type.mapToSdpType(emulatedNegotiationErrorType), "fake sdp");
            }
        }
        peerConnection.setLocalDescription(new SdpObserverAdapter() { // from class: ru.ok.android.webrtc.PeerConnectionClient.5
            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onSetFailure(String str2) {
                if (!PeerConnectionClient.this.G.isNegotiationErrorStatEnabled()) {
                    PeerConnectionClient.this.a(sessionDescription2, true, str2);
                    return;
                }
                PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                SessionDescription sessionDescription3 = sessionDescription2;
                peerConnectionClient.a(new NegotiationError(NegotiationError.Type.from(sessionDescription3.type, true), str2, sessionDescription3, peerConnectionClient.P.getRemoteDescription()), true, sessionDescription3);
            }

            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onSetSuccess() {
                PeerConnectionClient.this.a(sessionDescription2, true);
            }
        }, sessionDescription2);
    }

    public final void a(final PeerConnection.PeerConnectionState peerConnectionState) {
        this.E.log("PCRTCClient", "handleConnectionStateChanged, " + this + " state " + peerConnectionState);
        this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda39
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(peerConnectionState);
            }
        });
    }

    public final String a(String str, boolean z) {
        String string;
        LinkedList<String> linkedListA = a(this.N);
        LinkedList<String> linkedListA2 = a(this.O);
        RTCLog rTCLog = this.E;
        StringBuilder sb = new StringBuilder("applyPreferCodec, local=");
        sb.append(z);
        sb.append(", filter=");
        sb.append(this.M);
        sb.append(", video=[");
        String string2 = "null";
        if (linkedListA2 == null) {
            string = "null";
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : linkedListA2) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(str2);
            }
            string = sb2.toString();
        }
        sb.append(string);
        sb.append("], audio=[");
        if (linkedListA != null) {
            StringBuilder sb3 = new StringBuilder();
            for (String str3 : linkedListA) {
                if (sb3.length() > 0) {
                    sb3.append(", ");
                }
                sb3.append(str3);
            }
            string2 = sb3.toString();
        }
        sb.append(string2);
        sb.append("]");
        rTCLog.log("PCRTCClient", sb.toString());
        String strPreferCodec3 = CodecPreferenceUtils.preferCodec3(str, this.M, linkedListA, linkedListA2, this.D, this.E);
        if (!Objects.equals(str, strPreferCodec3)) {
            try {
                this.E.log("PCRTCClient", "applyPreferCodec, local=" + z + ", description before=[" + str.replace("\r\n", "\\r\\n") + "]");
                this.E.log("PCRTCClient", "applyPreferCodec, local=" + z + ", description after=[" + strPreferCodec3.replace("\r\n", "\\r\\n") + "]");
                return strPreferCodec3;
            } catch (Throwable th) {
                this.E.reportException("PCRTCClient", "applyPreferCodec, failed to log sdp difference", th);
            }
        }
        return strPreferCodec3;
    }

    public static LinkedList a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (String str : strArr) {
            if (str != null && !str.isEmpty() && !PeerConnectionClient$$ExternalSyntheticBackport0.m(str)) {
                linkedList.add(str);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList;
    }

    public final void a(final String str) {
        this.E.log("PCRTCClient", "handleSdpCreateFailure, " + this + ", error=" + str);
        a("handleSdpCreateFailure", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(str);
            }
        });
    }

    public final void a(final NegotiationError negotiationError) {
        a(negotiationError.getMessage());
        a("handleSdpCreateFailure", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(negotiationError);
            }
        });
    }

    public final void a(final SessionDescription sessionDescription, final boolean z) {
        this.E.log("PCRTCClient", "handleSdpSetSuccess, " + this + ", sdp=" + sessionDescription.type + ", local ? " + z);
        a("handleSdpSetSuccess", new a0(this, new Consumer() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda25
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(z, sessionDescription, (PeerConnection) obj);
            }
        }));
    }

    public final /* synthetic */ void a(boolean z, final SessionDescription sessionDescription, PeerConnection peerConnection) {
        if (z) {
            this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda43
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(sessionDescription);
                }
            });
        } else {
            this.w.post(new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda44
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(sessionDescription);
                }
            });
        }
    }

    public final void a(SessionDescription sessionDescription, boolean z, final String str) {
        this.E.log("PCRTCClient", "handleSdpSetFailure " + sessionDescription.type + " " + z + " " + sessionDescription.description);
        RTCLog rTCLog = this.E;
        StringBuilder sb = new StringBuilder("set.");
        sb.append(z ? "local" : "remote");
        sb.append(".sdp.failed");
        rTCLog.reportException("PCRTCClient", sb.toString(), new Exception(str));
        a("onSetFailure", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(str);
            }
        });
    }

    public final void a(final NegotiationError negotiationError, boolean z, SessionDescription sessionDescription) {
        a(sessionDescription, z, negotiationError.getMessage());
        a("onSetFailure", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(negotiationError);
            }
        });
    }

    public final void a(boolean z, PeerConnection peerConnection) {
        MediaConstraints mediaConstraints = this.S;
        if (z) {
            mediaConstraints = new MediaConstraints();
            mediaConstraints.optional.addAll(this.S.optional);
            mediaConstraints.mandatory.addAll(this.S.mandatory);
            mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("IceRestart", "true"));
        }
        if (this.G.isNegotiationErrorStatEnabled()) {
            NegotiationError.Type type = NegotiationError.Type.CREATE_OFFER;
            if (type.equals(this.G.getEmulatedNegotiationErrorType())) {
                a(new NegotiationError(type, "emulated error", null, null));
                return;
            }
        }
        peerConnection.createOffer(new SdpObserverAdapter() { // from class: ru.ok.android.webrtc.PeerConnectionClient.6
            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onCreateFailure(String str) {
                if (PeerConnectionClient.this.G.isNegotiationErrorStatEnabled()) {
                    PeerConnectionClient.this.a(new NegotiationError(NegotiationError.Type.CREATE_OFFER, str, null, null));
                } else {
                    PeerConnectionClient.this.a(str);
                }
            }

            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onCreateSuccess(SessionDescription sessionDescription) {
                PeerConnectionClient.this.a(sessionDescription);
            }
        }, mediaConstraints);
    }

    public final void a(PeerConnection peerConnection) {
        RtpTransceiver next;
        AudioTrack audioShareTrack;
        RtpTransceiver next2;
        VideoTrack screenShareTrack;
        List<RtpTransceiver> transceivers = peerConnection.getTransceivers();
        this.X = null;
        this.Z = null;
        Iterator<RtpTransceiver> it = transceivers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.getMid() != null && next.getMid().contains("s") && next.getMediaType() == MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO) {
                this.E.log("PCRTCClient", "audioShareTransceiver found");
                break;
            }
        }
        if (next != null) {
            try {
                next.setDirection(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY);
            } catch (Exception e) {
                this.E.log("PCRTCClient", "audioShareTransceiver setDirection failed with error: " + e.getMessage());
            }
            LocalMediaStreamSource.LocalMediaStream mediaStream = this.y.getMediaStream();
            if (mediaStream != null && (audioShareTrack = mediaStream.getAudioShareTrack()) != null) {
                RtpSender sender = next.getSender();
                this.X = sender;
                this.u.setUpAudioShareSender(sender).setTrack(audioShareTrack, false);
                this.E.log("PCRTCClient", "audioShareTransceiver setTrack, trackId = " + audioShareTrack.id());
            }
        }
        Iterator<RtpTransceiver> it2 = transceivers.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (next2.getMid() != null && next2.getMid().contains("s") && next2.getMediaType() == MediaStreamTrack.MediaType.MEDIA_TYPE_VIDEO) {
                this.E.log("PCRTCClient", "shareScreenTransceiver found");
                break;
            }
        }
        if (next2 != null) {
            try {
                next2.setDirection(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY);
            } catch (Exception e2) {
                this.E.log("PCRTCClient", "shareScreenTransceiver setDirection failed with error: " + e2.getMessage());
            }
            LocalMediaStreamSource.LocalMediaStream mediaStream2 = this.y.getMediaStream();
            if (mediaStream2 != null && (screenShareTrack = mediaStream2.getScreenShareTrack()) != null) {
                RtpSender upScreenShareSender = this.u.setUpScreenShareSender(next2.getSender());
                this.Z = upScreenShareSender;
                upScreenShareSender.setTrack(screenShareTrack, false);
                RtpSender rtpSender = this.Z;
                if (this.m0 && rtpSender != null) {
                    rtpSender.setVideoEncoderObserver(new AnonymousClass9(false));
                }
                this.E.log("PCRTCClient", "shareScreenTransceiver setTrack, trackId = " + screenShareTrack.id());
                try {
                    a(peerConnection, false, true, this.Z);
                } catch (IllegalStateException e3) {
                    this.E.log("PCRTCClient", "IllegalStateException, " + this + " ex=" + e3);
                } catch (Exception e4) {
                    this.E.log("PCRTCClient", "Exception, " + this + " ex=" + e4);
                }
            }
        }
        c(peerConnection);
        if (this.G.isNegotiationErrorStatEnabled()) {
            NegotiationError.Type type = NegotiationError.Type.CREATE_ANSWER;
            if (type.equals(this.G.getEmulatedNegotiationErrorType())) {
                a(new NegotiationError(type, "emulated error", null, this.P.getRemoteDescription()));
                return;
            }
        }
        peerConnection.createAnswer(new SdpObserverAdapter() { // from class: ru.ok.android.webrtc.PeerConnectionClient.7
            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onCreateFailure(String str) {
                if (!PeerConnectionClient.this.G.isNegotiationErrorStatEnabled()) {
                    PeerConnectionClient.this.a(str);
                } else {
                    PeerConnectionClient peerConnectionClient = PeerConnectionClient.this;
                    peerConnectionClient.a(new NegotiationError(NegotiationError.Type.CREATE_ANSWER, str, null, peerConnectionClient.P.getRemoteDescription()));
                }
            }

            @Override // ru.ok.android.webrtc.SdpObserverAdapter, org.webrtc.SdpObserver
            public void onCreateSuccess(SessionDescription sessionDescription) {
                PeerConnectionClient.this.a(sessionDescription);
            }
        }, this.S);
    }

    public final void a(IceCandidate iceCandidate, PeerConnection peerConnection) {
        boolean zAddIceCandidate = peerConnection.addIceCandidate(iceCandidate);
        this.I.markIceStart();
        if (zAddIceCandidate) {
            return;
        }
        this.E.reportException("PCRTCClient", toString() + ": ❄️ FAILED to add remote ice candidate " + iceCandidate, new Exception("add.ice.candidate.fail"));
    }

    public final void a(String str, String str2) {
        this.E.reportException("PCRTCClient", "reportError, " + str + " " + str2, new Exception("peer.connection.error." + str));
        a("reportError", new Runnable() { // from class: ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k();
            }
        });
    }

    public final /* synthetic */ void a(List list, PeerConnection peerConnection) {
        peerConnection.setConfiguration(a(list));
    }

    public static /* synthetic */ void a(RuntimeException runtimeException) {
        throw runtimeException;
    }

    public final void a(String str, Runnable runnable) {
        ExecutorService executorService = this.z;
        if (executorService != null) {
            executorService.execute(runnable);
        } else {
            this.A.execute(str, runnable);
        }
    }

    public final /* synthetic */ void a(MutableMediaSettings mutableMediaSettings, ScreenCapturePermissionProvider screenCapturePermissionProvider) {
        LocalMediaStreamSource.LocalMediaStream mediaStream = this.y.getMediaStream();
        if (mediaStream != null) {
            mediaStream.applyFastScreenShare(mutableMediaSettings, screenCapturePermissionProvider);
            mediaStream.applyDataChannelScreenShare(mutableMediaSettings, screenCapturePermissionProvider);
        }
    }
}
