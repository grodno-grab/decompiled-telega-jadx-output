package ru.ok.android.externcalls.sdk;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import j$.time.Clock;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import one.video.calls.sdk.experiments.ExperimentsManager;
import org.telegram.messenger.MediaDataController;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.debug.ApiRequestDebugger;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.sdk.ConversationFactoryInitParams;
import ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer;
import ru.ok.android.externcalls.sdk.analytics.internal.ConversationAnalyticsSenderImpl;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.ExecutionTimeInterceptor;
import ru.ok.android.externcalls.sdk.api.OkApiService;
import ru.ok.android.externcalls.sdk.api.log.LoggingApiRequestDebugger;
import ru.ok.android.externcalls.sdk.api.retry.RetryKt;
import ru.ok.android.externcalls.sdk.api.session.InMemorySessionStore;
import ru.ok.android.externcalls.sdk.capabilities.ClientCapabilities;
import ru.ok.android.externcalls.sdk.chat.ChatStateListener;
import ru.ok.android.externcalls.sdk.connection.MediaConnectionSettings;
import ru.ok.android.externcalls.sdk.factory.AnswerCallParams;
import ru.ok.android.externcalls.sdk.factory.JoinByLinkParams;
import ru.ok.android.externcalls.sdk.factory.StartCallParams;
import ru.ok.android.externcalls.sdk.factory.internal.RTCLogWrapper;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.mapping.IdsMapper;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;
import ru.ok.android.externcalls.sdk.log.ItemToLogConverter;
import ru.ok.android.externcalls.sdk.log.stat.ProductStatisticsManagerImpl;
import ru.ok.android.externcalls.sdk.log.stat.StatisticsManager;
import ru.ok.android.externcalls.sdk.rate.rtt.RttRateHintConfig;
import ru.ok.android.internal.tracer.TracerLiteFacade;
import ru.ok.android.internal.tracer.TracerRTCLog;
import ru.ok.android.sdk.api.OkApi;
import ru.ok.android.sdk.api.session.ApiSessionStore;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.HangupReason;
import ru.ok.android.webrtc.PeerConnectionClient;
import ru.ok.android.webrtc.PeerConnectionParameters;
import ru.ok.android.webrtc.PeerConnectionWebRtcParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptationConfig;
import ru.ok.android.webrtc.rotation.RotationProvider;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.utils.Consumer;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.utils.time.TimeProviderExtKt;

/* JADX INFO: loaded from: classes5.dex */
public class ConversationFactory {
    private List additionalWhitelistedCodecPrefixes;
    private final CallAnalyticsSender.Listener analyticsSenderListener;
    private AnimojiDataSupplierInterface animojiDataSupplier;
    private final OkApi api;
    private String appVersion;
    private String[] audioCodecs;
    private int audioLevelFrequencyMs;
    private BadNetworkIndicatorConfig badNetworkIndicatorConfig;
    private CallParams.Bitrates bitrates;
    private final CallAnalyticsSender callAnalyticsSender;
    private ChatStateListener chatStateListener;
    private ClientCapabilities clientCapabilities;
    private final String clientType;
    private final Context context;
    private final ConversationAnalyticsSenderImpl conversationAnalyticsSender;
    private boolean dataChannelScreenshareRecvEnabled;
    private boolean dataChannelScreenshareSendEnabled;
    private final ExtLogger defaultStat;
    private final CompositeDisposable disposable;
    private boolean dnsResolverEnabled;
    private String domainId;
    private boolean enableLossRttBadConnectionHandling;
    private ExecutionTimeInterceptor executionTimeInterceptor;
    private final CallParams.Experiments experiments;
    private final ExperimentsManager experimentsManager;
    private IdsMapper externalIdsMapper;
    private volatile WeakReference externalListener;
    private boolean fastRecoverEnabled;
    private boolean forceRelayPolicy;
    private MediaAdaptationConfig groupCallMediaAdaptationConfig;
    private boolean hotStart;
    private final IdMappingWrapper idMappingWrapper;
    private IdsMapper internalIdsMapper;
    private boolean isAsrOnlineEnabled;
    private boolean isAudienceModeEnabled;
    private boolean isConsumerUpdateEnabled;
    private boolean isDeviceAudioShareEnabled;
    private boolean isFastScreenCaptureEnabled;
    private boolean isMediaAdaptationFeatureEnabledForGroupCall;
    private boolean isMediaAdaptationFeatureEnabledForP2PCall;
    private boolean isSessionRoomsFeatureEnabled;
    private boolean isSignalingDefaultValuesFilteringEnabled;
    private boolean isWaitingRoomActivated;
    private boolean isWebRTCCodecFilteringEnabled;
    private Locale locale;
    private RTCLog log;
    private RTCLogConfiguration logConfiguration;
    private MediaConnectionSettings mediaConnectionSettings;
    private long mediaReceivingTimeoutMs;
    private boolean multipleDevicesEnabled;
    private OkApiService okApiService;
    private boolean onDemandTracksEnabled;
    private MediaAdaptationConfig p2pCallMediaAdaptationConfig;
    private final StatisticsManager prodStat;
    private RotationProvider rotationProvider;
    private RttRateHintConfig rttRateHintConfig;
    private ScreenCapturePermissionProvider screenCapturePermissionProvider;
    private boolean serverTopologySuspendBelowMinBitrate;
    private boolean showLocalVideoInOriginalQuality;
    private final TimeProvider timeProvider;
    private final TracerLiteFacade tracerLiteFacade;
    private String[] videoCodecs;
    private int videoTracksCount;
    private static final ExecutorService WEBRTC_EXECUTOR = Executors.newSingleThreadExecutor();
    private static volatile boolean initDone = false;
    private static boolean isOneLoggerDisabled = false;
    private static boolean isObsoleteStatisticsDisabled = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangup$22(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hangup$23(Throwable th) {
    }

    public ConversationFactory(OkApi okApi, Context context, String str) {
        this(okApi, context, str, null);
    }

    public ConversationFactory(OkApi okApi, Context context, String str, String str2) {
        ExtLogger.TimeProvider timeProvider;
        if (Build.VERSION.SDK_INT >= 26) {
            final Clock clockSystemUTC = Clock.systemUTC();
            Objects.requireNonNull(clockSystemUTC);
            timeProvider = new ExtLogger.TimeProvider() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda0
                @Override // ru.ok.android.externcalls.sdk.log.ExtLogger.TimeProvider
                public final long getCurrentTimeMillis() {
                    return clockSystemUTC.millis();
                }
            };
        } else {
            timeProvider = new ExtLogger.TimeProvider() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda1
                @Override // ru.ok.android.externcalls.sdk.log.ExtLogger.TimeProvider
                public final long getCurrentTimeMillis() {
                    return System.currentTimeMillis();
                }
            };
        }
        this(okApi, context, str, str2, timeProvider);
    }

    public ConversationFactory(OkApi okApi, Context context, String str, String str2, ExtLogger.TimeProvider timeProvider) {
        this.isWaitingRoomActivated = true;
        this.enableLossRttBadConnectionHandling = false;
        this.hotStart = false;
        this.log = RTCLog.NoOp.INSTANCE;
        this.logConfiguration = CallUtil.LOG_CONFIGURATION;
        this.forceRelayPolicy = false;
        this.audioLevelFrequencyMs = MediaDataController.MAX_LINKS_COUNT;
        this.additionalWhitelistedCodecPrefixes = Arrays.asList("OMX.MTK", "OMX.hisi");
        this.isConsumerUpdateEnabled = true;
        this.onDemandTracksEnabled = true;
        this.dataChannelScreenshareRecvEnabled = true;
        this.dataChannelScreenshareSendEnabled = true;
        this.videoTracksCount = 10;
        this.fastRecoverEnabled = true;
        this.mediaReceivingTimeoutMs = 10000L;
        this.isSignalingDefaultValuesFilteringEnabled = true;
        this.rotationProvider = RotationProvider.DISABLED;
        this.appVersion = "sdk-sdk-0.1.1";
        this.isWebRTCCodecFilteringEnabled = false;
        this.audioCodecs = null;
        this.videoCodecs = null;
        this.multipleDevicesEnabled = false;
        this.showLocalVideoInOriginalQuality = false;
        this.isSessionRoomsFeatureEnabled = true;
        this.isFastScreenCaptureEnabled = false;
        this.isDeviceAudioShareEnabled = false;
        this.isAsrOnlineEnabled = false;
        CallParams.Experiments experiments = new CallParams.Experiments();
        this.experiments = experiments;
        this.locale = null;
        this.animojiDataSupplier = AnimojiDataSupplierInterface.Disabled.INSTANCE;
        this.isMediaAdaptationFeatureEnabledForP2PCall = true;
        this.isMediaAdaptationFeatureEnabledForGroupCall = true;
        this.chatStateListener = ChatStateListener.EMPTY;
        this.serverTopologySuspendBelowMinBitrate = false;
        this.isAudienceModeEnabled = false;
        this.badNetworkIndicatorConfig = BadNetworkIndicatorConfig.DEFAULT;
        CallAnalyticsSender callAnalyticsSender = CallAnalyticsSender.INSTANCE;
        this.callAnalyticsSender = callAnalyticsSender;
        ConversationAnalyticsSenderImpl conversationAnalyticsSenderImpl = new ConversationAnalyticsSenderImpl();
        this.conversationAnalyticsSender = conversationAnalyticsSenderImpl;
        this.mediaConnectionSettings = new MediaConnectionSettings();
        this.rttRateHintConfig = new RttRateHintConfig();
        this.clientCapabilities = null;
        this.analyticsSenderListener = new CallAnalyticsSender.Listener() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory.1
            @Override // ru.ok.android.externcalls.analytics.CallAnalyticsSender.Listener
            public void onNewEvent(CallAnalyticsEvent callAnalyticsEvent) {
                WeakReference weakReference = ConversationFactory.this.externalListener;
                if (weakReference == null) {
                    return;
                }
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(weakReference.get());
            }
        };
        this.clientType = str;
        this.domainId = str2;
        this.executionTimeInterceptor = new ExecutionTimeInterceptor(null, TimeProviderExtKt.newInstance());
        OkApi okApiBuild = okApi.newBuilder().addOkApiInterceptor(this.executionTimeInterceptor).build();
        this.api = okApiBuild;
        this.context = context;
        this.disposable = new CompositeDisposable();
        TimeProvider timeProviderNewInstance = TimeProviderExtKt.newInstance();
        this.timeProvider = timeProviderNewInstance;
        RTCLogWrapper rTCLogWrapper = new RTCLogWrapper(new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$new$0();
            }
        });
        IdMappingWrapper idMappingWrapper = IdMappingWrapper.get(context, rTCLogWrapper);
        this.idMappingWrapper = idMappingWrapper;
        ItemToLogConverter itemToLogConverterCreate = ItemToLogConverter.create(context, !isOneLoggerDisabled, true ^ isObsoleteStatisticsDisabled, rTCLogWrapper);
        this.prodStat = new ProductStatisticsManagerImpl(timeProviderNewInstance, itemToLogConverterCreate);
        this.defaultStat = new ExtLogger(context, timeProvider, itemToLogConverterCreate);
        idMappingWrapper.scheduleReadCacheFromDisk();
        this.experimentsManager = new ExperimentsManager(experiments, context);
        this.additionalWhitelistedCodecPrefixes = Collections.emptyList();
        this.bitrates = CallUtil.createBitrates();
        this.okApiService = new OkApiService(okApiBuild.getRxApiClient());
        this.tracerLiteFacade = new TracerLiteFacade(context);
        new CallAnalyticsInitializer().init(callAnalyticsSender, conversationAnalyticsSenderImpl.getConfiguration(), okApiBuild, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$new$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RTCLog lambda$new$0() {
        return this.log;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RTCLog lambda$new$1() {
        return this.log;
    }

    public static synchronized void init(ConversationFactoryInitParams conversationFactoryInitParams) {
        if (initDone) {
            return;
        }
        ConversationFactoryInitParams.PeerConnection peerConnection = conversationFactoryInitParams.getPeerConnection();
        PeerConnectionClient.init(conversationFactoryInitParams.getContext(), new PeerConnectionParameters.Builder().setLogger(peerConnection.getLogger()).setWebRtcParams(new PeerConnectionWebRtcParams.Builder().setRttMultCapsMs(peerConnection.getRttMultCapMs()).setP2PREDEnabled(peerConnection.isREDEnabledP2P()).setServerREDEnabled(peerConnection.isREDEnabledServer()).setOpusDREDEnabledP2p(peerConnection.isOpusDREDEnabledP2p()).setOpusDREDEnabledServer(peerConnection.isOpusDREDEnabledServer()).setAudioPipelineOffOnMuteEnabled(peerConnection.isAudioPipelineOffOnMuteEnabled()).setBonusFieldTrials(peerConnection.getBonusFieldTrials()).setUdpMarker(peerConnection.getUdpMarker()).setTcpMarker(peerConnection.getTcpMarker()).setEarlyAudioPlayoutEnabled(peerConnection.isEarlyAudioPlayoutEnabled()).setEarlyAudioRecordingEnabled(peerConnection.isEarlyAudioRecordingEnabled()).setSharedSocketDisabledForICE(peerConnection.isSharedSocketDisabledForICE()).build()).build(), conversationFactoryInitParams.getPeerConnection().getLibraryLoader());
        initDone = true;
    }

    public static String generateConversationId() {
        return UUID.randomUUID().toString();
    }

    public Conversation call(Function1 function1) {
        final StartCallParams startCallParams = (StartCallParams) function1.invoke(new StartCallParams.Builder());
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(startCallParams.getShouldStartWithVideo()).setIsCaller(true).setPayload(startCallParams.getPayload()).setCid(generateConversationId()).setEventListener(startCallParams.getEventListener());
        startCallParams.getFrameInterceptor();
        ConversationBuilder waitForAdminEnabled = eventListener.setFrameInterceptor(null).setWatchTogetherEnabledForAll(startCallParams.isWatchTogetherEnabledForAll()).setCameraCapturerFactory(startCallParams.getCameraCapturerFactory()).setMyId(startCallParams.getMyId()).setOpponentId(startCallParams.getOpponentId()).setChatId(startCallParams.getChatId()).setFieldTrials(startCallParams.getFieldTrials()).setStartConversationDelegate(null).setWaitForAdminEnabled(startCallParams.isWaitingForAdminEnabled());
        if (startCallParams.getTokenProvider() != null) {
            waitForAdminEnabled.setApi(this.api.newBuilder().withWrappedConfigurationStorage(new ConversationFactory$$ExternalSyntheticLambda5()).setTokenProvider(startCallParams.getTokenProvider()).build());
        }
        if (startCallParams.getTokenInfoProvider() != null) {
            waitForAdminEnabled.setApi(this.api.newBuilder().withWrappedSessionStore(new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConversationFactory.lambda$call$2((ApiSessionStore) obj);
                }
            }).setTokenInfoProvider(startCallParams.getTokenInfoProvider()).build());
        }
        ConversationImpl conversationImplCreateConversation = waitForAdminEnabled.createConversation();
        conversationImplCreateConversation.prepare(null, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda7
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$call$3(startCallParams, (Conversation) obj);
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda8
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$call$4(startCallParams, (Throwable) obj);
            }
        });
        return conversationImplCreateConversation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ApiSessionStore lambda$call$2(ApiSessionStore apiSessionStore) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$call$3(StartCallParams startCallParams, Conversation conversation) {
        startCallParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$call$4(StartCallParams startCallParams, Throwable th) {
        startCallParams.getOnError().invoke(th);
    }

    public Conversation answer(Function1 function1) {
        final AnswerCallParams answerCallParams = (AnswerCallParams) function1.invoke(new AnswerCallParams.Builder());
        ConversationParams conversationParamsDecode = null;
        ConversationBuilder cameraCapturerFactory = getBaseBuilder().setHasVideo(answerCallParams.getShouldStartWithVideo()).setAnswerAsContact(answerCallParams.getAnswerAsContact()).setIsCaller(false).setIsAnswer(true).setPayload(null).setCid(answerCallParams.getConversationId()).setEventListener(answerCallParams.getEventListener()).setCameraCapturerFactory(answerCallParams.getCameraCapturerFactory());
        answerCallParams.getFrameInterceptor();
        ConversationBuilder fieldTrials = cameraCapturerFactory.setFrameInterceptor(null).setMyId(answerCallParams.getMyId()).setOpponentId(answerCallParams.getOpponentId()).setFieldTrials(answerCallParams.getFieldTrials());
        if (answerCallParams.getTokenProvider() != null) {
            fieldTrials.setApi(this.api.newBuilder().withWrappedConfigurationStorage(new ConversationFactory$$ExternalSyntheticLambda5()).setTokenProvider(answerCallParams.getTokenProvider()).build());
        }
        if (answerCallParams.getTokenInfoProvider() != null) {
            fieldTrials.setApi(this.api.newBuilder().withWrappedSessionStore(new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConversationFactory.lambda$answer$5((ApiSessionStore) obj);
                }
            }).setTokenInfoProvider(answerCallParams.getTokenInfoProvider()).build());
        }
        ConversationImpl conversationImplCreateConversation = fieldTrials.createConversation();
        try {
            this.log.log("ConversationFactory", "Try to decode provided conversation params");
            conversationParamsDecode = ConversationParams.decode(answerCallParams.getConversationParams());
        } catch (Throwable unused) {
            this.log.log("ConversationFactory", "Error while trying to decode provided conversation params");
        }
        conversationImplCreateConversation.prepare(conversationParamsDecode, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda15
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$answer$6(answerCallParams, (Conversation) obj);
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda16
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$answer$7(answerCallParams, (Throwable) obj);
            }
        });
        return conversationImplCreateConversation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ApiSessionStore lambda$answer$5(ApiSessionStore apiSessionStore) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$answer$6(AnswerCallParams answerCallParams, Conversation conversation) {
        answerCallParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$answer$7(AnswerCallParams answerCallParams, Throwable th) {
        answerCallParams.getOnError().invoke(th);
    }

    public Conversation joinByLink(Function1 function1) {
        final JoinByLinkParams joinByLinkParams = (JoinByLinkParams) function1.invoke(new JoinByLinkParams.Builder());
        ConversationBuilder eventListener = getBaseBuilder().setHasVideo(joinByLinkParams.getShouldStartWithVideo()).setIsCaller(false).setIsJoined(true).setPayload(null).setEventListener(joinByLinkParams.getEventListener());
        joinByLinkParams.getFrameInterceptor();
        ConversationBuilder fieldTrials = eventListener.setFrameInterceptor(null).setJoinLink(joinByLinkParams.getLink()).setCameraCapturerFactory(joinByLinkParams.getCameraCapturerFactory()).setPayload(joinByLinkParams.getPayload()).setMyId(joinByLinkParams.getMyId()).setFieldTrials(joinByLinkParams.getFieldTrials());
        if (joinByLinkParams.getTokenProvider() != null) {
            fieldTrials.setApi(this.api.newBuilder().setTokenProvider(joinByLinkParams.getTokenProvider()).withWrappedConfigurationStorage(new ConversationFactory$$ExternalSyntheticLambda5()).build());
        }
        if (joinByLinkParams.getTokenInfoProvider() != null) {
            fieldTrials.setApi(this.api.newBuilder().withWrappedSessionStore(new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConversationFactory.lambda$joinByLink$10((ApiSessionStore) obj);
                }
            }).setTokenInfoProvider(joinByLinkParams.getTokenInfoProvider()).build());
        }
        ConversationImpl conversationImplCreateConversation = fieldTrials.createConversation();
        conversationImplCreateConversation.initAsConfJoin();
        conversationImplCreateConversation.prepareJoinByLink(new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda12
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$joinByLink$11(joinByLinkParams, (Conversation) obj);
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda13
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$joinByLink$12(joinByLinkParams, (Throwable) obj);
            }
        });
        return conversationImplCreateConversation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ApiSessionStore lambda$joinByLink$10(ApiSessionStore apiSessionStore) {
        return new InMemorySessionStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$joinByLink$11(JoinByLinkParams joinByLinkParams, Conversation conversation) {
        joinByLinkParams.getOnPrepared().invoke(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$joinByLink$12(JoinByLinkParams joinByLinkParams, Throwable th) {
        joinByLinkParams.getOnError().invoke(th);
    }

    public void hangup(HangupReason hangupReason, String str) {
        hangup(hangupReason, str, null);
    }

    public void hangup(HangupReason hangupReason, String str, String str2) {
        this.disposable.add(RetryKt.retryApiCallForBackgroundWork(this.api.getRxApiClient().execute(BasicApiRequest.methodBuilder("vchat.hangupConversation").scope(ApiScope.OPT_SESSION).param("conversationId", str).param("reason", hangupReason.toString()).param("anonymToken", str2).build(), new JsonParser() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda2
            @Override // ru.ok.android.api.json.JsonParser
            public final Object parse(JsonReader jsonReader) {
                return ConversationFactory.lambda$hangup$21(jsonReader);
            }
        }), this.log).subscribe(new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda3
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$hangup$22(obj);
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationFactory$$ExternalSyntheticLambda4
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                ConversationFactory.lambda$hangup$23((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$hangup$21(JsonReader jsonReader) {
        jsonReader.skipValue();
        return new Object();
    }

    public void reset() {
        this.disposable.clear();
        this.api.getOkApiHolder().clearSession();
        this.idMappingWrapper.clear();
    }

    public void setLogger(RTCLog rTCLog) {
        if (rTCLog == null) {
            rTCLog = RTCLog.NoOp.INSTANCE;
            this.api.getOkApiHolder().setRequestDebugger(ApiRequestDebugger.NO_OP);
        } else {
            this.api.getOkApiHolder().setRequestDebugger(new LoggingApiRequestDebugger(rTCLog, this.api.newBuilder().getSessionStore()));
        }
        TracerRTCLog tracerRTCLog = new TracerRTCLog(this.tracerLiteFacade, rTCLog);
        this.log = tracerRTCLog;
        GlobalRTCLogger.setLog(tracerRTCLog);
    }

    public void setConsumerUpdateEnabled(boolean z) {
        this.isConsumerUpdateEnabled = z;
    }

    public void setOnDemandTracksEnabled(boolean z) {
        this.onDemandTracksEnabled = z;
    }

    public void setVideoTracksCount(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Video tracks count must be positive");
        }
        this.videoTracksCount = i;
    }

    public void setScreenCapturePermissionProvider(ScreenCapturePermissionProvider screenCapturePermissionProvider) {
        this.screenCapturePermissionProvider = screenCapturePermissionProvider;
    }

    private ConversationBuilder getBaseBuilder() {
        ConversationBuilder stat = new ConversationBuilder(this.idMappingWrapper).setCreator(this).setContext(this.context).setApi(this.api).setTimeProvider(this.timeProvider).setExecutionTimeInterceptor(this.executionTimeInterceptor).setExecutorService(WEBRTC_EXECUTOR).setVersion(this.appVersion).setStat(this.defaultStat);
        RTCLog tracerRTCLog = this.log;
        if (!(tracerRTCLog instanceof TracerRTCLog)) {
            tracerRTCLog = new TracerRTCLog(this.tracerLiteFacade, tracerRTCLog);
        }
        return stat.setLog(tracerRTCLog).setLogConfiguration(this.logConfiguration).setClientType(this.clientType).setHotStart(this.hotStart).setForceRelayPolicy(this.forceRelayPolicy).setAudioLevelFrequencyMs(this.audioLevelFrequencyMs).setDomainId(this.domainId).setConsumerUpdateEnabled(this.isConsumerUpdateEnabled).setOnDemandTracksEnabled(this.onDemandTracksEnabled).setAdditionalWhitelistedCodecPrefixes(this.additionalWhitelistedCodecPrefixes).setBitrates(this.bitrates).setEnableLossRttBadConnectionHandling(this.enableLossRttBadConnectionHandling).setDataChannelScreenshareRecvEnabled(this.dataChannelScreenshareRecvEnabled).setDataChannelScreenshareSendEnabled(this.dataChannelScreenshareSendEnabled).setVideoTracksCount(this.videoTracksCount).setFastRecoverEnabled(this.fastRecoverEnabled).setMediaReceivingTimeoutMs(this.mediaReceivingTimeoutMs).setIsWaitingRoomActivated(this.isWaitingRoomActivated).setSignalingDefaultValuesFilteringEnabled(this.isSignalingDefaultValuesFilteringEnabled).setWebRTCCodecFilteringEnabled(this.isWebRTCCodecFilteringEnabled).setWebRTCAudioCodecs(this.audioCodecs).setWebRTCVideoCodecs(this.videoCodecs).setMultipleDevicesEnabled(this.multipleDevicesEnabled).setRotationProvider(this.rotationProvider).setAnimojiDataSupplier(this.animojiDataSupplier).setRotationProvider(this.rotationProvider).showLocalVideoInOriginalQuality(this.showLocalVideoInOriginalQuality).setSessionRoomsEnabled(this.isSessionRoomsFeatureEnabled).setLocale(this.locale).setInternalIdsMapper(this.internalIdsMapper).setExternalIdsMapper(this.externalIdsMapper).setMediaAdaptationFeatureEnabledForP2PCall(this.isMediaAdaptationFeatureEnabledForP2PCall).setP2PCallMediaAdaptationConfig(this.p2pCallMediaAdaptationConfig).setMediaAdaptationFeatureEnabledForGroupCall(this.isMediaAdaptationFeatureEnabledForGroupCall).setGroupCallMediaAdaptationConfig(this.groupCallMediaAdaptationConfig).setAsrOnlineEnabled(this.isAsrOnlineEnabled).setExperiments(this.experiments).setAudienceModelEnabled(this.isAudienceModeEnabled).setServerTopologySuspendBelowMinBitrate(this.serverTopologySuspendBelowMinBitrate).setFastScreenCaptureEnabled(this.isFastScreenCaptureEnabled).setDeviceAudioShareEnabled(this.isDeviceAudioShareEnabled).setChatStateListener(this.chatStateListener).setOkApiService(this.okApiService).setDnsResolverEnabled(this.dnsResolverEnabled).setBadNetworkIndicatorConfig(this.badNetworkIndicatorConfig).setAnalyticsSender(this.callAnalyticsSender).setScreenCapturePermissionProvider(this.screenCapturePermissionProvider).setMediaConnectionSettings(this.mediaConnectionSettings).setRttRateHintConfig(this.rttRateHintConfig).setClientCapabilities(this.clientCapabilities);
    }
}
