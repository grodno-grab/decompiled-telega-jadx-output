package ru.ok.android.webrtc.di;

import android.content.Context;
import android.hardware.Camera;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import okcalls.a0;
import okcalls.b0;
import okcalls.c0;
import okcalls.d0;
import okcalls.e0;
import okcalls.f0;
import okcalls.h0;
import okcalls.i0;
import okcalls.j0;
import okcalls.k0;
import okcalls.l0;
import org.webrtc.EglBase;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.CallFlags;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.LocalMediaPermissionProvider;
import ru.ok.android.webrtc.LocalMediaStreamAdapter;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.OKCameraCapturer;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.SharedLocalMediaStreamSource;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.SimpleVideoCaptureFactory;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.api.CallApiService;
import ru.ok.android.webrtc.di.factory.AnimojiCoreFactory;
import ru.ok.android.webrtc.di.factory.CallSessionRoomsManagerFactory;
import ru.ok.android.webrtc.di.factory.SignalingNotificationHandlersFactory;
import ru.ok.android.webrtc.di.factory.StatListenerManagerFactory;
import ru.ok.android.webrtc.events.destroy.CallEndInfoHolder;
import ru.ok.android.webrtc.listeners.CallListenersImpl;
import ru.ok.android.webrtc.log.CallCodecLogger;
import ru.ok.android.webrtc.media_options.internal.CallMediaOptionsDelegate;
import ru.ok.android.webrtc.mediaadaptation.DelegatingNetworkConditionProvider;
import ru.ok.android.webrtc.mediamodifiers.MediaModifiers;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.talking.OwnTalkingReporter;
import ru.ok.android.webrtc.participant.waiting.CallWaitingRoomParticipantsParser;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.protocol.notifications.handlers.RtcNotificationHandlers;
import ru.ok.android.webrtc.rotation.RotationProvider;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.sessionroom.CallSessionRooms;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.media_settings.SignalingMediaSettingsCreator;
import ru.ok.android.webrtc.signaling.parser.SignalingParsers;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.StatsReportHandler;
import ru.ok.android.webrtc.stat.call.CallStatisticsLogger;
import ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper;
import ru.ok.android.webrtc.stat.screenshare.StatsTrackIdClassifier;
import ru.ok.android.webrtc.topology.DummyCallTopology;
import ru.ok.android.webrtc.utils.BadConnectionProcessor;
import ru.ok.android.webrtc.utils.CodeBlockDurationLogger;
import ru.ok.android.webrtc.utils.Condition;
import ru.ok.android.webrtc.utils.PreferencesHelper;
import ru.ok.android.webrtc.utils.TopologyProvider;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallModuleImpl {
    public final ExecutorService A;
    public final ExecutorService B;
    public final DelegatingNetworkConditionProvider C;
    public final SharedPeerConnectionFactory D;
    public final LocalMediaPermissionProvider E;
    public final SimpleVideoCaptureFactory F;
    public final CallMediaOptionsDelegate G;
    public final SignalingParsers H;
    public final FirstDataStatModuleImpl I;
    public final Context a;
    public final CallParams b;
    public final boolean c;
    public final boolean d;
    public final CallParticipant e;
    public final ConversationIdProvider f;
    public final RTCStatistics g;
    public final RTCLog h;
    public final RTCLogConfiguration i;
    public final OKCameraCapturer.Factory j;
    public final RotationProvider k;
    public final AnimojiDataSupplierInterface l;
    public final TimeProvider m;
    public final PreferencesHelper n;
    public final ScreenCapturePermissionProvider o;
    public final CallFlags p;
    public final CallApiService q;
    public final CallListenersImpl r;
    public final CallSessionRooms s;
    public final CallParticipants t;
    public final WebRTCToInternalStatsMapper u;
    public final MappingProcessor v;
    public final DummyCallTopology w;
    public final TopologyProvider x;
    public final CallStatisticsLoggerModuleImpl y;
    public final EglBase z;

    public CallModuleImpl(Context applicationContext, CallParams params, boolean z, boolean z2, CallParticipant currentUserCallParticipant, ConversationIdProvider cidProvider, RTCStatistics stat, RTCLog logger, RTCLogConfiguration logConfiguration, OKCameraCapturer.Factory okCameraCapturerFactory, RotationProvider rotationProvider, AnimojiDataSupplierInterface animojiRenderProvider, TimeProvider timeProvider, CallAnalyticsSender callAnalyticsSender, PreferencesHelper preferencesHelper, ScreenCapturePermissionProvider screenCapturePermissionProvider, CallFlags callFlags, CallApiService callApiService) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(currentUserCallParticipant, "currentUserCallParticipant");
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        Intrinsics.checkNotNullParameter(stat, "stat");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(logConfiguration, "logConfiguration");
        Intrinsics.checkNotNullParameter(okCameraCapturerFactory, "okCameraCapturerFactory");
        Intrinsics.checkNotNullParameter(animojiRenderProvider, "animojiRenderProvider");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(callAnalyticsSender, "callAnalyticsSender");
        Intrinsics.checkNotNullParameter(callFlags, "callFlags");
        Intrinsics.checkNotNullParameter(callApiService, "callApiService");
        this.a = applicationContext;
        this.b = params;
        this.c = z;
        this.d = z2;
        this.e = currentUserCallParticipant;
        this.f = cidProvider;
        this.g = stat;
        this.h = logger;
        this.i = logConfiguration;
        this.j = okCameraCapturerFactory;
        this.k = rotationProvider;
        this.l = animojiRenderProvider;
        this.m = timeProvider;
        this.n = preferencesHelper;
        this.o = screenCapturePermissionProvider;
        this.p = callFlags;
        this.q = callApiService;
        CallListenersImpl callListenersImpl = new CallListenersImpl(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
        this.r = callListenersImpl;
        CallSessionRooms callSessionRooms = new CallSessionRooms(callListenersImpl);
        this.s = callSessionRooms;
        final CallParticipants callParticipants = new CallParticipants(currentUserCallParticipant, callListenersImpl, callSessionRooms, logger);
        this.t = callParticipants;
        WebRTCToInternalStatsMapper webRTCToInternalStatsMapper = new WebRTCToInternalStatsMapper(logger);
        this.u = webRTCToInternalStatsMapper;
        this.v = new MappingProcessor();
        this.w = new DummyCallTopology(callParticipants, params, logger, stat, callListenersImpl, timeProvider);
        TopologyProvider topologyProvider = new TopologyProvider(new l0(this));
        this.x = topologyProvider;
        CallAnalytics callAnalytics = new CallAnalytics(stat, callAnalyticsSender);
        Object systemService = applicationContext.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Object systemService2 = applicationContext.getSystemService("phone");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        CallStatisticsLoggerModuleImpl callStatisticsLoggerModuleImpl = new CallStatisticsLoggerModuleImpl(applicationContext, callAnalytics, timeProvider, connectivityManager, (TelephonyManager) systemService2, logger, topologyProvider, cidProvider, params);
        this.y = callStatisticsLoggerModuleImpl;
        EglBase eglBaseCreate = EglBase.create();
        Intrinsics.checkNotNullExpressionValue(eglBaseCreate, "create(...)");
        this.z = eglBaseCreate;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.A = executorServiceNewSingleThreadExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.B = executorServiceNewSingleThreadExecutor2;
        DelegatingNetworkConditionProvider delegatingNetworkConditionProvider = new DelegatingNetworkConditionProvider(logger);
        this.C = delegatingNetworkConditionProvider;
        this.D = new SharedPeerConnectionFactory(executorServiceNewSingleThreadExecutor, eglBaseCreate, logger, params, delegatingNetworkConditionProvider, callStatisticsLoggerModuleImpl.getCallEventualStatSender());
        LocalMediaPermissionProvider localMediaPermissionProvider = new LocalMediaPermissionProvider(applicationContext, logger);
        this.E = localMediaPermissionProvider;
        SimpleVideoCaptureFactory simpleVideoCaptureFactoryBuild = new SimpleVideoCaptureFactory.Builder(applicationContext).setAdditionalWhitelistedCodecPrefixes(params.getAdditionalWhitelistedCodecPrefixes()).setOkCameraCapturerFactory(okCameraCapturerFactory).setMediaPermissionsProvider(localMediaPermissionProvider).setUseCamera2Api(params.getExperiments().isCamera2ApiEnabled()).setRtcLog(logger).build();
        Intrinsics.checkNotNullExpressionValue(simpleVideoCaptureFactoryBuild, "build(...)");
        this.F = simpleVideoCaptureFactoryBuild;
        CallMediaOptionsDelegate callMediaOptionsDelegate = new CallMediaOptionsDelegate(callParticipants, logger, f0.a, new SessionRoomCommonParser(logger), new MutablePropertyReference0Impl(callParticipants) { // from class: okcalls.g0
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((CallParticipants) this.receiver).getActiveRoomId();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj) {
                ((CallParticipants) this.receiver).setActiveRoomId((SessionRoomId) obj);
            }
        }, localMediaPermissionProvider, params);
        this.G = callMediaOptionsDelegate;
        this.H = new SignalingParsers(logger, callParticipants.getCurrentUserParticipant(), callMediaOptionsDelegate);
        this.I = new FirstDataStatModuleImpl(callStatisticsLoggerModuleImpl.getCallEventualStatSender(), webRTCToInternalStatsMapper, timeProvider, z, z2, params.getExperiments().isDirectJoinEventEnabled(), new d0(this), topologyProvider, new e0(callParticipants), logger);
    }

    public final SharedLocalMediaStreamSource.Builder a() {
        return new SharedLocalMediaStreamSource.Builder().setSharedPeerConnectionFactory(this.D).setVideoCaptureFactory(this.F).setMaxCameraFrameDimension(Integer.valueOf(this.b.getExperiments().getMaxCameraFrameDimension())).setMediaSettings(this.e.mediaSettings).setContext(this.a).setRtcLog(this.h).setStartCameraCapturerOnDemand(this.b.getStartCameraCapturerOnDemand()).setEglContext(this.z.getEglBaseContext()).setParams(this.b).setScreenshareChecker(new LocalMediaStreamAdapter.OutOfBandScreenshareChecker() { // from class: ru.ok.android.webrtc.di.CallModuleImpl$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.LocalMediaStreamAdapter.OutOfBandScreenshareChecker
            public final boolean isScreenshareHandled() {
                return CallModuleImpl.a(this.f$0);
            }
        }).setMediaPermissionsProvider(this.E).setRotationProvider(this.k).setTimeProvider(this.m).setStatsTrackIdClassifierConsumer(new SharedLocalMediaStreamSource.StatsTrackIdClassifierConsumer() { // from class: ru.ok.android.webrtc.di.CallModuleImpl$$ExternalSyntheticLambda1
            @Override // ru.ok.android.webrtc.SharedLocalMediaStreamSource.StatsTrackIdClassifierConsumer
            public final void accept(StatsTrackIdClassifier statsTrackIdClassifier) {
                CallModuleImpl.a(this.f$0, statsTrackIdClassifier);
            }
        });
    }

    public Call getCall() {
        Context context = this.a;
        TimeProvider timeProvider = this.m;
        CallListenersImpl callListenersImpl = this.r;
        CallSessionRooms callSessionRooms = this.s;
        CallParticipants callParticipants = this.t;
        CallParams callParams = this.b;
        Lazy lazy = LazyKt.lazy(c0.a);
        boolean z = this.c;
        boolean z2 = this.d;
        MutableMediaSettings mutableMediaSettings = this.e.mediaSettings;
        MediaModifiers mediaModifiers = new MediaModifiers();
        ConversationIdProvider conversationIdProvider = this.f;
        RTCStatistics rTCStatistics = this.g;
        RTCLog rTCLog = this.h;
        PreferencesHelper preferencesHelper = this.n;
        boolean zIsDataChannelScreenshareSendEnabled = this.b.isDataChannelScreenshareSendEnabled();
        MappingProcessor mappingProcessor = this.v;
        CallWaitingRoomParticipantsParser callWaitingRoomParticipantsParser = new CallWaitingRoomParticipantsParser(this.h);
        this.b.getBadNetworkIndicatorConfig().getCalcNetworkStatusConfig();
        BadConnectionProcessor badConnectionProcessor = new BadConnectionProcessor(false, this.b.getBadNetworkIndicatorConfig().getSignalingConfig().getDcReportNetworkStatEnabled());
        CodeBlockDurationLogger codeBlockDurationLogger = new CodeBlockDurationLogger(this.h);
        StatListenerManagerFactory statListenerManagerFactory = new StatListenerManagerFactory(this.u, this.h, this.m);
        CallStatisticsLogger callStatisticsLogger = this.y.getCallStatisticsLogger();
        DummyCallTopology dummyCallTopology = this.w;
        TopologyProvider topologyProvider = this.x;
        StatsReportHandler statsReportHandler = new StatsReportHandler(this.b, this.h, this.g, this.t.getCurrentUserParticipant());
        CallCodecLogger callCodecLogger = new CallCodecLogger(this.h, this.g);
        EglBase eglBase = this.z;
        RTCLog rTCLog2 = this.h;
        EglBase.Context eglBaseContext = this.z.getEglBaseContext();
        Intrinsics.checkNotNullExpressionValue(eglBaseContext, "getEglBaseContext(...)");
        int[] CONFIG_PLAIN = EglBase.CONFIG_PLAIN;
        Intrinsics.checkNotNullExpressionValue(CONFIG_PLAIN, "CONFIG_PLAIN");
        CallOpenGLRenderer callOpenGLRenderer = new CallOpenGLRenderer(rTCLog2, eglBaseContext, CONFIG_PLAIN, null);
        ExecutorService executorService = this.A;
        ExecutorService executorService2 = this.B;
        Condition condition = new Condition("pc_created", this.h);
        Condition condition2 = new Condition("accepted", this.h);
        DelegatingNetworkConditionProvider delegatingNetworkConditionProvider = this.C;
        SharedPeerConnectionFactory sharedPeerConnectionFactory = this.D;
        LocalMediaPermissionProvider localMediaPermissionProvider = this.E;
        SimpleVideoCaptureFactory simpleVideoCaptureFactory = this.F;
        SharedLocalMediaStreamSource.Builder builderA = a();
        boolean enableLossRttBadConnectionHandling = this.b.getEnableLossRttBadConnectionHandling();
        Lazy lazy2 = LazyKt.lazy(new k0(this));
        SignalingMediaSettingsCreator signalingMediaSettingsCreator = new SignalingMediaSettingsCreator();
        AnimojiCoreFactory animojiCoreFactory = new AnimojiCoreFactory(this.D, this.h, this.v, this.l, this.e.mediaSettings, this.z);
        AnimojiDataSupplierInterface animojiDataSupplierInterface = this.l;
        CallMediaOptionsDelegate callMediaOptionsDelegate = this.G;
        return new Call(context, timeProvider, callListenersImpl, callSessionRooms, callParticipants, callParams, lazy, z, z2, mutableMediaSettings, mediaModifiers, conversationIdProvider, rTCStatistics, rTCLog, preferencesHelper, zIsDataChannelScreenshareSendEnabled, mappingProcessor, callWaitingRoomParticipantsParser, badConnectionProcessor, codeBlockDurationLogger, statListenerManagerFactory, callStatisticsLogger, dummyCallTopology, topologyProvider, statsReportHandler, callCodecLogger, eglBase, callOpenGLRenderer, executorService, executorService2, condition, condition2, delegatingNetworkConditionProvider, sharedPeerConnectionFactory, localMediaPermissionProvider, simpleVideoCaptureFactory, builderA, enableLossRttBadConnectionHandling, lazy2, signalingMediaSettingsCreator, animojiCoreFactory, animojiDataSupplierInterface, callMediaOptionsDelegate, this.H, new CallSessionRoomsManagerFactory(this.h, this.t, this.s, callMediaOptionsDelegate, this.r, this.m), new SignalingNotificationHandlersFactory(this.t, this.H, this.r, this.h, this.b), new RtcNotificationHandlers(this.r, this.h), LazyKt.lazy(new i0(this)), LazyKt.lazy(new b0(this)), LazyKt.lazy(new a0(this)), LazyKt.lazy(new j0(this)), this.I.getFirstDataStat(), this.I.getFirstDataStatCallParticipantsListener(), this.o, new OwnTalkingReporter(this.h, new h0(this)), new CallEndInfoHolder(this.h), Camera.getNumberOfCameras(), this.p, this.q);
    }

    public static final boolean a(CallModuleImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.b.isDataChannelScreenshareSendEnabled();
    }

    public static final void a(CallModuleImpl this$0, StatsTrackIdClassifier statsTrackIdClassifier) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.u.setStatsTrackIdClassifier(statsTrackIdClassifier);
    }
}
