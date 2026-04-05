package ru.ok.android.webrtc;

import android.content.Context;
import android.hardware.Camera;
import android.media.projection.MediaProjection;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.AndroidVideoDecoder;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.EglBase;
import org.webrtc.NetworkChangeDetector;
import org.webrtc.NetworkMonitor;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SessionDescription;
import org.webrtc.StatsReport;
import org.webrtc.VideoSink;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.android.externcalls.sdk.exception.CallTerminatingException;
import ru.ok.android.externcalls.sdk.exception.Domain;
import ru.ok.android.externcalls.sdk.exception.SubDomain;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.LocalMediaStreamAdapter;
import ru.ok.android.webrtc.LocalMediaStreamSource;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.OKCameraCapturer;
import ru.ok.android.webrtc.SharedLocalMediaStreamSource;
import ru.ok.android.webrtc.SimpleVideoCaptureFactory;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.api.CallApiService;
import ru.ok.android.webrtc.asr.CallAsrRecordManager;
import ru.ok.android.webrtc.asr_online.CallAsrOnlineManager;
import ru.ok.android.webrtc.asr_online.CallAsrOnlineManagerImpl;
import ru.ok.android.webrtc.asr_online.data_channels.AsrOnlineReceiver$Listener;
import ru.ok.android.webrtc.asr_online.data_channels.AsrRecvDataPackage;
import ru.ok.android.webrtc.codecs.CodecListEstimator;
import ru.ok.android.webrtc.di.CallStatisticsLoggerModuleImpl;
import ru.ok.android.webrtc.di.FirstDataStatModuleImpl;
import ru.ok.android.webrtc.di.factory.AnimojiCoreFactory;
import ru.ok.android.webrtc.di.factory.CallSessionRoomsManagerFactory;
import ru.ok.android.webrtc.di.factory.SignalingNotificationHandlersFactory;
import ru.ok.android.webrtc.di.factory.StatListenerManagerFactory;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;
import ru.ok.android.webrtc.events.destroy.CallEndInfoHolder;
import ru.ok.android.webrtc.events.destroy.HangupReasonMapper;
import ru.ok.android.webrtc.events.destroy.SignalingCallEndMapper;
import ru.ok.android.webrtc.hangup.HangupParameters;
import ru.ok.android.webrtc.kws.KeywordSpotterParams;
import ru.ok.android.webrtc.listeners.CallListenersImpl;
import ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener;
import ru.ok.android.webrtc.listeners.collection.CallListenersCollection;
import ru.ok.android.webrtc.listeners.proxy.CallOptionChangedListenerProxy;
import ru.ok.android.webrtc.log.CallCodecLogger;
import ru.ok.android.webrtc.media_options.CallMediaOptionsChangeVerifier;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.media_options.internal.CallMediaOptionsDelegate;
import ru.ok.android.webrtc.media_settings.DiffMediaSettingsSender;
import ru.ok.android.webrtc.media_settings.ThrottledMediaSettingsSender;
import ru.ok.android.webrtc.mediaadaptation.DelegatingNetworkConditionProvider;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptationController;
import ru.ok.android.webrtc.mediaadaptation.StatBasedNetworkStateProvider;
import ru.ok.android.webrtc.mediamodifiers.MediaModifiers;
import ru.ok.android.webrtc.notification.SignalingNotificationLogger;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.current.CurrentParticipantMediaChangedReporter;
import ru.ok.android.webrtc.participant.talking.OwnTalkingReporter;
import ru.ok.android.webrtc.participant.talking.VoiceAudioLevelListener;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParams;
import ru.ok.android.webrtc.participant.waiting.CallWaitingParticipantId;
import ru.ok.android.webrtc.participant.waiting.CallWaitingRoomParticipantsPage;
import ru.ok.android.webrtc.participant.waiting.CallWaitingRoomParticipantsParser;
import ru.ok.android.webrtc.protocol.impl.utils.RtcCommandExecutorLogger;
import ru.ok.android.webrtc.protocol.impl.utils.RtcNotificationReceiverLogger;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.notifications.handlers.RtcNotificationHandlers;
import ru.ok.android.webrtc.record.CallRecordManager;
import ru.ok.android.webrtc.rotation.RotationProvider;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.sessionroom.CallSessionRooms;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.sessionroom.GetRoomsCommand;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.api.TransportType;
import ru.ok.android.webrtc.signaling.hangup.SignalingHangupReason;
import ru.ok.android.webrtc.signaling.media_settings.SignalingMediaSettings;
import ru.ok.android.webrtc.signaling.media_settings.SignalingMediaSettingsCreator;
import ru.ok.android.webrtc.signaling.notification.SignalingNotificationHandlers;
import ru.ok.android.webrtc.signaling.parser.SignalingParsers;
import ru.ok.android.webrtc.signaling.participant.GetParticipantListChunkCommand;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.MediaStat;
import ru.ok.android.webrtc.stat.NegotiationError;
import ru.ok.android.webrtc.stat.StatsReportHandler;
import ru.ok.android.webrtc.stat.call.CallStatisticsLogger;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.data.FirstDataStat;
import ru.ok.android.webrtc.stat.data.FirstDataStatCallParticipantsListener;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;
import ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper;
import ru.ok.android.webrtc.stat.rtc.CandidatePair;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat;
import ru.ok.android.webrtc.stat.screenshare.StatsTrackIdClassifier;
import ru.ok.android.webrtc.stereo.CallStereoRoom;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.DummyCallTopology;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.topology.StatsObserver;
import ru.ok.android.webrtc.topology.TopologyChangedEvent;
import ru.ok.android.webrtc.topology.direct.DirectCallTopology;
import ru.ok.android.webrtc.topology.server.ServerCallTopology;
import ru.ok.android.webrtc.utils.BadConnectionProcessor;
import ru.ok.android.webrtc.utils.CallFeasibilityStatusExtKt;
import ru.ok.android.webrtc.utils.CodeBlockDurationLogger;
import ru.ok.android.webrtc.utils.Condition;
import ru.ok.android.webrtc.utils.Consumer;
import ru.ok.android.webrtc.utils.HangupInfo;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.utils.PreferencesHelper;
import ru.ok.android.webrtc.utils.TopologyProvider;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: loaded from: classes5.dex */
public final class Call implements CallTopology.EventListener, LocalMediaStreamSource.EventListener, NetworkMonitor.NetworkObserver, TopologyUpgradeStatEventListener {
    public final Lazy A0;
    public final CallWaitingRoomParticipantsParser B0;
    public boolean C;
    public final CodeBlockDurationLogger C0;
    public boolean D;
    public final ThrottledMediaSettingsSender D0;
    public boolean E;
    public final SignalingMediaSettingsCreator E0;
    public final StatListenerManager F0;
    public final Condition G;
    public final CallStatisticsLogger G0;
    public final Condition H;
    public final SignalingParsers H0;
    public final RTCStatistics I;
    public final SignalingNotificationHandlers I0;
    public final BadConnectionProcessor J;
    public final RtcNotificationHandlers J0;
    public final boolean K;
    public final CallListenersImpl K0;
    public final CallSessionRooms L0;
    public final CallSessionRoomsManager M0;
    public final Lazy N0;
    public OnConnectedListener O;
    public final FirstDataStat O0;
    public PeerConnectionEventListener P;
    public final boolean P0;
    public boolean Q;
    public final DelegatingNetworkConditionProvider Q0;
    public Consumer R;
    public StatBasedNetworkStateProvider R0;
    public final Lazy S;
    public final CallStereoRoom S0;
    public long T;
    public final OwnTalkingReporter T0;
    public volatile boolean U0;
    public final CallCodecLogger V0;
    public final StatsReportHandler W;
    public final SharedPeerConnectionFactory X;
    public final CallApiService X0;
    public final SharedLocalMediaStreamSource Y;
    public PeerVideoSettings Y0;
    public final SimpleVideoCaptureFactory Z;
    public PeerVideoSettings Z0;
    public boolean a;
    public final LocalMediaPermissionProvider a0;
    public final Lazy asrOnlineManager;
    public final Lazy asrRecordManager;
    public final PreferencesHelper b0;
    public final ExecutorService c;
    public final CallParticipants c0;
    public final CallEndInfoHolder callEndInfoHolder;
    public CallTerminatingException callFinishReason;
    public final ExecutorService d;
    public final CallOpenGLRenderer displayRenderer;
    public boolean f0;
    public Signaling.ConnectionListener g;
    public CallTopology g0;
    public final CallFlags h;
    public final TopologyProvider h0;
    public CallTopology i0;
    public final boolean initialVideoEnabled;
    public DelayedVideoRendererSource j0;
    public String joinLink;
    public Signaling k;
    public volatile StatsReport[] k0;
    public final Context l;
    public volatile CustomDataListener l0;
    public final RTCLog logger;
    public final CallParams.Experiments m;
    public boolean m0;
    public String n;
    public final MutableMediaSettings n0;
    public final int numberOfCameras;
    public boolean o;
    public final MediaModifiers o0;
    public boolean p0;
    public final CallParams params;
    public boolean q;
    public final MappingProcessor q0;
    public boolean r;
    public final AnimojiCore r0;
    public final Lazy recordManager;
    public HangupReason rejectReason;
    public final EglBase rootEglBase;
    public final boolean s;
    public final AnimojiDataSupplierInterface s0;
    public boolean shouldRate;
    public final ConversationIdProvider t;
    public final TimeProvider t0;
    public long u;
    public final ScreenCapturePermissionProvider u0;
    public long v;
    public CallParticipant.ParticipantId w0;
    public List x0;
    public volatile boolean y0;
    public List z;
    public final CallMediaOptionsDelegate z0;
    public final Signaling.Listener e = new Signaling.Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda3
        @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
        public final void onResponse(JSONObject jSONObject) throws JSONException {
            this.f$0.e(jSONObject);
        }
    };
    public final Signaling.Listener f = new Signaling.Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda4
        @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
        public final void onResponse(JSONObject jSONObject) {
            this.f$0.d(jSONObject);
        }
    };
    public final e i = new e(this);
    public final AsrOnlineReceiver$Listener j = new AsrOnlineReceiver$Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda5
        @Override // ru.ok.android.webrtc.asr_online.data_channels.AsrOnlineReceiver$Listener
        public final void onAsrDataReceived(AsrRecvDataPackage asrRecvDataPackage) {
            this.f$0.a(asrRecvDataPackage);
        }
    };
    public final Handler mainLoopHandler = new Handler(Looper.getMainLooper());
    public final EnumSet p = EnumSet.noneOf(Option.class);
    public boolean w = false;
    public final f x = new f(this);
    public boolean y = false;
    public final ArrayList A = new ArrayList();
    public boolean F = false;
    public boolean L = true;
    public boolean M = true;
    public final g U = new g(this);
    public final h V = new h(this);
    public final DelayedVideoRendererSource delayedVideoRendererSource = new i(this);
    public final CopyOnWriteArraySet d0 = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet e0 = new CopyOnWriteArraySet();
    public int v0 = 0;
    public volatile boolean W0 = false;
    public final c a1 = new c(this);

    public interface CustomDataListener {
        void onCustomData(CallParticipant.ParticipantId participantId, JSONObject jSONObject);
    }

    public interface EventListener {
        void onEvent(Call call, CallEvents callEvents, Object obj);
    }

    public enum HandleParticipantAddedResult {
        OK,
        ERROR_STATE_ACCEPTED
    }

    public interface OnConnectedListener {
        void onConnected(Call call);
    }

    public enum Option {
        REQUIRE_AUTH_TO_JOIN,
        WAITING_HALL,
        RECURRING,
        FEEDBACK,
        AUDIENCE_MODE,
        ASR,
        WAIT_FOR_ADMIN,
        ADMIN_IS_HERE
    }

    public interface PeerConnectionEventListener {
        void onIceRestart();

        void onNegotiationError(NegotiationError negotiationError);

        void onPeerConnectionStateChanged(PeerConnection.PeerConnectionState peerConnectionState);

        void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent);
    }

    public Call(Context context, CallParams callParams, boolean z, boolean z2, final CallParticipant callParticipant, ConversationIdProvider conversationIdProvider, RTCStatistics rTCStatistics, final RTCLog rTCLog, final RTCLogConfiguration rTCLogConfiguration, OKCameraCapturer.Factory factory, RotationProvider rotationProvider, final AnimojiDataSupplierInterface animojiDataSupplierInterface, final TimeProvider timeProvider, CallAnalyticsSender callAnalyticsSender, PreferencesHelper preferencesHelper, ScreenCapturePermissionProvider screenCapturePermissionProvider, CallFlags callFlags, CallApiService callApiService) {
        this.t0 = timeProvider;
        CallListenersImpl callListenersImpl = new CallListenersImpl();
        this.K0 = callListenersImpl;
        CallSessionRooms callSessionRooms = new CallSessionRooms(callListenersImpl);
        this.L0 = callSessionRooms;
        final CallParticipants callParticipants = new CallParticipants(callParticipant, callListenersImpl, callSessionRooms, rTCLog);
        this.c0 = callParticipants;
        this.params = callParams;
        CallParams.Experiments experiments = callParams.getExperiments();
        this.m = experiments;
        this.S = LazyKt.lazy(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new CodecListEstimator();
            }
        });
        this.r = z;
        this.s = z2;
        MutableMediaSettings mutableMediaSettings = callParticipant.mediaSettings;
        this.n0 = mutableMediaSettings;
        this.o0 = new MediaModifiers();
        this.t = conversationIdProvider;
        this.h = callFlags;
        this.initialVideoEnabled = callFlags.getInitialVideoEnabled();
        this.I = rTCStatistics;
        this.logger = rTCLog;
        final WebRTCToInternalStatsMapper webRTCToInternalStatsMapper = new WebRTCToInternalStatsMapper(rTCLog);
        this.b0 = preferencesHelper;
        this.P0 = callParams.isDataChannelScreenshareSendEnabled();
        MappingProcessor mappingProcessor = new MappingProcessor();
        this.q0 = mappingProcessor;
        this.B0 = new CallWaitingRoomParticipantsParser(rTCLog);
        this.X0 = callApiService;
        callParams.getBadNetworkIndicatorConfig().getCalcNetworkStatusConfig();
        this.J = new BadConnectionProcessor(false, callParams.getBadNetworkIndicatorConfig().getSignalingConfig().getDcReportNetworkStatEnabled());
        this.C0 = new CodeBlockDurationLogger(rTCLog);
        this.F0 = a(webRTCToInternalStatsMapper);
        Context applicationContext = context.getApplicationContext();
        this.l = applicationContext;
        NetworkMonitor.init(applicationContext);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        this.g0 = new DummyCallTopology(callParticipants, callParams, rTCLog, rTCStatistics, callListenersImpl, timeProvider);
        TopologyProvider topologyProvider = new TopologyProvider(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.o();
            }
        });
        this.h0 = topologyProvider;
        CallStatisticsLogger callStatisticsLogger = new CallStatisticsLoggerModuleImpl(applicationContext, new CallAnalytics(rTCStatistics, callAnalyticsSender), timeProvider, connectivityManager, telephonyManager, rTCLog, topologyProvider, conversationIdProvider, callParams).getCallStatisticsLogger();
        this.G0 = callStatisticsLogger;
        Objects.requireNonNull(callStatisticsLogger);
        this.g = new Call$$ExternalSyntheticLambda23(callStatisticsLogger);
        addTopologyChangedListener(callStatisticsLogger);
        callStatisticsLogger.getActiveEncodersStats().onCallStarted();
        rTCLog.log("OKRTCCall", "Call<init> caller = " + z + " " + Build.MANUFACTURER + " " + Build.MODEL + " " + Build.DEVICE);
        topologyProvider.setTopology(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.p();
            }
        });
        this.W = new StatsReportHandler(callParams, rTCLog, rTCStatistics, callParticipants.getCurrentUserParticipant());
        logStatAppEvent("rtc.init.sw.codec.false");
        StringBuilder sb = new StringBuilder("rtc.abi.");
        sb.append(Build.CPU_ABI);
        logStatAppEvent(sb.toString());
        CallCodecLogger callCodecLogger = new CallCodecLogger(rTCLog, rTCStatistics);
        this.V0 = callCodecLogger;
        callCodecLogger.logCodecs();
        EglBase eglBaseCreate = EglBase.create();
        this.rootEglBase = eglBaseCreate;
        rTCLog.log("OKRTCCall", MiscHelper.identity2(eglBaseCreate) + " was created");
        this.displayRenderer = new CallOpenGLRenderer(rTCLog, eglBaseCreate.getEglBaseContext(), EglBase.CONFIG_PLAIN, null);
        int numberOfCameras = Camera.getNumberOfCameras();
        this.numberOfCameras = numberOfCameras;
        logStat(StatKeys.callDevices, numberOfCameras + "_1");
        this.G = new Condition("pc_created", rTCLog);
        this.H = new Condition("accepted", rTCLog);
        DelegatingNetworkConditionProvider delegatingNetworkConditionProvider = new DelegatingNetworkConditionProvider(rTCLog);
        this.Q0 = delegatingNetworkConditionProvider;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.c = executorServiceNewSingleThreadExecutor;
        this.d = Executors.newSingleThreadExecutor();
        SharedPeerConnectionFactory sharedPeerConnectionFactory = new SharedPeerConnectionFactory(executorServiceNewSingleThreadExecutor, eglBaseCreate, rTCLog, callParams, delegatingNetworkConditionProvider, callStatisticsLogger.getCallEventualStatSender());
        this.X = sharedPeerConnectionFactory;
        LocalMediaPermissionProvider localMediaPermissionProvider = new LocalMediaPermissionProvider(context, rTCLog);
        this.a0 = localMediaPermissionProvider;
        SimpleVideoCaptureFactory simpleVideoCaptureFactoryBuild = new SimpleVideoCaptureFactory.Builder(context).setAdditionalWhitelistedCodecPrefixes(callParams.getAdditionalWhitelistedCodecPrefixes()).setOkCameraCapturerFactory(factory).setMediaPermissionsProvider(localMediaPermissionProvider).setUseCamera2Api(experiments.isCamera2ApiEnabled()).setRtcLog(rTCLog).build();
        this.Z = simpleVideoCaptureFactoryBuild;
        SharedLocalMediaStreamSource sharedLocalMediaStreamSourceBuild = new SharedLocalMediaStreamSource.Builder().setSharedPeerConnectionFactory(sharedPeerConnectionFactory).setVideoCaptureFactory(simpleVideoCaptureFactoryBuild).setMaxCameraFrameDimension(Integer.valueOf(experiments.getMaxCameraFrameDimension())).setMediaSettings(mutableMediaSettings).setContext(context).setRtcLog(rTCLog).setStartCameraCapturerOnDemand(callParams.getStartCameraCapturerOnDemand()).setEglContext(eglBaseCreate.getEglBaseContext()).setParams(callParams).setScreenshareChecker(new LocalMediaStreamAdapter.OutOfBandScreenshareChecker() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda25
            @Override // ru.ok.android.webrtc.LocalMediaStreamAdapter.OutOfBandScreenshareChecker
            public final boolean isScreenshareHandled() {
                return this.f$0.c();
            }
        }).setMediaPermissionsProvider(localMediaPermissionProvider).setRotationProvider(rotationProvider).setTimeProvider(timeProvider).setStatsTrackIdClassifierConsumer(new SharedLocalMediaStreamSource.StatsTrackIdClassifierConsumer() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda26
            @Override // ru.ok.android.webrtc.SharedLocalMediaStreamSource.StatsTrackIdClassifierConsumer
            public final void accept(StatsTrackIdClassifier statsTrackIdClassifier) {
                webRTCToInternalStatsMapper.setStatsTrackIdClassifier(statsTrackIdClassifier);
            }
        }).setScreenCaptureStateListener(new b(this)).build();
        this.Y = sharedLocalMediaStreamSourceBuild;
        sharedLocalMediaStreamSourceBuild.addEventListener(this);
        j jVar = new j(this);
        sharedLocalMediaStreamSourceBuild.w = jVar;
        if (sharedLocalMediaStreamSourceBuild.o != null) {
            sharedLocalMediaStreamSourceBuild.o.x = jVar;
        }
        mutableMediaSettings.addEventListener(new MutableMediaSettings.EventListener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda27
            @Override // ru.ok.android.webrtc.MutableMediaSettings.EventListener
            public final void onMediaSettingsChanged(MutableMediaSettings mutableMediaSettings2) {
                this.f$0.b(mutableMediaSettings2);
            }
        });
        mutableMediaSettings.addEventListener(new CurrentParticipantMediaChangedReporter(new Call$$ExternalSyntheticLambda7(callParticipants)));
        AndroidVideoDecoder.errorCallback = new Call$$ExternalSyntheticLambda8(this);
        NetworkMonitor.getInstance().addObserver(this);
        this.K = callParams.getEnableLossRttBadConnectionHandling();
        this.A0 = LazyKt.lazy(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Call.a(rTCLog, rTCLogConfiguration);
            }
        });
        this.D0 = new ThrottledMediaSettingsSender(new DiffMediaSettingsSender(new m(this), new l(this), rTCLog, callParams));
        this.E0 = new SignalingMediaSettingsCreator();
        this.r0 = new AnimojiCore(this, sharedPeerConnectionFactory, rTCLog, mappingProcessor, animojiDataSupplierInterface, mutableMediaSettings, eglBaseCreate);
        animojiDataSupplierInterface.addOnReadyCallback(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.a(animojiDataSupplierInterface);
            }
        });
        CallMediaOptionsDelegate callMediaOptionsDelegate = new CallMediaOptionsDelegate(callParticipants, rTCLog, new Call$$ExternalSyntheticLambda6(this), new SessionRoomCommonParser(rTCLog), new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return callParticipants.getActiveRoomId();
            }
        }, localMediaPermissionProvider, callParams);
        this.z0 = callMediaOptionsDelegate;
        SignalingParsers signalingParsers = new SignalingParsers(rTCLog, callParticipants.getCurrentUserParticipant(), callMediaOptionsDelegate);
        this.H0 = signalingParsers;
        CallSessionRoomsManager callSessionRoomsManagerA = a(rTCLog, callParticipants, callSessionRooms, callMediaOptionsDelegate, callListenersImpl, signalingParsers);
        this.M0 = callSessionRoomsManagerA;
        this.I0 = a(rTCLog, callSessionRoomsManagerA, callParticipants, signalingParsers);
        this.J0 = new RtcNotificationHandlers(callListenersImpl, rTCLog);
        this.recordManager = LazyKt.lazy(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.q();
            }
        });
        this.asrRecordManager = LazyKt.lazy(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.r();
            }
        });
        this.asrOnlineManager = LazyKt.lazy(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.s();
            }
        });
        this.N0 = LazyKt.lazy(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.a(timeProvider);
            }
        });
        FirstDataStatModuleImpl firstDataStatModuleImpl = new FirstDataStatModuleImpl(callStatisticsLogger.getCallEventualStatSender(), webRTCToInternalStatsMapper, timeProvider, z, z2, experiments.isDirectJoinEventEnabled(), new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return callParticipant.getParticipantId();
            }
        }, topologyProvider, new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(callParticipants.size());
            }
        }, rTCLog);
        this.O0 = firstDataStatModuleImpl.getFirstDataStat();
        callListenersImpl.addParticipantsListener(firstDataStatModuleImpl.getFirstDataStatCallParticipantsListener());
        this.S0 = new CallStereoRoom(this);
        this.u0 = screenCapturePermissionProvider;
        OwnTalkingReporter ownTalkingReporter = new OwnTalkingReporter(rTCLog, new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.t();
            }
        });
        this.T0 = ownTalkingReporter;
        ownTalkingReporter.setListener(new Call$$ExternalSyntheticLambda19(callParticipants));
        registerAudioSampleCallback(new VoiceAudioLevelListener(new Call$$ExternalSyntheticLambda20(ownTalkingReporter)), 200L);
        this.callEndInfoHolder = new CallEndInfoHolder(rTCLog);
    }

    public final void a(AsrRecvDataPackage asrRecvDataPackage) {
        this.K0.getAsrOnlineListenerProxy().onAsrDataPackage(asrRecvDataPackage);
    }

    public void addEventListener(EventListener eventListener) {
        this.A.add(eventListener);
    }

    public void addTopologyChangedListener(TopologyChangedListener topologyChangedListener) {
        this.e0.add(topologyChangedListener);
    }

    public final boolean c() {
        return this.params.isDataChannelScreenshareSendEnabled();
    }

    public void connectIfReady() {
        boolean z;
        if (a() && !this.U0) {
            this.U0 = true;
            if (!this.a0.isMicrophonePermissionGranted()) {
                this.n0.enableAudio(false);
            }
            if (this.a0.isCameraPermissionGranted()) {
                z = this.initialVideoEnabled && ((isVideoPermittedForParticipant() && isVideoPermittedForCall()) || isMeCreatorOrAdmin());
                if (z) {
                    b(true);
                }
            } else {
                this.n0.enableVideo(false);
                z = false;
            }
            logStat(StatKeys.callAcceptIncoming, z ? "video" : "audio");
            if (PeerConnectionClient.isEarlyAudioRecordingEnabled() && this.n0.isAudioEnabled()) {
                if ((!this.a0.isMicrophonePermissionGranted() && this.a0.update() && this.a0.isMicrophonePermissionGranted()) || PeerConnectionClient.isEarlyAudioRecordingEnabled()) {
                    this.X.c();
                }
                this.X.e(false);
            }
            this.logger.log("OKRTCCall", "createPeerConnectionIfReady");
            MiscHelper.throwIfNotMainThread();
            if (this.D) {
                this.logger.log("OKRTCCall", "   peerConnectionCreated");
            } else {
                if (this.z == null) {
                    throw new IllegalStateException("No ice servers");
                }
                this.logger.log("OKRTCCall", "createPeerConnectionIfReady impl");
                this.D = true;
                this.Q = true;
                a(this.g0);
                if (this.a0.isCameraPermissionGranted()) {
                    b(CallEvents.CAMERA_CHANGED, (Object) null);
                }
            }
            this.logger.log("OKRTCCall", "apply local media settings once connection requested");
            this.Y.start();
            x();
        }
    }

    public boolean containsInOptions(Option option) {
        return this.p.contains(option);
    }

    public void conversationEnded(String str, String str2) {
        a(str, (HangupInfo) null, (HangupReason) null, str2);
    }

    public final void d(JSONObject jSONObject) {
        this.logger.log("OKRTCCall", "handleSignalingError, " + jSONObject);
        String strOptString = jSONObject.optString(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
        String strOptString2 = jSONObject.optString("error");
        String strOptString3 = jSONObject.optString("reason");
        if ("error".equals(strOptString)) {
            logStatAppEvent("rtc.error." + strOptString2);
            if ("conversation-ended".equals(strOptString2) || "conversation-not-found".equals(strOptString2) || "illegal-conversation-state".equals(strOptString2) || "no-call".equals(strOptString2) || ("call-unfeasible".equals(strOptString2) && Arrays.asList(CallFeasibilityStatus.OLD_VERSION, CallFeasibilityStatus.UNKNOWN_ERROR, CallFeasibilityStatus.UNSUPPORTED).contains(CallFeasibilityStatusExtKt.safeValueOf(jSONObject.optString("status"))))) {
                if (strOptString3 != null) {
                    this.rejectReason = HangupReason.safeValueOf(strOptString3);
                    this.callEndInfoHolder.setReason(SignalingCallEndMapper.getCallEndReason(SignalingHangupReason.getFromSignalingKey(strOptString3)));
                }
                conversationEnded("signaling.error." + strOptString2, strOptString2);
                return;
            }
            if ("call-unfeasible".equals(strOptString2)) {
                b(CallEvents.SIGNALING_ERROR, new SignalingErrors$GenericError(CallFeasibilityStatusExtKt.safeValueOf(jSONObject.optString("status")), jSONObject.optString("message"), jSONObject.getLong("stamp"), jSONObject.getLong("sequence")) { // from class: ru.ok.android.webrtc.SignalingErrors$CallIsUnfeasibleError
                    public final CallFeasibilityStatus status;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        final String str = "call-unfeasible";
                        new Exception(str, str, j, j) { // from class: ru.ok.android.webrtc.SignalingErrors$GenericError
                            public final long seq;
                            public final long stamp;
                            public final String type;

                            {
                                super(str);
                                this.type = str;
                                this.stamp = j;
                                this.seq = j;
                            }
                        };
                        this.status = callFeasibilityStatus;
                    }
                });
                return;
            }
            if ("invalid-token".equals(strOptString2)) {
                this.k.dispose();
                b(CallEvents.INVALID_TOKEN, (Object) null);
                return;
            }
            if ("service-unavailable".equals(strOptString2)) {
                a("signaling.error." + strOptString2, (HangupInfo) null, HangupReason.SERVICE_UNAVAILABLE, strOptString2);
                return;
            }
            if ("illegal-participant-state".equals(strOptString2)) {
                if ("ACCEPTED".equals(jSONObject.optString("state"))) {
                    b(CallEvents.ACCEPTED_ON_OTHER_DEVICE, (Object) null);
                    destroy("accepted.on.other.device.error", null);
                    return;
                } else {
                    conversationEnded("signaling.error." + strOptString2, strOptString2);
                    return;
                }
            }
            if ("conversation-recording".equals(strOptString2)) {
                Consumer consumer = this.R;
                if (consumer != null) {
                    consumer.accept(jSONObject.optString("description"));
                    return;
                }
                return;
            }
            if ("invalid-request".equals(strOptString2)) {
                conversationEnded("invalid.request", strOptString2);
                return;
            }
            if (!"gen.obsoleteClient".equals(strOptString2)) {
                this.logger.log("OKRTCCall", "signaling.error." + strOptString2);
                return;
            }
            this.rejectReason = HangupReason.OBSOLETE_CLIENT;
            String strOptString4 = jSONObject.optString("explanationHtml");
            HangupInfo hangupInfo = strOptString4 != null ? new HangupInfo(null, strOptString4) : null;
            this.callEndInfoHolder.setReason(new ConversationEndReason.ObsoleteClient(strOptString4));
            a("signaling.error." + strOptString2, hangupInfo, (HangupReason) null, strOptString2);
        }
    }

    public void destroy(String str, HangupReason hangupReason) {
        this.logger.log("OKRTCCall", "destroy.reason=" + str);
        MiscHelper.throwIfNotMainThread();
        if (this.q) {
            this.logger.log("OKRTCCall", "   already destroyed, reason=" + this.n);
            return;
        }
        this.q = true;
        this.callEndInfoHolder.setReason(HangupReasonMapper.getCallEndReason(hangupReason));
        this.G0.getCallBatteryStatSender().onCallFinished();
        this.G0.getActiveEncodersStats().onCallEnded();
        removeTopologyChangedListener(this.G0);
        CallOpenGLRenderer callOpenGLRenderer = this.displayRenderer;
        if (callOpenGLRenderer != null) {
            callOpenGLRenderer.release();
        }
        this.r0.release();
        NetworkMonitor.getInstance().removeObserver(this);
        this.d0.clear();
        this.e0.clear();
        this.F0.release();
        this.mainLoopHandler.removeCallbacks(this.x);
        this.g0.release();
        DelegatingNetworkConditionProvider delegatingNetworkConditionProvider = this.Q0;
        if (delegatingNetworkConditionProvider != null) {
            delegatingNetworkConditionProvider.removeEventListener(this.g0);
        }
        this.g0 = new DummyCallTopology(this.c0, this.params, this.logger, this.I, this.K0, this.t0);
        this.h0.setTopology(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.j();
            }
        });
        CallTopology callTopology = this.i0;
        if (callTopology != null) {
            callTopology.release();
            this.i0 = null;
        }
        StatBasedNetworkStateProvider statBasedNetworkStateProvider = this.R0;
        if (statBasedNetworkStateProvider != null) {
            statBasedNetworkStateProvider.release();
        }
        logStatAppEvent("rtc.destroy." + str);
        this.n = str;
        if (this.y) {
            this.u = (SystemClock.elapsedRealtime() - this.v) + this.u;
            this.y = false;
        }
        long j = this.u;
        if (j == 0) {
            logStatAppEvent("rtc.connected.time2.-1");
        } else {
            long j2 = j / 60000;
            this.u = j2;
            this.u = Math.min(j2, 10L);
            logStatAppEvent("rtc.connected.time2." + this.u);
        }
        Signaling signaling = this.k;
        if (signaling != null && this.M) {
            signaling.removeNotificationListener(this.e);
            this.k.removeErrorListener(this.f);
            this.k.removeConnectionListener(this.g);
            this.k.dispose();
            this.k = null;
        }
        this.c0.clear();
        this.c0.release();
        this.Y.setVideoRenderer(null);
        this.Y.release();
        this.Z.release();
        this.X.release();
        this.c.execute(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        });
        b(CallEvents.DESTROYED, (Object) null);
        this.w0 = null;
        this.z0.release();
        this.D0.release();
        this.G0.release();
        this.T0.release();
        AndroidVideoDecoder.errorCallback = null;
        this.V0.release();
    }

    public final /* synthetic */ Signaling e() {
        return this.k;
    }

    public final /* synthetic */ Signaling f() {
        return this.k;
    }

    public Unit forceP2PRelay() {
        if (!this.m.getUseP2PRelayEnabled()) {
            return Unit.INSTANCE;
        }
        if (this.r && this.g0.is(Topology.DIRECT) && !this.W0) {
            this.W0 = true;
            this.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda51
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.n();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Signaling g() {
        return this.k;
    }

    public CallEventualStatSender getCallEventualStatSender() {
        return this.G0.getCallEventualStatSender();
    }

    public CallListenersCollection getCallListenersCollection() {
        return this.K0;
    }

    public CallParticipant getCurrentUserCallParticipant() {
        return this.c0.getCurrentUserParticipant();
    }

    public MutableMediaSettings getCurrentUserMediaSettings() {
        return this.n0;
    }

    public String getDestroyReason() {
        return this.n;
    }

    public CallMediaOptionsChangeVerifier getMediaOptionsChangeVerifier() {
        return this.z0;
    }

    public CallParticipant getOpponent() {
        int size = this.c0.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (CallParticipant) this.c0.getActiveSessionRoomParticipants().iterator().next();
        }
        throw new RuntimeException("group call");
    }

    public CallParticipant.ParticipantId getOpponentIdSafe() {
        List activeParticipantsIds = this.c0.getActiveParticipantsIds();
        if (activeParticipantsIds.size() == 1) {
            return (CallParticipant.ParticipantId) activeParticipantsIds.get(0);
        }
        return null;
    }

    public CallParticipant getParticipant(CallParticipant.ParticipantId participantId) {
        return this.c0.getParticipant(participantId);
    }

    public MediaStat getParticipantMediaStat(CallParticipant callParticipant) {
        if (this.q) {
            return null;
        }
        return this.W.getMediaStat(callParticipant);
    }

    public Collection getParticipants() {
        return this.c0.getActiveSessionRoomParticipants();
    }

    public Signaling getSignaling() {
        return this.k;
    }

    public int getVideoCaptureState() {
        return this.Y.getVideoCaptureState();
    }

    public void getWaitingRoomParticipants(CallWaitingParticipantId callWaitingParticipantId, int i, boolean z, final Consumer consumer, final Runnable runnable) {
        this.k.send(SignalingProtocol.createWaitingRoomParticipantsList(callWaitingParticipantId, i, z), new Signaling.Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda49
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject) {
                this.f$0.a(consumer, runnable, jSONObject);
            }
        }, new Signaling.Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda50
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject) {
                runnable.run();
            }
        });
    }

    public final /* synthetic */ Signaling h() {
        return this.k;
    }

    public void hangup(HangupParameters hangupParameters) {
        HangupReason reason = hangupParameters.getReason();
        if (reason == null) {
            reason = this.r ? (isAnswered() || !this.h.getStartedAsP2P()) ? HangupReason.HUNGUP : HangupReason.CANCELED : isAnswered() ? HangupReason.HUNGUP : HangupReason.REJECTED;
        }
        a(reason, hangupParameters.isEndCallForAllThroughExternalApiCalled());
    }

    public final /* synthetic */ CallTopology i() {
        return this.g0;
    }

    public void init(Signaling.Transport transport, List list, String str, boolean z) {
        this.logger.log("OKRTCCall", "init");
        MiscHelper.throwIfNotMainThread();
        if (this.C) {
            throw new IllegalStateException("Is already initialized");
        }
        this.C = true;
        Signaling signaling = new Signaling(transport, str, this.t, this.logger, this.I, this.params.getTimeouts().getSignalingMaxRetryCount(), this.params.getTimeouts().getSignalingMaxRetryTimeout(), this.params.isFastRecoverEnabled(), this.m.isEnqueuedCommandMergeEnabled(), this.m.isSignalingUnavailableEmulationEnabled());
        this.k = signaling;
        signaling.addNotificationListener(this.e);
        this.k.addErrorListener(this.f);
        this.k.addConnectionListener(this.g);
        this.z = list;
        this.logger.log("OKRTCCall", this.c0.size() + " participants");
        if (this.c0.size() > 1) {
            a(Topology.SERVER, false);
        } else if (this.c0.size() == 1) {
            a(Topology.DIRECT, false);
            if (z) {
                this.g0.setState(1);
            }
        }
        if (this.r && !this.m.isStartCallByExternalIdEnabled()) {
            if (this.w) {
                this.logger.log("OKRTCCall", "Can't start interaction twice. Ignore");
            } else {
                this.w = true;
                x();
                Iterator it = getParticipants().iterator();
                while (it.hasNext()) {
                    this.g0.createOfferFor((CallParticipant) it.next(), true);
                }
                logStat(StatKeys.callStart, this.initialVideoEnabled ? "video" : "audio");
            }
        }
        if (this.F) {
            setMuted(true);
        }
        if (this.K) {
            this.J.registerCallback(new o(this));
        }
        this.G0.getCallBatteryStatSender().onCallStarted();
    }

    public boolean isAdminHere() {
        return containsInOptions(Option.ADMIN_IS_HERE);
    }

    public boolean isAnswered() {
        return this.r ? this.H.isFired() : this.p0;
    }

    public boolean isAsrAvailable() {
        return containsInOptions(Option.ASR);
    }

    public boolean isAudioMixEnabled() {
        return this.g0.is(Topology.SERVER);
    }

    public boolean isConcurrent() {
        return this.E;
    }

    public boolean isDestroyed() {
        return this.q;
    }

    public boolean isFeedbackEnabled() {
        return containsInOptions(Option.FEEDBACK);
    }

    public boolean isGroupCall() {
        return this.c0.size() > 1;
    }

    public boolean isMeCreatorOrAdmin() {
        return isParticipantCreatorOrAdmin(this.c0.getCurrentUserParticipant());
    }

    public boolean isMuted() {
        return !this.n0.isAudioEnabled();
    }

    public boolean isMyScreenCaptureEnabled() {
        return this.n0.isScreenCaptureEnabled();
    }

    public boolean isParticipantAdmin(CallParticipant callParticipant) {
        Iterator it = callParticipant.getRoles().iterator();
        while (it.hasNext()) {
            if (((CallParticipant.Role) it.next()) == CallParticipant.Role.ADMIN) {
                return true;
            }
        }
        return false;
    }

    public boolean isParticipantCreatorOrAdmin(CallParticipant callParticipant) {
        for (CallParticipant.Role role : callParticipant.getRoles()) {
            if (role == CallParticipant.Role.ADMIN || role == CallParticipant.Role.CREATOR) {
                return true;
            }
        }
        return false;
    }

    public boolean isRecurring() {
        return containsInOptions(Option.RECURRING);
    }

    public boolean isVideoEnabled() {
        return this.n0.isVideoEnabled();
    }

    public boolean isVideoPermittedForCall() {
        return this.z0.getMediaOptionsForCall(this.c0.getActiveRoomId()).getVideoState() == MediaOptionState.UNMUTED;
    }

    public boolean isVideoPermittedForParticipant() {
        return this.z0.getMediaOptionsForCurrentUser().getVideoState() == MediaOptionState.UNMUTED;
    }

    public boolean isWaitingRoomEnabled() {
        return containsInOptions(Option.WAITING_HALL);
    }

    public final /* synthetic */ CallTopology j() {
        return this.g0;
    }

    public final void k() {
        try {
            this.logger.log("OKRTCCall", "Releasing " + MiscHelper.identity2(this.rootEglBase));
            this.rootEglBase.release();
            this.logger.log("OKRTCCall", MiscHelper.identity2(this.rootEglBase) + " was released");
        } catch (Exception e) {
            this.logger.reportException("OKRTCCall", "release.egl", e);
        }
    }

    public final /* synthetic */ void l() {
        this.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda42
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k();
            }
        });
    }

    public void logStat(StatKeys statKeys, String str) {
        this.I.log(statKeys, str, (String) null);
    }

    public void logStatAppEvent(String str) {
        logStat(StatKeys.app_event, str);
    }

    public final /* synthetic */ Unit m() {
        b(this.s0);
        return Unit.INSTANCE;
    }

    public final void n() {
        a(Topology.DIRECT, false);
        this.g0.setState(1);
        Iterator it = getParticipants().iterator();
        while (it.hasNext()) {
            this.g0.createOfferFor((CallParticipant) it.next(), true);
        }
    }

    public final /* synthetic */ CallTopology o() {
        return this.g0;
    }

    @Override // org.webrtc.NetworkMonitor.NetworkObserver
    public void onConnectionTypeChanged(NetworkChangeDetector.ConnectionType connectionType) {
        final boolean z = connectionType != NetworkChangeDetector.ConnectionType.CONNECTION_NONE;
        this.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(z);
            }
        });
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology.EventListener
    public void onFingerprintChanged(CallTopology callTopology, CallParticipant callParticipant, long j) {
        this.K0.getFingerprintListenerProxy().onCallParticipantFingerprint(callParticipant, j);
    }

    @Override // ru.ok.android.webrtc.LocalMediaStreamSource.EventListener
    public void onLocalMediaStreamChanged(LocalMediaStreamSource.LocalMediaStream localMediaStream) {
        this.logger.log("OKRTCCall", "onLocalMediaStreamChanged, " + MiscHelper.identity2(localMediaStream));
        this.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda48
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.u();
            }
        });
    }

    public HandleParticipantAddedResult onParticipantAddedToCall(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
        CallParticipant callParticipantAddOrUpdate;
        if (jSONObject == null) {
            callParticipantAddOrUpdate = this.c0.addOrUpdate(new ParticipantAddOrUpdateParams.Builder(participantId).build(), SessionRoomId.MainCall.INSTANCE);
        } else {
            if ("ACCEPTED".equals(SignalingProtocol.getParticipantStateFromParticipant(jSONObject))) {
                return HandleParticipantAddedResult.ERROR_STATE_ACCEPTED;
            }
            CallMediaOptionsDelegate callMediaOptionsDelegate = this.z0;
            SessionRoomId.MainCall mainCall = SessionRoomId.MainCall.INSTANCE;
            callParticipantAddOrUpdate = this.c0.addOrUpdate(new ParticipantAddOrUpdateParams.Builder(participantId).setAcceptedCallPeer(SignalingProtocol.createPeerFromParent(jSONObject)).setMediaOptions(callMediaOptionsDelegate.createParticipantMediaOptions(jSONObject, participantId, "onParticipantAddedToCall", callMediaOptionsDelegate.getMediaOptionsForCall(mainCall).toMap(), true)).setMediaSettingsIfNotNull(SignalingProtocol.createMediaSettingsFromParent(jSONObject)).setRoles(SignalingProtocol.createRolesFromParent(jSONObject)).setExternalIdIfNotNull(SignalingProtocol.createExternalIdFromParent(jSONObject)).setMovies(this.H0.movieSharesInfoParser.parseMoviesFromParticipant(jSONObject, mainCall)).setSessionState(SignalingProtocol.getSessionStateFromParticipant(jSONObject)).build(), mainCall);
        }
        this.g0.createOfferFor(callParticipantAddOrUpdate, true);
        return HandleParticipantAddedResult.OK;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology.EventListener
    public void onTopologyCreated(CallTopology callTopology) {
        this.logger.log("OKRTCCall", "handleTopologyCreated, " + callTopology);
        if (this.G.isFired()) {
            return;
        }
        this.G.fire();
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology.EventListener
    public void onTopologyIceConnectionChange(CallTopology callTopology, PeerConnection.IceConnectionState iceConnectionState) {
        int i;
        this.logger.log("OKRTCCall", "handleTopologyIceConnectionChange, " + callTopology + ", state=" + iceConnectionState);
        logStat(StatKeys.callIceConnectionState, iceConnectionState.toString());
        if (callTopology != this.g0) {
            if (callTopology != this.i0) {
                this.logger.reportException("OKRTCCall", "topology.ice.conn.change", new Exception("unexpected.topology"));
                return;
            }
            return;
        }
        boolean z = iceConnectionState == PeerConnection.IceConnectionState.CONNECTED;
        this.G0.onPeerConnectionConnected(z);
        if (z) {
            this.G0.reset();
            this.y = true;
            if (this.L) {
                this.G0.logConnection(callTopology);
            }
            this.L = false;
            this.v = SystemClock.elapsedRealtime();
            b(CallEvents.ICE_CONNECTED, (Object) null);
            this.mainLoopHandler.removeCallbacks(this.x);
            if (this.K) {
                this.J.notifyConnectionChanged();
            }
            this.v0 = 0;
            CallTopology callTopology2 = this.i0;
            if (callTopology2 != null) {
                callTopology2.release();
                this.i0 = null;
                return;
            }
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.DISCONNECTED) {
            if (this.y) {
                this.u = (SystemClock.elapsedRealtime() - this.v) + this.u;
            }
            this.y = false;
            b(CallEvents.ICE_DISCONNECTED, (Object) null);
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
            CallTopology callTopology3 = this.g0;
            Topology topology = Topology.SERVER;
            if (callTopology3.is(topology) && NetworkMonitor.isOnline() && (i = this.v0) < 3) {
                this.v0 = i + 1;
                a(topology, true);
                a(this.g0);
            }
            this.mainLoopHandler.removeCallbacks(this.x);
            boolean zIs = callTopology.is(Topology.DIRECT);
            if (!(this.joinLink == null && this.T == 0 && this.h.getStartedAsP2P()) && zIs) {
                return;
            }
            this.mainLoopHandler.postDelayed(this.x, this.params.getTimeouts().getTimeoutIceReconnectMillis());
        }
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology.EventListener
    public void onTopologyOfferCreated(CallTopology callTopology, CallParticipant callParticipant, SessionDescription sessionDescription) {
        this.logger.log("OKRTCCall", "handleTopologyOfferCreated, " + callTopology + ", " + callParticipant + ", sdp=" + sessionDescription.type);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology.EventListener
    public void onTopologyRemoteVideoTrackAdded(CallTopology callTopology, CallParticipant callParticipant, String str) {
    }

    @Override // ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener
    public void onTopologyUpgradeEvent(TopologyChangedEvent topologyChangedEvent) {
        this.K0.getTopologyUpgradeListenerProxy().onTopologyUpgradeEvent(topologyChangedEvent);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology.EventListener
    public void onTopologyUpgradeProposed(CallTopology callTopology) {
        if (callTopology.is(Topology.DIRECT)) {
            this.logger.log("OKRTCCall", "onTopologyUpgradeProposed");
            this.k.send(SignalingProtocol.createSwitchTopology("SERVER", false));
            this.mainLoopHandler.removeCallbacks(this.x);
            this.mainLoopHandler.postDelayed(this.x, this.params.getTimeouts().getTimeoutIceReconnectMillis());
        }
    }

    public void onUserAnswered() {
        this.logger.log("OKRTCCall", "onUserAnswered");
        if (!this.y0 || (this.S0.isActive() && this.S0.canAnswerRightNow())) {
            this.S0.onUserAnswered();
            boolean z = this.p0;
            this.p0 = true;
            if (a()) {
                this.f0 = true;
                CallParticipant currentUserParticipant = this.c0.getCurrentUserParticipant();
                boolean z2 = !z && currentUserParticipant.isCallAccepted();
                if (currentUserParticipant.isCallAccepted()) {
                    x();
                } else {
                    currentUserParticipant.setCallAccepted();
                    w();
                }
                if (z2) {
                    a(this.g0);
                    b(CallEvents.CALL_ACCEPTED, (Object) null);
                }
            }
        }
    }

    public final /* synthetic */ CallTopology p() {
        return this.g0;
    }

    public final /* synthetic */ CallRecordManager q() {
        return new CallRecordManager(this.H0.recordInfoParser, this.K0);
    }

    public final /* synthetic */ CallAsrRecordManager r() {
        return new CallAsrRecordManager(this.H0.asrParser, this.K0);
    }

    public void registerAudioSampleCallback(MicSampleListener micSampleListener, long j) {
        this.X.b(micSampleListener, j);
    }

    public void removeAudioSampleCallback(MicSampleListener micSampleListener) {
        this.X.b(micSampleListener);
    }

    public void removeEventListener(EventListener eventListener) {
        this.A.remove(eventListener);
    }

    public void removeParticipant(final CallParticipant.ParticipantId participantId, boolean z) {
        this.logger.log("OKRTCCall", "removeParticipant, participant=" + participantId);
        if (a()) {
            this.G0.logRemoveParticipant(participantId, getParticipant(participantId));
            try {
                if (participantId.equals(this.w0)) {
                    this.w0 = null;
                    b(CallEvents.PIN_PARTICIPANT, (Object) null);
                }
                this.k.send(SignalingProtocol.createRequestRemoveParticipant(participantId, z), new Signaling.Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda29
                    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
                    public final void onResponse(JSONObject jSONObject) {
                        this.f$0.c(participantId, jSONObject);
                    }
                });
            } catch (JSONException e) {
                throw new RuntimeException("Remove participant command failed", e);
            }
        }
    }

    public void removeTopologyChangedListener(TopologyChangedListener topologyChangedListener) {
        this.e0.remove(topologyChangedListener);
    }

    public void requestAsr(boolean z) {
        this.g0.requestAsrDataChannel(z);
    }

    public final /* synthetic */ CallAsrOnlineManager s() {
        return new CallAsrOnlineManagerImpl(this.K0);
    }

    public void setAudioCaptureEnabled(boolean z) {
        if (a() && this.g0.is(Topology.SERVER)) {
            MediaProjection screenShareMediaProjection = z ? this.Y.getScreenShareMediaProjection(this.n0.isFastScreenCaptureEnabled()) : null;
            if (screenShareMediaProjection != null) {
                this.X.b(this.Y, screenShareMediaProjection);
                if (this.n0.enableAudioSharing(true)) {
                    x();
                    b(CallEvents.LOCAL_MEDIA_SETTINGS_CHANGED, (Object) null);
                    return;
                }
                return;
            }
            this.X.b(this.Y);
            if (this.n0.enableAudioSharing(false)) {
                x();
                b(CallEvents.LOCAL_MEDIA_SETTINGS_CHANGED, (Object) null);
            }
        }
    }

    public void setConcurrent(boolean z) {
        this.E = z;
    }

    public void setConnectionListener(OnConnectedListener onConnectedListener) {
        MiscHelper.throwIfNotMainThread();
        if (!this.o || onConnectedListener == null) {
            this.O = onConnectedListener;
        } else {
            onConnectedListener.onConnected(this);
        }
    }

    public void setCustomDataListener(CustomDataListener customDataListener) {
        this.l0 = customDataListener;
    }

    public void setKeywordSpotterParams(final KeywordSpotterParams keywordSpotterParams) {
        final SharedPeerConnectionFactory sharedPeerConnectionFactory = this.X;
        if (sharedPeerConnectionFactory == null) {
            return;
        }
        this.c.execute(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(sharedPeerConnectionFactory, keywordSpotterParams);
            }
        });
    }

    public void setLocalAnimojiRenderers(List list) {
        CallParticipant.ParticipantId participantId = getCurrentUserCallParticipant().getParticipantId();
        if (participantId == null) {
            return;
        }
        this.r0.setRenderers(new CallVideoTrackParticipantKey.Builder().setParticipantId(participantId).setType(VideoTrackType.ANIMOJI).build(), list);
    }

    public void setLocalVideoRenderer(VideoSink videoSink) {
        if (a()) {
            this.Y.setVideoRenderer(videoSink);
        }
    }

    public void setMuted(boolean z) {
        if (a()) {
            if (!z && ((!this.a0.isMicrophonePermissionGranted() && this.a0.update() && this.a0.isMicrophonePermissionGranted()) || PeerConnectionClient.isEarlyAudioRecordingEnabled())) {
                this.X.c();
            }
            if (this.z0.handleMediaOptionsForSetMuted(z)) {
                this.X.e(z);
                this.n0.enableAudio(!z);
                x();
            }
        }
    }

    public void setPeerConnectionEventListener(PeerConnectionEventListener peerConnectionEventListener) {
        this.P = peerConnectionEventListener;
    }

    public void setRecordErrorConsumer(Consumer consumer) {
        this.R = consumer;
    }

    public void setRemoteVideoRenderers(CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        if (a()) {
            this.g0.setRemoteVideoRenderers(callVideoTrackParticipantKey, list);
            this.r0.setRenderers(callVideoTrackParticipantKey, list);
        }
    }

    public void setScreenCaptureEnabled(boolean z, boolean z2) {
        if (a() && a()) {
            if (z) {
                logStatAppEvent("rtc.screencapture.enabled");
            }
            if (this.z0.handleMediaOptionsForSetScreenCapture(z)) {
                if (this.n0.enableScreenCapture(z, z2)) {
                    x();
                    b(CallEvents.LOCAL_MEDIA_SETTINGS_CHANGED, (Object) null);
                }
                if (this.g0 == null) {
                    return;
                }
                PeerVideoSettings peerVideoSettings = (!isMyScreenCaptureEnabled() || this.P0) ? this.Z0 : this.Y0;
                if (peerVideoSettings == null) {
                    return;
                }
                if (this.g0.isActive()) {
                    this.g0.presetVideoSettings(peerVideoSettings);
                } else {
                    this.g0.onPeerVideoSettingsChange(peerVideoSettings);
                }
            }
        }
    }

    public void setVideoEnabled(boolean z) {
        if (a()) {
            logStatAppEvent("rtc.video.switch");
            b(z);
            x();
        }
    }

    public void setVideoRendererSource(DelayedVideoRendererSource delayedVideoRendererSource) {
        if (a()) {
            this.j0 = delayedVideoRendererSource;
            if (delayedVideoRendererSource == null) {
                this.g0.clearRemoteVideoRenderers();
            }
        }
    }

    public void switchCamera(CameraParams cameraParams) {
        if (a() && this.a0.isCameraPermissionGranted()) {
            this.logger.log("OKRTCCall", "switchCamera");
            logStatAppEvent("rtc.switch_camera");
            this.Y.switchCamera(cameraParams);
        }
    }

    public final /* synthetic */ Boolean t() {
        return Boolean.valueOf(this.c0.getCurrentUserParticipant().isAudioEnabled());
    }

    public Topology topologyIdentity() {
        return this.g0.getIdentity();
    }

    public final void u() {
        if (this.q) {
            return;
        }
        int videoCaptureState = this.Y.getVideoCaptureState();
        boolean z = true;
        if (videoCaptureState != 2 && videoCaptureState != 1) {
            z = false;
        }
        if (z == this.n0.isVideoEnabled()) {
            return;
        }
        this.logger.log("OKRTCCall", "onLocalMediaStreamChanged, media settings video enabled state (" + this.n0.isVideoEnabled() + ") != camera video enabled state (" + z + "). Let us update media settings");
        setVideoEnabled(z);
    }

    public void updateDisplayLayout(List list) {
        this.logger.log("OKRTCCall", "updateDisplayLayout " + list);
        if (a()) {
            this.g0.updateDisplayLayout(list);
            this.r0.updateDisplayLayout(list);
            ((ScreenshareFirstFrameStat) this.N0.getValue()).onDisplayLayouts(list);
        }
    }

    public void updateParticipantInfo(CallParticipant.ParticipantId participantId) {
        this.c0.addOrUpdate(new ParticipantAddOrUpdateParams.Builder(participantId).build(), SessionRoomId.MainCall.INSTANCE);
    }

    public void updateTalkingParticipants(List list) {
        this.c0.setTalkingParticipants(list);
    }

    public final void w() {
        SignalingMediaSettings signalingMediaSettingsCreate = this.E0.create(this.n0);
        this.D0.setActualSettings(signalingMediaSettingsCreate);
        this.k.send(SignalingProtocol.createAcceptCallCommand(signalingMediaSettingsCreate), new Signaling.Listener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda28
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject) {
                this.f$0.g(jSONObject);
            }
        });
    }

    public final void x() {
        this.logger.log("OKRTCCall", "sendMediaSettingsChange");
        this.D0.send(this.E0.create(this.n0));
    }

    public static /* synthetic */ SignalingNotificationLogger a(RTCLog rTCLog, RTCLogConfiguration rTCLogConfiguration) {
        return new SignalingNotificationLogger(rTCLog, rTCLogConfiguration);
    }

    public final /* synthetic */ void c(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
        this.W.exclude(this.c0.remove(participantId));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:320:0x064f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(org.json.JSONObject r25) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 3612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.Call.e(org.json.JSONObject):void");
    }

    public final /* synthetic */ void f(JSONObject jSONObject) {
        ((SignalingNotificationLogger) this.A0.getValue()).log(jSONObject);
    }

    public final void g(JSONObject jSONObject) {
        this.logger.log("OKRTCCall", "onAcceptedCommandSent");
        if (!this.H.isFired()) {
            this.H.fire();
        }
        a(this.g0);
        if (!this.y) {
            this.mainLoopHandler.postDelayed(this.x, this.params.getTimeouts().getTimeoutIceReconnectMillis());
            this.g0.maybeStartConnectivityControl();
        }
        b(CallEvents.CALL_ACCEPTED, (Object) null);
    }

    public final void h(final JSONObject jSONObject) {
        this.d.execute(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda43
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(jSONObject);
            }
        });
    }

    public final /* synthetic */ Unit a(AnimojiDataSupplierInterface animojiDataSupplierInterface) {
        b(animojiDataSupplierInterface);
        return Unit.INSTANCE;
    }

    public final void c(JSONObject jSONObject) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.opt("sdk") != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sdk");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optString(Tracker.InviteAnalyticsConstants.PARAM_TYPE).equals("bad-net") && this.K) {
                    this.J.notifyRemoteBadNed(jSONObjectOptJSONObject2);
                    return;
                }
                return;
            }
            final CallParticipant.ParticipantId participantIdExtractParticipantIdFromAny = SignalingProtocol.extractParticipantIdFromAny(jSONObject);
            this.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda44
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(participantIdExtractParticipantIdFromAny, jSONObjectOptJSONObject);
                }
            });
        }
    }

    public final /* synthetic */ void b(MutableMediaSettings mutableMediaSettings) {
        this.G0.getActiveEncodersStats().onVideoEnabled(mutableMediaSettings.isVideoEnabled());
    }

    public final /* synthetic */ ScreenshareFirstFrameStat a(TimeProvider timeProvider) {
        return new ScreenshareFirstFrameStat(this.G0.getCallEventualStatSender(), timeProvider);
    }

    public final void b() {
        NetworkMonitor.init(this.l);
        CallStatisticsLogger callStatisticsLogger = this.G0;
        Objects.requireNonNull(callStatisticsLogger);
        this.g = new Call$$ExternalSyntheticLambda23(callStatisticsLogger);
        addTopologyChangedListener(this.G0);
        this.G0.getActiveEncodersStats().onCallStarted();
        this.logger.log("OKRTCCall", "Call<init> caller = " + this.r + " " + Build.MANUFACTURER + " " + Build.MODEL + " " + Build.DEVICE);
        logStatAppEvent("rtc.init.sw.codec.false");
        StringBuilder sb = new StringBuilder("rtc.abi.");
        sb.append(Build.CPU_ABI);
        logStatAppEvent(sb.toString());
        this.V0.logCodecs();
        this.logger.log("OKRTCCall", MiscHelper.identity2(this.rootEglBase) + " was created");
        logStat(StatKeys.callDevices, this.numberOfCameras + "_1");
        this.Y.addEventListener(this);
        SharedLocalMediaStreamSource sharedLocalMediaStreamSource = this.Y;
        k kVar = new k(this);
        sharedLocalMediaStreamSource.w = kVar;
        if (sharedLocalMediaStreamSource.o != null) {
            sharedLocalMediaStreamSource.o.x = kVar;
        }
        this.n0.addEventListener(new MutableMediaSettings.EventListener() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda45
            @Override // ru.ok.android.webrtc.MutableMediaSettings.EventListener
            public final void onMediaSettingsChanged(MutableMediaSettings mutableMediaSettings) {
                this.f$0.a(mutableMediaSettings);
            }
        });
        MutableMediaSettings mutableMediaSettings = this.n0;
        CallParticipants callParticipants = this.c0;
        Objects.requireNonNull(callParticipants);
        mutableMediaSettings.addEventListener(new CurrentParticipantMediaChangedReporter(new Call$$ExternalSyntheticLambda7(callParticipants)));
        AndroidVideoDecoder.errorCallback = new Call$$ExternalSyntheticLambda8(this);
        NetworkMonitor.getInstance().addObserver(this);
        this.s0.addOnReadyCallback(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda46
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m();
            }
        });
        OwnTalkingReporter ownTalkingReporter = this.T0;
        CallParticipants callParticipants2 = this.c0;
        Objects.requireNonNull(callParticipants2);
        ownTalkingReporter.setListener(new Call$$ExternalSyntheticLambda19(callParticipants2));
        OwnTalkingReporter ownTalkingReporter2 = this.T0;
        Objects.requireNonNull(ownTalkingReporter2);
        registerAudioSampleCallback(new VoiceAudioLevelListener(new Call$$ExternalSyntheticLambda20(ownTalkingReporter2)), 200L);
    }

    public final /* synthetic */ void a(MutableMediaSettings mutableMediaSettings) {
        this.G0.getActiveEncodersStats().onVideoEnabled(mutableMediaSettings.isVideoEnabled());
    }

    public final CallSessionRoomsManager a(RTCLog rTCLog, CallParticipants callParticipants, CallSessionRooms callSessionRooms, CallMediaOptionsDelegate callMediaOptionsDelegate, CallListenersImpl callListenersImpl, SignalingParsers signalingParsers) {
        return new CallSessionRoomsManager(rTCLog, callParticipants, callSessionRooms, callMediaOptionsDelegate, callListenersImpl, new GetParticipantListChunkCommand(signalingParsers.participantListChunkParser, new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.e();
            }
        }), new GetRoomsCommand(signalingParsers.sessionRoomsParser, new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.f();
            }
        }), this.t0);
    }

    public final CallSessionRoomsManager a(CallSessionRoomsManagerFactory callSessionRoomsManagerFactory) {
        return callSessionRoomsManagerFactory.createCallSessionRoomsManager(new GetParticipantListChunkCommand(this.H0.participantListChunkParser, new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.g();
            }
        }), new GetRoomsCommand(this.H0.sessionRoomsParser, new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.h();
            }
        }));
    }

    public final SignalingNotificationHandlers a(RTCLog rTCLog, CallSessionRoomsManager callSessionRoomsManager, CallParticipants callParticipants, SignalingParsers signalingParsers) {
        return new SignalingNotificationHandlers(callSessionRoomsManager, callParticipants, signalingParsers, new Call$$ExternalSyntheticLambda6(this), this.K0, rTCLog, this.params);
    }

    public final StatListenerManager a(WebRTCToInternalStatsMapper webRTCToInternalStatsMapper) {
        return new StatListenerManager(this.logger, webRTCToInternalStatsMapper, new Function1() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.a((StatsObserver) obj);
            }
        }, new Function1() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.a((StatsCallback) obj);
            }
        }, new Call$$ExternalSyntheticLambda33(this), this.t0);
    }

    public final /* synthetic */ Unit a(StatsObserver statsObserver) {
        this.g0.getStats(statsObserver);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Unit a(StatsCallback statsCallback) {
        this.g0.requestStats(statsCallback);
        return Unit.INSTANCE;
    }

    public final StatListenerManager a(StatListenerManagerFactory statListenerManagerFactory) {
        return statListenerManagerFactory.createStatListenerManager(new Function1() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.b((StatsObserver) obj);
            }
        }, new Function1() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.b((StatsCallback) obj);
            }
        }, new Call$$ExternalSyntheticLambda33(this));
    }

    public void hangup(HangupReason hangupReason) {
        a(hangupReason, false);
    }

    public final boolean a() {
        if (!this.q) {
            return true;
        }
        this.logger.log("OKRTCCall", "Call is already destroyed, reason=" + this.n);
        return false;
    }

    public final /* synthetic */ Unit b(StatsObserver statsObserver) {
        this.g0.getStats(statsObserver);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ void a(Consumer consumer, Runnable runnable, JSONObject jSONObject) {
        CallWaitingRoomParticipantsPage callWaitingRoomParticipantsPage = this.B0.parse(jSONObject);
        if (callWaitingRoomParticipantsPage != null) {
            consumer.accept(callWaitingRoomParticipantsPage);
        } else {
            runnable.run();
        }
    }

    public final /* synthetic */ Unit b(StatsCallback statsCallback) {
        this.g0.requestStats(statsCallback);
        return Unit.INSTANCE;
    }

    public final void a(String str, HangupInfo hangupInfo, HangupReason hangupReason, String str2) {
        SubDomain subDomain;
        if (this.m.isCallEndedReasonFixEnabled()) {
            this.callEndInfoHolder.setReason(HangupReasonMapper.getCallEndReason(hangupReason));
        }
        if (this.m.isNewSignalingErrorsStatEnabled()) {
            CallTerminatingException.Builder builder = new CallTerminatingException.Builder(Domain.SERVER, str2);
            TransportType transportType = this.k.transportType;
            if (transportType instanceof TransportType.WS) {
                subDomain = SubDomain.WS;
            } else {
                subDomain = transportType instanceof TransportType.WT ? SubDomain.WT : null;
            }
            if (subDomain != null) {
                builder.setSubDomain(subDomain);
            }
            this.callFinishReason = builder.build();
        }
        b(CallEvents.PARTICIPANT_HANGUP, hangupInfo);
        Signaling signaling = this.k;
        if (signaling != null) {
            signaling.dispose();
        }
        destroy("conversation_ended." + str, hangupReason);
    }

    public final void b(boolean z) {
        if (a()) {
            if (z) {
                this.a0.update();
            }
            if (this.z0.handleMediaOptionsForSetVideo(z)) {
                if (z && this.n0.isAnimojiEnabled()) {
                    this.r0.setEnabled(false, false);
                }
                this.logger.log("OKRTCCall", "Update my settings with video enabled=" + z);
                this.n0.enableVideo(z);
                b(CallEvents.LOCAL_MEDIA_SETTINGS_CHANGED, (Object) null);
            }
        }
    }

    public final CallTopology b(Topology topology, boolean z) {
        CallTopology callTopologyBuild;
        MediaAdaptationController mediaAdaptationController = null;
        if (topology == Topology.DIRECT) {
            DirectCallTopology.Builder timeProvider = new DirectCallTopology.Builder().setContext(this.l).setCallParticipants(this.c0).setMediaSettings(this.n0).setSignaling(this.k).setNotificationsListener(this.i).setRtcStatistics(this.I).setRtcLogger(this.logger).setFirstDataStat(this.O0).setCallParams(this.params).setSharedPeerConnectionFactory(this.X).setExecuterService(this.c).setEglBase(this.rootEglBase).setVideoRendererSource(this.delayedVideoRendererSource).setLocalMediaStreamSource(this.Y).setForceRelayPolicy(this.h.getForceRelayPolicy()).setMappingProcessor(this.q0).setAnimojiCore(this.r0).setCallListenersCollection(this.K0).setTimeProvider(this.t0);
            if (this.params.getMediaAdaptation() != null && this.params.getMediaAdaptation().getP2pCallSettings() != null && this.params.getMediaAdaptation().getP2pCallSettings().isEnabled()) {
                if (this.R0 == null) {
                    StatListenerManager statListenerManager = this.F0;
                    RTCLog rTCLog = this.logger;
                    this.params.getBadNetworkIndicatorConfig().getCalcNetworkStatusConfig();
                    this.R0 = new StatBasedNetworkStateProvider(statListenerManager, rTCLog, false);
                }
                mediaAdaptationController = new MediaAdaptationController(this.R0, this.params.getMediaAdaptation().getP2pCallSettings().getConfig(), this.t0, this.logger);
            }
            callTopologyBuild = timeProvider.setMediaAdaptationController(mediaAdaptationController).setEventListener(this).setTopologyUpgradeStatEventListener(this).setPeerConnectionEventListener(this.P).build();
            callTopologyBuild.setUseP2PRelay(this.W0);
        } else if (topology == Topology.SERVER) {
            ServerCallTopology.Builder skipRequestReallocEnabled = new ServerCallTopology.Builder().setContext(this.l).setCallParticipants(this.c0).setMediaSettings(this.n0).setSignaling(this.k).addCommandsListener(new RtcCommandExecutorLogger("RtcCommands", this.logger)).addNotificationsListener(this.i).addNotificationsListener(new RtcNotificationReceiverLogger("RtcNotifications", this.logger)).setRtcStatistics(this.I).setFirstDataStat(this.O0).setRtcLogger(this.logger).setCallParams(this.params).setCodecListEstimator((CodecListEstimator) this.S.getValue()).setSharedPeerConnectionFactory(this.X).setExecuterService(this.c).setEglBase(this.rootEglBase).setVideoRendererSource(this.delayedVideoRendererSource).setLocalMediaStreamSource(this.Y).setPreferencesHelper(this.b0).setRestart(z).setMappingProcessor(this.q0).setAnimojiCore(this.r0).setCallListenersCollection(this.K0).setScreenshareFirstFrameStat((ScreenshareFirstFrameStat) this.N0.getValue()).addAsrPackageListener(this.j).setSkipRequestReallocEnabled(this.m.getSkipRequestReallocEnabled());
            if (this.params.getMediaAdaptation() != null && this.params.getMediaAdaptation().getGroupCallSettings() != null && this.params.getMediaAdaptation().getGroupCallSettings().isEnabled()) {
                if (this.R0 == null) {
                    StatListenerManager statListenerManager2 = this.F0;
                    RTCLog rTCLog2 = this.logger;
                    this.params.getBadNetworkIndicatorConfig().getCalcNetworkStatusConfig();
                    this.R0 = new StatBasedNetworkStateProvider(statListenerManager2, rTCLog2, false);
                }
                mediaAdaptationController = new MediaAdaptationController(this.R0, this.params.getMediaAdaptation().getGroupCallSettings().getConfig(), this.t0, this.logger);
            }
            callTopologyBuild = skipRequestReallocEnabled.setMediaAdaptationController(mediaAdaptationController).setSuspendBelowMinBitrate(Boolean.valueOf(this.params.getServerTopologySuspendBelowMinBitrate())).setTimeProvider(this.t0).setScreenCapturePermissionProvider(this.u0).setEventListener(this).setPeerConnectionEventListener(this.P).build();
        } else {
            throw new IllegalArgumentException("Unsupported topology: " + topology);
        }
        this.h0.setTopology(new Function0() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.i();
            }
        });
        callTopologyBuild.setIceServers(this.z);
        return callTopologyBuild;
    }

    public final void a(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, StatsObserver.MediaTrackMapping[] mediaTrackMappingArr, Map map, Topology topology) {
        MediaStat mediaStat;
        this.k0 = statsReportArr;
        boolean z = !this.L;
        this.W.handle(statsReportArr2, mediaTrackMappingArr);
        this.W.updateConnectivity(this.c0, z, topology.equals(Topology.SERVER), this.x0, this.h.isSessionStateEnabled());
        this.W.handleScreenshareRecv(this.c0, map);
        Long timeSinceBytesReceivedMs = this.W.getTimeSinceBytesReceivedMs(isAudioMixEnabled());
        if (timeSinceBytesReceivedMs != null) {
            this.K0.getStatsListenerProxy().onMediaDataReceived(timeSinceBytesReceivedMs.longValue());
        }
        if (!this.K || (mediaStat = this.W.getMediaStat(this.c0.getCurrentUserParticipant())) == null) {
            return;
        }
        RTCStat rTCStatFrom = RTCStat.from(statsReportArr, this.logger);
        CandidatePair candidatePairFirstActiveConnection = rTCStatFrom.firstActiveConnection();
        this.J.notifyLocalMediaStat(mediaStat, candidatePairFirstActiveConnection != null ? candidatePairFirstActiveConnection.transport.equals("tcp") : false, rTCStatFrom.timestamp);
    }

    public final void a(HangupReason hangupReason, boolean z) {
        this.logger.log("OKRTCCall", "hangup, " + MiscHelper.identity2(hangupReason) + ", unknown");
        MiscHelper.throwIfNotMainThread();
        logStat(StatKeys.callHangup, hangupReason.toString());
        if (z && isWaitingRoomEnabled() && this.k != null) {
            this.callEndInfoHolder.setReason(ConversationEndReason.EndedForAll.INSTANCE);
            this.M = true;
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("reason", hangupReason.toString());
                Signaling signaling = this.k;
                if (signaling == null) {
                    this.X0.hangupConversation(hangupReason);
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("command", "hangup");
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObject.get(next));
                        }
                        signaling.sendLastCommand(jSONObject2);
                        this.M = false;
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            } catch (JSONException e2) {
                throw new RuntimeException(e2);
            }
        }
        destroy("hangup." + hangupReason + ".unknown", hangupReason);
    }

    public final void a(Topology topology, boolean z) {
        Topology identity = this.g0.getIdentity();
        this.Q0.removeEventListener(this.g0);
        CallTopology callTopology = this.i0;
        if (callTopology != null) {
            callTopology.release();
            this.i0 = null;
        }
        if (this.g0.is(topology)) {
            this.g0.release();
        } else {
            this.i0 = this.g0;
        }
        CallTopology callTopologyB = b(topology, z);
        this.g0 = callTopologyB;
        this.Q0.setSourceProvider(callTopologyB.getNetworkConditionProvider());
        this.Q0.addEventListener(this.g0);
        boolean z2 = identity == Topology.DIRECT;
        boolean z3 = topology == Topology.SERVER;
        if (z2 && z3) {
            b(CallEvents.MIGRATED_TO_SERVER_TOPOLOGY_FROM_DIRECT, (Object) null);
        }
        Topology identity2 = this.g0.getIdentity();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((TopologyChangedListener) it.next()).onTopologyUpdated(identity, identity2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0279 A[PHI: r2
      0x0279: PHI (r2v33 boolean) = (r2v32 boolean), (r2v36 boolean) binds: [B:83:0x0259, B:212:0x0279] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(org.json.JSONObject r30, boolean r31, boolean r32) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.Call.a(org.json.JSONObject, boolean, boolean):void");
    }

    public final void b(JSONObject jSONObject) {
        try {
            if (jSONObject.has("rooms")) {
                this.I0.getSessionRoomNotificationHandler().onConnectionRooms(jSONObject.getJSONObject("rooms"));
            }
        } catch (JSONException e) {
            this.logger.logException("OKRTCCall", "Can't parse rooms from connection", e);
        }
    }

    public final Unit b(final CallEvents callEvents, final Object obj) {
        this.logger.log("OKRTCCall", "dispatch [ " + callEvents + " ]");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ArrayList arrayList = this.A;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                try {
                    ((EventListener) obj2).onEvent(this, callEvents, obj);
                } catch (Throwable th) {
                    this.logger.logException("OKRTCCall", "Error on dispatch event " + callEvents, th);
                }
            }
        } else {
            this.mainLoopHandler.post(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda30
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(callEvents, obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final void b(final AnimojiDataSupplierInterface animojiDataSupplierInterface) {
        final SharedPeerConnectionFactory sharedPeerConnectionFactory = this.X;
        if (sharedPeerConnectionFactory == null) {
            return;
        }
        this.c.execute(new Runnable() { // from class: ru.ok.android.webrtc.Call$$ExternalSyntheticLambda41
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(animojiDataSupplierInterface, sharedPeerConnectionFactory);
            }
        });
    }

    public final void a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("features");
        this.I0.getCallFeatureNotificationHandler().onFeatureSetChanged(jSONObject);
        this.I0.getCallFeatureNotificationHandler().onFeaturesPerRoleChanged(jSONObject);
        boolean z = false;
        if (jSONArrayOptJSONArray != null) {
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    break;
                }
                if ("ADD_PARTICIPANT".equalsIgnoreCase(jSONArrayOptJSONArray.optString(i))) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.logger.log("OKRTCCall", "setFeatureAddParticipantEnabled, " + MiscHelper.toYesNo(Boolean.valueOf(z)));
        if (this.m0 != z) {
            this.m0 = z;
        }
    }

    public final /* synthetic */ void a(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
        CustomDataListener customDataListener = this.l0;
        if (customDataListener != null) {
            customDataListener.onCustomData(participantId, jSONObject);
        }
    }

    public final void a(CallTopology callTopology) {
        this.logger.log("OKRTCCall", "maybeSetTopologyState, " + callTopology + ", state=" + CallTopology.getStateAsString(1));
        if (!this.Q) {
            this.logger.log("OKRTCCall", "cant set " + callTopology + " to active state, conversation is not ready yet");
            return;
        }
        if (!this.r) {
            if (!this.f0) {
                this.logger.log("OKRTCCall", "cant set " + callTopology + " to active state, conversation is not started yet");
                return;
            }
            if (!this.p0) {
                this.logger.log("OKRTCCall", "cant set " + callTopology + " to active state, user is not accepted call yet");
                return;
            }
        }
        callTopology.setIceServers(this.z);
        callTopology.permitIceApply(true);
        callTopology.setState(1);
        getCurrentUserMediaSettings().redeliverActiveSettings();
    }

    public final void a(Option option) {
        CallOptionChangedListenerProxy callOptionChangedListenerProxy = this.K0.getCallOptionChangedListenerProxy();
        switch (d.a[option.ordinal()]) {
            case 1:
                callOptionChangedListenerProxy.onAnonJoinForbiddenChanged();
                break;
            case 2:
                callOptionChangedListenerProxy.onRecurringChanged();
                break;
            case 3:
                callOptionChangedListenerProxy.onFeedbackEnabledChanged();
                break;
            case 4:
                callOptionChangedListenerProxy.onAsrOnlineAvailableChanged();
                break;
            case 5:
                callOptionChangedListenerProxy.onWaitingHallEnabledChanged();
            case 6:
                callOptionChangedListenerProxy.onWaitForAdminChanged();
            case 7:
                callOptionChangedListenerProxy.onAdminInCallChanged();
                break;
        }
    }

    public final void a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i = 0;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String string = jSONArray.getString(i2);
            try {
                arrayList.add(Option.valueOf(string));
            } catch (IllegalArgumentException unused) {
                this.logger.log("OKRTCCall", "got unknown conversation option '" + string + "'");
            }
        }
        ArrayList arrayList2 = new ArrayList(this.p);
        arrayList2.removeAll(arrayList);
        ArrayList arrayList3 = new ArrayList(arrayList);
        arrayList3.removeAll(this.p);
        this.p.clear();
        this.p.addAll(arrayList);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            a((Option) obj);
        }
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            a((Option) obj2);
        }
    }

    public final void a(CallEvents callEvents, Object obj) {
        ArrayList arrayList = this.A;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            try {
                ((EventListener) obj2).onEvent(this, callEvents, obj);
            } catch (Throwable th) {
                this.logger.logException("OKRTCCall", "Error on dispatch event " + callEvents, th);
            }
        }
    }

    public final /* synthetic */ void a(boolean z) {
        if (this.q) {
            return;
        }
        Iterator it = this.d0.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    public final /* synthetic */ void a(SharedPeerConnectionFactory sharedPeerConnectionFactory, KeywordSpotterParams keywordSpotterParams) {
        PeerConnectionFactory factory = sharedPeerConnectionFactory.getFactory();
        if (factory == null) {
            return;
        }
        try {
            factory.setKeywordSpotterParams(keywordSpotterParams.isEnabled(), keywordSpotterParams.getFilePath(), keywordSpotterParams.getConsumer());
        } catch (Throwable th) {
            this.logger.reportException("OKRTCCall", "Error setting wordspotter params", new IllegalStateException("Keyword spotter error", th));
        }
    }

    public final /* synthetic */ void a(AnimojiDataSupplierInterface animojiDataSupplierInterface, SharedPeerConnectionFactory sharedPeerConnectionFactory) {
        try {
            sharedPeerConnectionFactory.getFactory().setTFLiteLibraryPath(animojiDataSupplierInterface.getLibPath());
        } catch (IllegalStateException e) {
            this.logger.reportException("OKRTCCall", "Error loading TFLite", e);
        }
    }

    public final void a(Exception exc, String str) {
        this.logger.logException("OKRTCCall", str, new IllegalStateException(str, exc));
    }

    public Call(Context context, TimeProvider timeProvider, CallListenersImpl callListenersImpl, CallSessionRooms callSessionRooms, CallParticipants callParticipants, CallParams callParams, Lazy lazy, boolean z, boolean z2, MutableMediaSettings mutableMediaSettings, MediaModifiers mediaModifiers, ConversationIdProvider conversationIdProvider, RTCStatistics rTCStatistics, RTCLog rTCLog, PreferencesHelper preferencesHelper, boolean z3, MappingProcessor mappingProcessor, CallWaitingRoomParticipantsParser callWaitingRoomParticipantsParser, BadConnectionProcessor badConnectionProcessor, CodeBlockDurationLogger codeBlockDurationLogger, StatListenerManagerFactory statListenerManagerFactory, CallStatisticsLogger callStatisticsLogger, DummyCallTopology dummyCallTopology, TopologyProvider topologyProvider, StatsReportHandler statsReportHandler, CallCodecLogger callCodecLogger, EglBase eglBase, CallOpenGLRenderer callOpenGLRenderer, ExecutorService executorService, ExecutorService executorService2, Condition condition, Condition condition2, DelegatingNetworkConditionProvider delegatingNetworkConditionProvider, SharedPeerConnectionFactory sharedPeerConnectionFactory, LocalMediaPermissionProvider localMediaPermissionProvider, SimpleVideoCaptureFactory simpleVideoCaptureFactory, SharedLocalMediaStreamSource.Builder builder, boolean z4, Lazy lazy2, SignalingMediaSettingsCreator signalingMediaSettingsCreator, AnimojiCoreFactory animojiCoreFactory, AnimojiDataSupplierInterface animojiDataSupplierInterface, CallMediaOptionsDelegate callMediaOptionsDelegate, SignalingParsers signalingParsers, CallSessionRoomsManagerFactory callSessionRoomsManagerFactory, SignalingNotificationHandlersFactory signalingNotificationHandlersFactory, RtcNotificationHandlers rtcNotificationHandlers, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, FirstDataStat firstDataStat, FirstDataStatCallParticipantsListener firstDataStatCallParticipantsListener, ScreenCapturePermissionProvider screenCapturePermissionProvider, OwnTalkingReporter ownTalkingReporter, CallEndInfoHolder callEndInfoHolder, int i, CallFlags callFlags, CallApiService callApiService) {
        this.l = context;
        this.t0 = timeProvider;
        this.K0 = callListenersImpl;
        this.L0 = callSessionRooms;
        this.c0 = callParticipants;
        this.params = callParams;
        this.m = callParams.getExperiments();
        this.S = lazy;
        this.r = z;
        this.s = z2;
        this.n0 = mutableMediaSettings;
        this.o0 = mediaModifiers;
        this.t = conversationIdProvider;
        this.initialVideoEnabled = callFlags.getInitialVideoEnabled();
        this.I = rTCStatistics;
        this.logger = rTCLog;
        this.b0 = preferencesHelper;
        this.P0 = z3;
        this.q0 = mappingProcessor;
        this.B0 = callWaitingRoomParticipantsParser;
        this.J = badConnectionProcessor;
        this.C0 = codeBlockDurationLogger;
        this.F0 = a(statListenerManagerFactory);
        this.G0 = callStatisticsLogger;
        this.g0 = dummyCallTopology;
        this.h0 = topologyProvider;
        this.W = statsReportHandler;
        this.V0 = callCodecLogger;
        this.rootEglBase = eglBase;
        this.displayRenderer = callOpenGLRenderer;
        this.c = executorService;
        this.d = executorService2;
        this.G = condition;
        this.H = condition2;
        this.Q0 = delegatingNetworkConditionProvider;
        this.X = sharedPeerConnectionFactory;
        this.a0 = localMediaPermissionProvider;
        this.Z = simpleVideoCaptureFactory;
        this.Y = builder.setScreenCaptureStateListener(new b(this)).build();
        this.K = z4;
        this.A0 = lazy2;
        this.D0 = new ThrottledMediaSettingsSender(new DiffMediaSettingsSender(new m(this), new l(this), rTCLog, callParams));
        this.E0 = signalingMediaSettingsCreator;
        this.r0 = animojiCoreFactory.createAnimojiCore(this);
        this.s0 = animojiDataSupplierInterface;
        this.z0 = callMediaOptionsDelegate;
        callMediaOptionsDelegate.setSendEventCallback(new Call$$ExternalSyntheticLambda6(this));
        this.H0 = signalingParsers;
        CallSessionRoomsManager callSessionRoomsManagerA = a(callSessionRoomsManagerFactory);
        this.M0 = callSessionRoomsManagerA;
        this.I0 = signalingNotificationHandlersFactory.create(callSessionRoomsManagerA, new Call$$ExternalSyntheticLambda6(this));
        this.J0 = rtcNotificationHandlers;
        this.recordManager = lazy3;
        this.asrRecordManager = lazy4;
        this.asrOnlineManager = lazy5;
        this.N0 = lazy6;
        this.O0 = firstDataStat;
        callListenersImpl.addParticipantsListener(firstDataStatCallParticipantsListener);
        this.S0 = new CallStereoRoom(this);
        this.u0 = screenCapturePermissionProvider;
        this.T0 = ownTalkingReporter;
        this.callEndInfoHolder = callEndInfoHolder;
        this.numberOfCameras = i;
        this.h = callFlags;
        this.X0 = callApiService;
        b();
    }
}
