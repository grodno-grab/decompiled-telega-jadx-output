package ru.ok.android.externcalls.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.PeerConnection;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.rx.core.RxApiClient;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.api.CallApiServiceImpl;
import ru.ok.android.externcalls.sdk.api.CallInfo;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.ExecutionTimeInterceptor;
import ru.ok.android.externcalls.sdk.api.ExternApiException;
import ru.ok.android.externcalls.sdk.api.OkApiService;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.externcalls.sdk.api.extern.ExternErrorParser;
import ru.ok.android.externcalls.sdk.api.request.JoinConversation$Response;
import ru.ok.android.externcalls.sdk.asr.AsrManager;
import ru.ok.android.externcalls.sdk.asr.internal.AsrManagerImpl;
import ru.ok.android.externcalls.sdk.asr.internal.commands.AsrCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.asr.internal.listeners.AsrListenerManager;
import ru.ok.android.externcalls.sdk.asr.internal.listeners.AsrListenerManagerImpl;
import ru.ok.android.externcalls.sdk.asr_online.internal.AsrOnlineManagerImpl;
import ru.ok.android.externcalls.sdk.asr_online.internal.commands.AsrOnlineCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.asr_online.internal.listeners.AsrOnlineListenerManagerImpl;
import ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.audio.NoiseSuppressionManager;
import ru.ok.android.externcalls.sdk.audio.internal.KeywordSpotterConfigProviderImpl;
import ru.ok.android.externcalls.sdk.audio.internal.MicrophoneManagerImpl;
import ru.ok.android.externcalls.sdk.audio.internal.NoiseSuppressionManagerImpl;
import ru.ok.android.externcalls.sdk.capabilities.ClientCapabilities;
import ru.ok.android.externcalls.sdk.chat.ChatStateListener;
import ru.ok.android.externcalls.sdk.chat.internal.ChatManagerImpl;
import ru.ok.android.externcalls.sdk.chat.internal.command.ChatCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.chat.internal.listener.ChatListenerManagerImpl;
import ru.ok.android.externcalls.sdk.connection.internal.MediaConnectionManagerImpl;
import ru.ok.android.externcalls.sdk.contacts.internal.ContactCallManagerImpl;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.externcalls.sdk.conversation.internal.FastStartException;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.Action;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.ActionParams;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.ConversationStart;
import ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare;
import ru.ok.android.externcalls.sdk.dev.DebugManager;
import ru.ok.android.externcalls.sdk.dev.internal.DebugManagerImpl;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.events.HangupHint;
import ru.ok.android.externcalls.sdk.events.MultiEventListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.android.externcalls.sdk.exception.CallTerminatingException;
import ru.ok.android.externcalls.sdk.exception.Domain;
import ru.ok.android.externcalls.sdk.exception.SubDomain;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManagerImpl;
import ru.ok.android.externcalls.sdk.feature.internal.commands.ConversationFeatureCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.feature.internal.listener.ConversationFeatureListenersImpl;
import ru.ok.android.externcalls.sdk.feedback.FeedbackManager;
import ru.ok.android.externcalls.sdk.feedback.internal.FeedbackManagerImpl;
import ru.ok.android.externcalls.sdk.feedback.internal.commands.FeedbackCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManager;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManagerImpl;
import ru.ok.android.externcalls.sdk.id.CallExternalIdConverter;
import ru.ok.android.externcalls.sdk.id.ExternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.InternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.mapping.ExternalToInternalIdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver;
import ru.ok.android.externcalls.sdk.id.mapping.IdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.InternalToExternalIdsMapper;
import ru.ok.android.externcalls.sdk.id.mapping.MappingContext;
import ru.ok.android.externcalls.sdk.id.peer.PeerIdGenerator;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.externcalls.sdk.media.mute.internal.MediaMuteManagerImpl;
import ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.media.mute.internal.listener.MediaMuteListenerManager;
import ru.ok.android.externcalls.sdk.media.mute.internal.listener.MediaMuteListenerManagerImpl;
import ru.ok.android.externcalls.sdk.ml.MLFeaturesManager;
import ru.ok.android.externcalls.sdk.ml.MLFeaturesManagerImpl;
import ru.ok.android.externcalls.sdk.net.DownloadService;
import ru.ok.android.externcalls.sdk.net.NetworkConnectionManager;
import ru.ok.android.externcalls.sdk.net.internal.NetworkConnectionManagerImpl;
import ru.ok.android.externcalls.sdk.net.internal.monitor.StatMonitor;
import ru.ok.android.externcalls.sdk.net.internal.monitor.StatMonitorImpl;
import ru.ok.android.externcalls.sdk.p2prelay.P2PRelaySwitchConfigProviderImpl;
import ru.ok.android.externcalls.sdk.p2prelay.P2pRelaySwitchTrigger;
import ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands;
import ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStateChanger;
import ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl;
import ru.ok.android.externcalls.sdk.rate.RateCallData;
import ru.ok.android.externcalls.sdk.rate.internal.RateManagerConfigProviderImpl;
import ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl;
import ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl;
import ru.ok.android.externcalls.sdk.renderer.ConversationRenderers;
import ru.ok.android.externcalls.sdk.sessionroom.internal.SessionRoomsManagerImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.listener.SessionRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantStatesHandler;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl;
import ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.externcalls.sdk.signaling.SignalingTransportBuilder;
import ru.ok.android.externcalls.sdk.stat.ConversationStats;
import ru.ok.android.externcalls.sdk.stat.api.ApiStats;
import ru.ok.android.externcalls.sdk.stat.supportedcodecs.SupportedCodecsStatistics;
import ru.ok.android.externcalls.sdk.stat.topology.ServerTopologyRequestedStat;
import ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl;
import ru.ok.android.externcalls.sdk.stereo.internal.command.StereoRoomCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.stereo.internal.listener.StereoRoomListenerManagerImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.UrlSharingManagerImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.commands.UrlSharingCommandsExecutorImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManagerImpl;
import ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt;
import ru.ok.android.externcalls.sdk.util.ConversationListenerProxy;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.android.externcalls.sdk.video.DisplayLayoutSender;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;
import ru.ok.android.externcalls.sdk.video.VideoRenderManager;
import ru.ok.android.externcalls.sdk.video.internal.CameraManagerImpl;
import ru.ok.android.externcalls.sdk.video.internal.DisplayLayoutSenderImpl;
import ru.ok.android.externcalls.sdk.video.internal.ScreenCaptureManagerImpl;
import ru.ok.android.externcalls.sdk.video.internal.VideoRenderManagerImpl;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.android.externcalls.sdk.watch_together.WatchTogetherPlayer;
import ru.ok.android.externcalls.sdk.watch_together.internal.WatchTogetherPlayerImpl;
import ru.ok.android.externcalls.sdk.watch_together.internal.commands.WatchTogetherCommandExecutorImpl;
import ru.ok.android.externcalls.sdk.watch_together.internal.listener.WatchTogetherListenerManager;
import ru.ok.android.externcalls.sdk.watch_together.internal.listener.WatchTogetherListenerManagerImpl;
import ru.ok.android.externcalls.sdk.watch_together.internal.sessionroom.SessionRoomWatchTogetherHandler;
import ru.ok.android.externcalls.sdk.wt.WTSignaling;
import ru.ok.android.processing.PCMWrapper;
import ru.ok.android.sdk.api.OkApi;
import ru.ok.android.ui.call.WSSignaling;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.CallEvents;
import ru.ok.android.webrtc.CallFlags;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.CidExtKt;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.ConversationIdProviderImpl;
import ru.ok.android.webrtc.DelayedVideoRendererSource;
import ru.ok.android.webrtc.HangupReason;
import ru.ok.android.webrtc.OKCameraCapturer;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.SignalingErrors$CallIsUnfeasibleError;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.camera.DefaultCameraCapturerFactory;
import ru.ok.android.webrtc.di.CallModuleImpl;
import ru.ok.android.webrtc.hangup.HangupParameters;
import ru.ok.android.webrtc.listeners.CallFingerprintListener;
import ru.ok.android.webrtc.listeners.CallNetworkStatusListener;
import ru.ok.android.webrtc.listeners.CallOptionChangedListener;
import ru.ok.android.webrtc.listeners.CallParticipantStateListener;
import ru.ok.android.webrtc.listeners.CallRecordListener;
import ru.ok.android.webrtc.listeners.ShouldRateCallListener;
import ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener;
import ru.ok.android.webrtc.media_options.MediaOption;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.model.exception.ServiceUnavailableException;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.media.MuteEvent;
import ru.ok.android.webrtc.participant.media.MuteState;
import ru.ok.android.webrtc.sharedprefs.MLFeaturesInfoDataSource;
import ru.ok.android.webrtc.signaling.api.EndpointParameters;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.feature.event.CallFeatureSetChangedEvent;
import ru.ok.android.webrtc.signaling.feature.event.CallFeaturesPerRoleChangedEvent;
import ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter;
import ru.ok.android.webrtc.stat.MediaStat;
import ru.ok.android.webrtc.stat.NegotiationError;
import ru.ok.android.webrtc.topology.TopologyChangedEvent;
import ru.ok.android.webrtc.utils.AudioProcessor;
import ru.ok.android.webrtc.utils.Consumer;
import ru.ok.android.webrtc.utils.HangupInfo;
import ru.ok.android.webrtc.utils.PreferencesHelper;
import ru.ok.android.webrtc.utils.ThreadUtils;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.watch_together.MovieStartInfo;
import ru.ok.android.webrtc.watch_together.MovieStateUpdates;
import ru.ok.android.webrtc.watch_together.MovieStopInfo;

/* JADX INFO: loaded from: classes5.dex */
class ConversationImpl implements Conversation {
    private final AddParticipantsCommands addParticipantsCommands;
    private final AnimojiDataSupplierInterface animojiDataSupplier;
    private String anonToken;
    private final OkApi api;
    private final OkApiServiceInternal apiService;
    private final AsrListenerManagerImpl asrListenerManager;
    private final AsrManager asrManager;
    private final AsrOnlineManagerImpl asrOnlineManager;
    private final int audioLevelFrequencyMs;
    private final AudioSampleEnergyCalculator audioSampleEnergyCalculator;
    private boolean audioSampleEnergyCalculatorRegistered;
    private final Call call;
    private CallInfo callInfo;
    private final CallParams callParams;
    private final Runnable callParticipantResolutionRunnable;
    private final CameraManager cameraManager;
    private final ChatListenerManagerImpl chatListenerManager;
    private final ChatManagerImpl chatManager;
    private final ChatStateListener chatStateListener;
    private final ConversationIdProvider cidProvider;
    private final ClientCapabilities clientCapabilities;
    private final ContactCallManagerImpl contactCallManager;
    private final ConversationFeatureListenersImpl conversationFeatureListeners;
    private final ConversationFeatureManagerImpl conversationFeatureManager;
    private ConversationParams conversationParams;
    private final ConversationStart conversationStart;
    private final ConversationStats conversationStats;
    private final ConversationFactory creator;
    private final DebugManager debugManager;
    private final DisplayLayoutSender displayLayoutSender;
    private final CompositeDisposable disposable;
    private final MultiEventListener eventListener;
    private final ExecutionTimeInterceptor executionTimeInterceptor;
    private final ExecutorService executorService;
    private boolean expectedChat;
    private final CallParams.Experiments experiments;
    private final ExternalIdsResolver externalIdsResolver;
    private final FeedbackListenerManagerImpl feedbackListenerManager;
    private final FeedbackManager feedbackManager;
    private boolean forceRelayPolicy;
    private final boolean hotStart;
    private final IdMappingWrapper idMappingWrapper;
    private volatile boolean inited;
    private final String initialJoinLink;
    private ConversationParticipant initialOpponent;
    private final IdsMapper internalIdsMapper;
    private final InternalIdsResolver internalIdsResolver;
    private final boolean isAnswer;
    private final boolean isCaller;
    private boolean isConcurrent;
    private boolean isConcurrentByApi;
    private final KeywordSpotterManagerImpl keywordSpotterManager;
    private final ListenerImpl listener;
    private final ConversationListenerProxy listenerProxy;
    private final LocalIdMappings localIdMappings;
    private final Locale locale;
    private final RTCLog log;
    private final RTCLogConfiguration logConfiguration;
    private final Handler mainThreadHandler;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    private final ConversationParticipant f4me;
    private final MediaConnectionManagerImpl mediaConnectionManager;
    private final MediaMuteListenerManagerImpl mediaMuteListenerManager;
    private final MediaMuteManagerImpl mediaMuteManager;
    private final MicrophoneManager microphoneManager;
    private final NetworkConnectionManager networkConnectionManager;
    private final NoiseSuppressionManager noiseSuppressionManager;
    private P2pRelaySwitchTrigger p2pRelaySwitchTrigger;
    private final ParticipantStatesManagerImpl participantStatesManager;
    private final ParticipantsUpdater participantsUpdater;
    private final PeerIdGenerator peerIdGenerator;
    private final PreferencesHelper preferencesHelper;
    private volatile boolean prepared;
    private final RateManagerImpl rateManager;
    private final RecordManagerImpl recordManager;
    private final RemoteSettingsImpl remoteSettings;
    private final ScreenCaptureManager screenCaptureManager;
    private final SessionRoomsManagerImpl sessionRoomManager;
    private final SessionRoomParticipantStatesHandler sessionRoomParticipantStatesHandler;
    private final SessionRoomWatchTogetherHandler sessionRoomWatchTogetherHandler;
    private Signaling.Transport signalingTransport;
    private final StartCallApiParams startCallApiParams;
    private final ExtLogger stat;
    private final StatMonitor statMonitor;
    private final AtomicReference state;
    private final Object stateTransitionLock = new Object();
    private final StereoRoomManagerImpl stereoRoomManager;
    private final ParticipantStore store;
    private final TimeProvider timeProvider;
    private final TopologyUpgradeStatEventListener topologyUpgradeStatEventListener;
    private final UrlSharingListenerManagerImpl urlSharingListenerManager;
    private final UrlSharingManagerImpl urlSharingManager;
    private final String version;
    private final VideoRenderManager videoRenderManager;
    private final DelayedVideoRendererSource videoRendererProvider;
    private final WaitingRoomParticipants waitingRoomParticipants;
    private volatile boolean wantsApiHangup;
    private volatile boolean wasHungUp;
    private final WatchTogetherListenerManagerImpl watchTogetherListenerManager;
    private final WatchTogetherPlayer watchTogetherPlayer;

    ConversationImpl(ConversationBuilder conversationBuilder) {
        CallParams.Experiments experiments;
        StatMonitorImpl statMonitorImpl;
        IdMappingWrapper idMappingWrapper;
        ConversationEventsListener conversationEventsListener;
        ExtLogger extLogger;
        RTCLog rTCLog;
        RTCLog rTCLog2;
        CallParams callParams;
        Handler handler = new Handler(Looper.getMainLooper());
        this.mainThreadHandler = handler;
        LocalIdMappings localIdMappings = new LocalIdMappings();
        this.localIdMappings = localIdMappings;
        this.peerIdGenerator = new PeerIdGenerator();
        this.callParticipantResolutionRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.resolveUnknownExternals();
            }
        };
        this.audioSampleEnergyCalculatorRegistered = false;
        final AtomicReference atomicReference = new AtomicReference(Conversation.State.None);
        this.state = atomicReference;
        this.p2pRelaySwitchTrigger = null;
        this.creator = conversationBuilder.creator;
        this.api = conversationBuilder.api;
        this.executorService = conversationBuilder.executorService;
        this.version = conversationBuilder.version;
        boolean z = conversationBuilder.isCaller;
        this.isCaller = z;
        this.isAnswer = conversationBuilder.isAnswer;
        String str = conversationBuilder.cid;
        ConversationIdProviderImpl conversationIdProviderImpl = new ConversationIdProviderImpl(str == null ? "" : str);
        this.cidProvider = conversationIdProviderImpl;
        this.hotStart = conversationBuilder.hotStart;
        this.forceRelayPolicy = conversationBuilder.forceRelayPolicy;
        this.disposable = new CompositeDisposable();
        ExtLogger extLogger2 = conversationBuilder.stat;
        this.stat = extLogger2;
        PreferencesHelper preferencesHelper = new PreferencesHelper(conversationBuilder.context);
        this.preferencesHelper = preferencesHelper;
        RTCLog rTCLog3 = conversationBuilder.log;
        this.log = rTCLog3;
        RTCLogConfiguration rTCLogConfiguration = conversationBuilder.logConfiguration;
        this.logConfiguration = rTCLogConfiguration;
        IdMappingWrapper idMappingWrapper2 = conversationBuilder.idMappingWrapper;
        this.idMappingWrapper = idMappingWrapper2;
        this.initialJoinLink = conversationBuilder.joinLink;
        this.anonToken = conversationBuilder.anonToken;
        StatMonitorImpl statMonitorImpl2 = new StatMonitorImpl(rTCLog3);
        this.statMonitor = statMonitorImpl2;
        ConversationParticipant conversationParticipant = conversationBuilder.f3me;
        this.f4me = conversationParticipant;
        conversationParticipant.setReported(true);
        final ParticipantStore participantStore = new ParticipantStore(conversationParticipant, localIdMappings);
        this.store = participantStore;
        this.audioLevelFrequencyMs = conversationBuilder.audioLevelFrequencyMs;
        CallParams callParamsCreateCallParams = CallUtil.createCallParams(conversationBuilder);
        this.callParams = callParamsCreateCallParams;
        AnimojiDataSupplierInterface animojiDataSupplierInterface = conversationBuilder.animojiRenderProvider;
        this.animojiDataSupplier = animojiDataSupplierInterface;
        this.clientCapabilities = configureSignalingCapabilities(conversationParticipant, conversationBuilder.clientCapabilities);
        CallParams.Experiments experiments2 = callParamsCreateCallParams.getExperiments();
        this.experiments = experiments2;
        StartCallApiParams startCallApiParamsCreateStartCallApiParams = createStartCallApiParams(conversationBuilder);
        this.startCallApiParams = startCallApiParamsCreateStartCallApiParams;
        CallParticipant callParticipant = new CallParticipant(conversationParticipant.getInternalId(), null, null, null);
        conversationParticipant.setCallParticipant(callParticipant, localIdMappings);
        ConversationParticipant conversationParticipant2 = conversationBuilder.initialOpponent;
        ConversationParticipant conversationParticipant3 = (conversationParticipant2 == null || Objects.equals(conversationParticipant2.getExternalId(), conversationParticipant.getExternalId())) ? null : conversationBuilder.initialOpponent;
        this.initialOpponent = conversationParticipant3;
        if (conversationParticipant3 != null) {
            participantStore.addToActiveSessionRoom(conversationParticipant3);
            this.initialOpponent.setReported(true);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        ConversationEventsListener conversationEventsListener2 = conversationBuilder.eventListener;
        if (conversationEventsListener2 != null) {
            copyOnWriteArraySet.add(conversationEventsListener2);
        }
        MultiEventListener multiEventListener = new MultiEventListener(copyOnWriteArraySet);
        this.eventListener = multiEventListener;
        ListenerImpl listenerImpl = new ListenerImpl(multiEventListener);
        this.listener = listenerImpl;
        ConversationListenerProxy conversationListenerProxy = new ConversationListenerProxy(listenerImpl);
        this.listenerProxy = conversationListenerProxy;
        TimeProvider timeProvider = conversationBuilder.timeProvider;
        this.timeProvider = timeProvider;
        boolean z2 = this.initialOpponent != null;
        boolean zIsVideo = startCallApiParamsCreateStartCallApiParams.isVideo();
        boolean z3 = this.forceRelayPolicy;
        ClientCapabilities clientCapabilities = conversationBuilder.clientCapabilities;
        CallFlags callFlags = new CallFlags(z2, zIsVideo, z3, clientCapabilities != null && clientCapabilities.has(ClientCapabilities.Capability.SESSION_STATE_UPDATES));
        CallApiServiceImpl callApiServiceImpl = new CallApiServiceImpl(conversationIdProviderImpl, this.anonToken);
        if (experiments2.isNewDiForCallEnabled()) {
            Context context = conversationBuilder.context;
            boolean z4 = conversationBuilder.isJoined;
            OKCameraCapturer.Factory factory = conversationBuilder.cameraCapturerFactory;
            experiments = experiments2;
            idMappingWrapper = idMappingWrapper2;
            rTCLog2 = rTCLog3;
            statMonitorImpl = statMonitorImpl2;
            conversationEventsListener = multiEventListener;
            extLogger = extLogger2;
            this.call = new CallModuleImpl(context, callParamsCreateCallParams, z, z4, callParticipant, conversationIdProviderImpl, extLogger, rTCLog2, rTCLogConfiguration, factory == null ? new DefaultCameraCapturerFactory(null, rTCLog3) : factory, conversationBuilder.rotationProvider, animojiDataSupplierInterface, timeProvider, conversationBuilder.analyticsSender, preferencesHelper, conversationBuilder.screenCapturePermissionProvider, callFlags, callApiServiceImpl).getCall();
            callParams = callParamsCreateCallParams;
        } else {
            experiments = experiments2;
            statMonitorImpl = statMonitorImpl2;
            idMappingWrapper = idMappingWrapper2;
            conversationEventsListener = multiEventListener;
            extLogger = extLogger2;
            Context context2 = conversationBuilder.context;
            boolean z5 = conversationBuilder.isJoined;
            OKCameraCapturer.Factory defaultCameraCapturerFactory = conversationBuilder.cameraCapturerFactory;
            if (defaultCameraCapturerFactory == null) {
                rTCLog = rTCLog3;
                defaultCameraCapturerFactory = new DefaultCameraCapturerFactory(null, rTCLog);
            } else {
                rTCLog = rTCLog3;
            }
            rTCLog2 = rTCLog;
            callParams = callParamsCreateCallParams;
            this.call = new Call(context2, callParamsCreateCallParams, z, z5, callParticipant, conversationIdProviderImpl, extLogger, rTCLog2, rTCLogConfiguration, defaultCameraCapturerFactory, conversationBuilder.rotationProvider, animojiDataSupplierInterface, timeProvider, conversationBuilder.analyticsSender, preferencesHelper, conversationBuilder.screenCapturePermissionProvider, callFlags, callApiServiceImpl);
        }
        Call call = this.call;
        Objects.requireNonNull(call);
        ApiStats apiStats = new ApiStats(new ConversationImpl$$ExternalSyntheticLambda9(call));
        this.call.addEventListener(conversationListenerProxy);
        ExecutionTimeInterceptor executionTimeInterceptor = conversationBuilder.executionTimeInterceptor;
        this.executionTimeInterceptor = executionTimeInterceptor;
        executionTimeInterceptor.setApiStats(apiStats);
        RxApiClient rxApiClient = conversationBuilder.api.getRxApiClient();
        OkApiService okApiService = conversationBuilder.okApiService;
        Call call2 = this.call;
        Objects.requireNonNull(call2);
        OkApiServiceInternal okApiServiceInternal = new OkApiServiceInternal(rxApiClient, okApiService, new ApiStats(new ConversationImpl$$ExternalSyntheticLambda9(call2)), rTCLog2, timeProvider);
        this.apiService = okApiServiceInternal;
        callApiServiceImpl.setApiServiceImpl(okApiServiceInternal);
        this.screenCaptureManager = new ScreenCaptureManagerImpl(this.call);
        this.cameraManager = new CameraManagerImpl(this.call, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$new$0();
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$new$1();
            }
        });
        Objects.requireNonNull(atomicReference);
        VideoRenderManagerImpl videoRenderManagerImpl = new VideoRenderManagerImpl(new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (Conversation.State) atomicReference.get();
            }
        }, this.call, new ConversationRenderers(), participantStore);
        this.videoRendererProvider = videoRenderManagerImpl;
        this.videoRenderManager = videoRenderManagerImpl;
        this.microphoneManager = new MicrophoneManagerImpl(this.call, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$new$2();
            }
        });
        this.noiseSuppressionManager = new NoiseSuppressionManagerImpl(this.call);
        NetworkConnectionManagerImpl networkConnectionManagerImpl = new NetworkConnectionManagerImpl(this.call);
        this.networkConnectionManager = networkConnectionManagerImpl;
        SignalingProvider signalingProviderCreateSignalingProvider = createSignalingProvider();
        this.debugManager = new DebugManagerImpl(this.call, extLogger, conversationIdProviderImpl, rTCLog2, signalingProviderCreateSignalingProvider);
        ParticipantStatesManagerImpl participantStatesManagerImplCreateParticipantStatesManager = createParticipantStatesManager(participantStore, new ParticipantStateChanger(signalingProviderCreateSignalingProvider), conversationEventsListener);
        this.participantStatesManager = participantStatesManagerImplCreateParticipantStatesManager;
        IdMappingResolver idMappingResolverCreateIdMappingResolver = createIdMappingResolver();
        IdMappingWrapper idMappingWrapper3 = idMappingWrapper;
        this.waitingRoomParticipants = createWaitingRoomParticipants(idMappingWrapper3, idMappingResolverCreateIdMappingResolver, listenerImpl);
        this.stereoRoomManager = createStereoRoomManager(signalingProviderCreateSignalingProvider, idMappingResolverCreateIdMappingResolver);
        IdsMapper externalToInternalIdsMapper = conversationBuilder.internalIdsMapper;
        externalToInternalIdsMapper = externalToInternalIdsMapper == null ? new ExternalToInternalIdsMapper(okApiServiceInternal, conversationBuilder.log) : externalToInternalIdsMapper;
        this.internalIdsMapper = externalToInternalIdsMapper;
        this.internalIdsResolver = createInternalIdsResolver(participantStore, idMappingWrapper3, externalToInternalIdsMapper);
        this.externalIdsResolver = createExternalIdsResolver(participantStore, idMappingWrapper3, conversationBuilder.externalIdsMapper);
        Call call3 = this.call;
        Objects.requireNonNull(atomicReference);
        this.addParticipantsCommands = new AddParticipantsCommands(signalingProviderCreateSignalingProvider, call3, idMappingWrapper3, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (Conversation.State) atomicReference.get();
            }
        });
        WatchTogetherListenerManagerImpl watchTogetherListenerManagerImpl = new WatchTogetherListenerManagerImpl(participantStore);
        this.watchTogetherListenerManager = watchTogetherListenerManagerImpl;
        SessionRoomListenerManagerImpl sessionRoomListenerManagerImpl = new SessionRoomListenerManagerImpl(participantStore);
        WatchTogetherPlayer watchTogetherPlayerCreateWatchTogetherPlayer = createWatchTogetherPlayer(watchTogetherListenerManagerImpl, signalingProviderCreateSignalingProvider);
        this.watchTogetherPlayer = watchTogetherPlayerCreateWatchTogetherPlayer;
        FeedbackListenerManagerImpl feedbackListenerManagerImpl = new FeedbackListenerManagerImpl(this, participantStore, idMappingResolverCreateIdMappingResolver, idMappingWrapper3);
        this.feedbackListenerManager = feedbackListenerManagerImpl;
        this.feedbackManager = createFeedbackManager(feedbackListenerManagerImpl, signalingProviderCreateSignalingProvider);
        AsrListenerManagerImpl asrListenerManagerImpl = new AsrListenerManagerImpl(participantStore);
        this.asrListenerManager = asrListenerManagerImpl;
        this.asrManager = createAsrManager(asrListenerManagerImpl, participantStore, signalingProviderCreateSignalingProvider);
        this.contactCallManager = new ContactCallManagerImpl(participantStore, conversationBuilder.answerAsContact);
        this.asrOnlineManager = createAsrOnlineManager(participantStore);
        this.chatStateListener = conversationBuilder.chatStateListener;
        this.conversationFeatureListeners = createConversationFeatureListeners();
        this.conversationFeatureManager = createFeatureManager(signalingProviderCreateSignalingProvider);
        this.sessionRoomManager = createSessionRoomManager(sessionRoomListenerManagerImpl, participantStatesManagerImplCreateParticipantStatesManager, idMappingResolverCreateIdMappingResolver, signalingProviderCreateSignalingProvider);
        this.participantsUpdater = createParticipantsUpdater(participantStatesManagerImplCreateParticipantStatesManager);
        this.recordManager = createRecordManager(idMappingResolverCreateIdMappingResolver, idMappingWrapper3, signalingProviderCreateSignalingProvider);
        this.locale = conversationBuilder.locale;
        this.sessionRoomWatchTogetherHandler = new SessionRoomWatchTogetherHandler(participantStore, watchTogetherPlayerCreateWatchTogetherPlayer);
        this.sessionRoomParticipantStatesHandler = createParticipantStatesHandler(participantStatesManagerImplCreateParticipantStatesManager);
        ConversationStats conversationStatsCreateConversationStats = createConversationStats();
        this.conversationStats = conversationStatsCreateConversationStats;
        this.urlSharingListenerManager = createUrlSharingListenerManager();
        this.urlSharingManager = createUrlSharingManager();
        ChatListenerManagerImpl chatListenerManagerImplCreateChatListenerManager = createChatListenerManager(participantStore);
        this.chatListenerManager = chatListenerManagerImplCreateChatListenerManager;
        this.chatManager = createChatManager(participantStore, chatListenerManagerImplCreateChatListenerManager);
        MediaMuteListenerManagerImpl mediaMuteListenerManagerImplCreateMediaMuteListenerManager = createMediaMuteListenerManager();
        this.mediaMuteListenerManager = mediaMuteListenerManagerImplCreateMediaMuteListenerManager;
        this.mediaMuteManager = createMediaMuteManager(signalingProviderCreateSignalingProvider, mediaMuteListenerManagerImplCreateMediaMuteListenerManager);
        Objects.requireNonNull(participantStore);
        this.displayLayoutSender = new DisplayLayoutSenderImpl(new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return participantStore.get((ParticipantId) obj);
            }
        }, new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$3((List) obj);
            }
        });
        this.conversationStart = new ConversationStart(okApiServiceInternal, conversationBuilder.api.getDeviceIdProvider(), conversationBuilder.api.getAppKeyProvider(), null, conversationIdProviderImpl, experiments.isStartCallByExternalIdEnabled(), participantStore, conversationParticipant, experiments.isNewCallFinishStatEnabled(), experiments.getEmulatedCallStartError(), experiments.isServerUnavailableEmulationEnabled(), rTCLog2);
        this.audioSampleEnergyCalculator = new AnonymousClass1(handler);
        MediaConnectionManagerImpl mediaConnectionManagerImpl = new MediaConnectionManagerImpl(conversationBuilder.log, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.isDestroyed());
            }
        }, conversationBuilder.mediaConnectionSettings);
        this.mediaConnectionManager = mediaConnectionManagerImpl;
        networkConnectionManagerImpl.plusAssign(mediaConnectionManagerImpl);
        RTCLog rTCLog4 = rTCLog2;
        RemoteSettingsImpl remoteSettingsImpl = new RemoteSettingsImpl(okApiServiceInternal, rTCLog4);
        this.remoteSettings = remoteSettingsImpl;
        this.keywordSpotterManager = new KeywordSpotterManagerImpl(this.call, conversationStatsCreateConversationStats.kwsStat, new KeywordSpotterConfigProviderImpl(remoteSettingsImpl, rTCLog4), timeProvider, rTCLog4);
        RateManagerConfigProviderImpl rateManagerConfigProviderImpl = new RateManagerConfigProviderImpl(remoteSettingsImpl, rTCLog4);
        final Call call4 = this.call;
        Objects.requireNonNull(call4);
        this.rateManager = new RateManagerImpl(rTCLog4, rateManagerConfigProviderImpl, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return call4.topologyIdentity();
            }
        }, statMonitorImpl);
        final ServerTopologyRequestedStat serverTopologyRequestedStat = conversationStatsCreateConversationStats.serverTopologyRequestedStat;
        Objects.requireNonNull(serverTopologyRequestedStat);
        this.topologyUpgradeStatEventListener = new TopologyUpgradeStatEventListener() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda8
            @Override // ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener
            public final void onTopologyUpgradeEvent(TopologyChangedEvent topologyChangedEvent) {
                serverTopologyRequestedStat.onServerTopologyRequested(topologyChangedEvent);
            }
        };
        conversationStatsCreateConversationStats.callInitStat.onCallInitialized();
        if (callParams.getExperiments().isLoadKwsBySdkEnabled()) {
            createMLFeatureManager(conversationBuilder.context).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$0() {
        return Boolean.valueOf(this.inited);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$1() {
        return Boolean.valueOf(this.prepared);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$2() {
        return Boolean.valueOf(this.prepared);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$new$3(List list) {
        this.call.updateDisplayLayout(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.ConversationImpl$1, reason: invalid class name */
    class AnonymousClass1 extends AudioSampleEnergyCalculator {
        AnonymousClass1(Handler handler) {
            super(handler);
        }

        @Override // ru.ok.android.externcalls.sdk.AudioSampleEnergyCalculator, ru.ok.android.external.sdk.MicSampleListener
        public void onSample(int i, int i2, int i3, PCMWrapper pCMWrapper) {
            super.onSample(i, i2, i3, pCMWrapper);
            ConversationImpl.this.mainThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onSample$0();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSample$0() {
            if (ConversationImpl.this.listener.listener == null || ConversationImpl.this.call.isAudioMixEnabled()) {
                return;
            }
            ConversationImpl.this.updateTalkingParticipants();
        }
    }

    public Conversation.CallType getCallType() {
        if (this.isAnswer) {
            return Conversation.CallType.Incoming;
        }
        if (this.isCaller) {
            return Conversation.CallType.Outgoing;
        }
        return Conversation.CallType.Join;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public Conversation.State getState() {
        return (Conversation.State) this.state.get();
    }

    private UrlSharingListenerManagerImpl createUrlSharingListenerManager() {
        return new UrlSharingListenerManagerImpl(createIdMappingResolver(), this.idMappingWrapper, this.log);
    }

    private UrlSharingManagerImpl createUrlSharingManager() {
        return new UrlSharingManagerImpl(new UrlSharingCommandsExecutorImpl(createSignalingProvider()), this.urlSharingListenerManager);
    }

    private ChatListenerManagerImpl createChatListenerManager(ParticipantStore participantStore) {
        return new ChatListenerManagerImpl(participantStore);
    }

    private ChatManagerImpl createChatManager(ParticipantStore participantStore, ChatListenerManagerImpl chatListenerManagerImpl) {
        return new ChatManagerImpl(new ChatCommandExecutorImpl(createSignalingProvider(), participantStore), chatListenerManagerImpl);
    }

    private MediaMuteListenerManagerImpl createMediaMuteListenerManager() {
        return new MediaMuteListenerManagerImpl();
    }

    private MediaMuteManagerImpl createMediaMuteManager(SignalingProvider signalingProvider, MediaMuteListenerManager mediaMuteListenerManager) {
        Function0 function0 = new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$createMediaMuteManager$4();
            }
        };
        Function1 function1 = new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.getCallParticipantId((ParticipantId) obj);
            }
        };
        final ParticipantStore participantStore = this.store;
        Objects.requireNonNull(participantStore);
        return new MediaMuteManagerImpl(new MediaMuteCommandExecutorImpl(signalingProvider, function0, function1, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return participantStore.getActiveRoomId();
            }
        }), mediaMuteListenerManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Call lambda$createMediaMuteManager$4() {
        return this.call;
    }

    private Prepare createConversationPrepare(ConversationParams conversationParams) {
        return new Prepare(this.apiService, this.cidProvider, conversationParams, this.internalIdsResolver, this.externalIdsResolver, this.startCallApiParams, this.peerIdGenerator, this.conversationStats.preparedStat, this.isAnswer, this.isCaller, this.log, this.callParams, this.conversationStart.isFastStartEnabled());
    }

    private ConversationStats createConversationStats() {
        Call call = this.call;
        Objects.requireNonNull(call);
        return new ConversationStats(new ConversationImpl$$ExternalSyntheticLambda9(call), this.stat, this.cidProvider, getCallType(), this.timeProvider, this.log, this.anonToken != null, this.callParams.getExperiments().isSummaryStatsEnabled());
    }

    private RecordManagerImpl createRecordManager(IdMappingResolver idMappingResolver, IdMappingWrapper idMappingWrapper, SignalingProvider signalingProvider) {
        return new RecordManagerImpl(this.log, this.store, idMappingResolver, idMappingWrapper, signalingProvider, this.eventListener);
    }

    private SessionRoomsManagerImpl createSessionRoomManager(SessionRoomListenerManagerImpl sessionRoomListenerManagerImpl, ParticipantStatesManagerImpl participantStatesManagerImpl, IdMappingResolver idMappingResolver, SignalingProvider signalingProvider) {
        SessionRoomCommandExecutorImpl sessionRoomCommandExecutorImpl = new SessionRoomCommandExecutorImpl(participantStatesManagerImpl, signalingProvider);
        SessionRoomParticipantsDataProviderImpl sessionRoomParticipantsDataProviderImpl = new SessionRoomParticipantsDataProviderImpl(this.store, sessionRoomListenerManagerImpl, idMappingResolver, this.idMappingWrapper);
        return new SessionRoomsManagerImpl(sessionRoomListenerManagerImpl, sessionRoomCommandExecutorImpl, new SessionRoomAdminCommandExecutorImpl(signalingProvider, sessionRoomParticipantsDataProviderImpl), sessionRoomParticipantsDataProviderImpl);
    }

    private ParticipantStatesManagerImpl createParticipantStatesManager(ParticipantStore participantStore, ParticipantStateChanger participantStateChanger, ConversationEventsListener conversationEventsListener) {
        return new ParticipantStatesManagerImpl(participantStore, participantStateChanger, conversationEventsListener, this.mainThreadHandler);
    }

    private ParticipantsUpdater createParticipantsUpdater(ParticipantStatesManagerImpl participantStatesManagerImpl) {
        MultiEventListener multiEventListener = this.eventListener;
        ParticipantStore participantStore = this.store;
        IdMappingWrapper idMappingWrapper = this.idMappingWrapper;
        LocalIdMappings localIdMappings = this.localIdMappings;
        ParticipantsUpdater.MappingUpdater mappingUpdater = new ParticipantsUpdater.MappingUpdater() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.2
            @Override // ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater.MappingUpdater
            public void triggerMapUpdate() {
                ConversationImpl.this.mainThreadHandler.removeCallbacks(ConversationImpl.this.callParticipantResolutionRunnable);
                ConversationImpl.this.mainThreadHandler.post(ConversationImpl.this.callParticipantResolutionRunnable);
            }

            @Override // ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater.MappingUpdater
            public void reportIfApplicable() {
                ConversationImpl.this.reportIfApplicable();
            }
        };
        final ConversationParticipant conversationParticipant = this.f4me;
        Objects.requireNonNull(conversationParticipant);
        return new ParticipantsUpdater(multiEventListener, participantStore, participantStatesManagerImpl, idMappingWrapper, localIdMappings, mappingUpdater, new ParticipantsUpdater.MeChanger() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda28
            @Override // ru.ok.android.externcalls.sdk.participant.ParticipantsUpdater.MeChanger
            public final void updateMyExternalId(ParticipantId participantId) {
                conversationParticipant.setExternalId(participantId);
            }
        }, this.callParams);
    }

    private SessionRoomParticipantStatesHandler createParticipantStatesHandler(ParticipantStatesManagerImpl participantStatesManagerImpl) {
        return new SessionRoomParticipantStatesHandler(participantStatesManagerImpl, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.isMeCreatorOrAdmin());
            }
        });
    }

    private ConversationFeatureListenersImpl createConversationFeatureListeners() {
        return new ConversationFeatureListenersImpl();
    }

    private StartCallApiParams createStartCallApiParams(ConversationBuilder conversationBuilder) {
        return new StartCallApiParams(conversationBuilder.domainId, conversationBuilder.payload, conversationBuilder.isWatchTogetherEnabledForAll, conversationBuilder.hasVideo, conversationBuilder.clientType, conversationBuilder.multipleDevicesEnabled, conversationBuilder.chatId, conversationBuilder.waitForAdminEnabled, this.clientCapabilities.getHexValueString());
    }

    private MLFeaturesManager createMLFeatureManager(Context context) {
        return new MLFeaturesManagerImpl(new MLFeaturesInfoDataSource.Impl(this.log, context), new DownloadService.Impl(this.log), context, this.keywordSpotterManager, this.log, this.remoteSettings, this.conversationStats);
    }

    private WatchTogetherPlayer createWatchTogetherPlayer(WatchTogetherListenerManager watchTogetherListenerManager, SignalingProvider signalingProvider) {
        final Call call = this.call;
        Objects.requireNonNull(call);
        return new WatchTogetherPlayerImpl(new WatchTogetherCommandExecutorImpl(signalingProvider, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return call.getMediaOptionsChangeVerifier();
            }
        }), watchTogetherListenerManager);
    }

    private FeedbackManager createFeedbackManager(FeedbackListenerManager feedbackListenerManager, SignalingProvider signalingProvider) {
        return new FeedbackManagerImpl(new FeedbackCommandsExecutorImpl(signalingProvider), feedbackListenerManager);
    }

    private AsrManager createAsrManager(AsrListenerManager asrListenerManager, ParticipantStore participantStore, SignalingProvider signalingProvider) {
        return new AsrManagerImpl(new AsrCommandsExecutorImpl(signalingProvider, participantStore), asrListenerManager);
    }

    private AsrOnlineManagerImpl createAsrOnlineManager(ParticipantStore participantStore) {
        return new AsrOnlineManagerImpl(new AsrOnlineCommandsExecutorImpl(new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$createAsrOnlineManager$5();
            }
        }, createSignalingProvider()), new AsrOnlineListenerManagerImpl(participantStore), new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.lambda$createAsrOnlineManager$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Call lambda$createAsrOnlineManager$5() {
        return this.call;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Call lambda$createAsrOnlineManager$6() {
        return this.call;
    }

    private ConversationFeatureManagerImpl createFeatureManager(SignalingProvider signalingProvider) {
        return new ConversationFeatureManagerImpl(new ConversationFeatureCommandExecutorImpl(signalingProvider), this.conversationFeatureListeners);
    }

    private InternalIdsResolver createInternalIdsResolver(ParticipantStore participantStore, IdMappingWrapper idMappingWrapper, IdsMapper idsMapper) {
        return new InternalIdsResolver(participantStore, idMappingWrapper, new InternalIdsResolver.ParticipantPrivateStateModifier() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda27
            @Override // ru.ok.android.externcalls.sdk.id.InternalIdsResolver.ParticipantPrivateStateModifier
            public final void setInternalId(ConversationParticipant conversationParticipant, CallParticipant.ParticipantId participantId) {
                conversationParticipant.setInternalId(participantId);
            }
        }, this.localIdMappings, idsMapper);
    }

    private ExternalIdsResolver createExternalIdsResolver(ParticipantStore participantStore, IdMappingWrapper idMappingWrapper, IdsMapper idsMapper) {
        final MultiEventListener multiEventListener = this.eventListener;
        Objects.requireNonNull(multiEventListener);
        ExternalIdsResolver.ExtraResolver extraResolver = new ExternalIdsResolver.ExtraResolver() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda22
            @Override // ru.ok.android.externcalls.sdk.id.ExternalIdsResolver.ExtraResolver
            public final ParticipantId onExternalByInternalResolution(ConversationParticipant conversationParticipant) {
                return multiEventListener.onExternalByInternalResolution(conversationParticipant);
            }
        };
        ExternalIdsResolver.ParticipantPrivateStateModifier participantPrivateStateModifier = new ExternalIdsResolver.ParticipantPrivateStateModifier() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda23
            @Override // ru.ok.android.externcalls.sdk.id.ExternalIdsResolver.ParticipantPrivateStateModifier
            public final void setExternalId(ConversationParticipant conversationParticipant, ParticipantId participantId) {
                conversationParticipant.setExternalId(participantId);
            }
        };
        LocalIdMappings localIdMappings = this.localIdMappings;
        if (idsMapper == null) {
            idsMapper = new InternalToExternalIdsMapper(this.apiService, this.log);
        }
        return new ExternalIdsResolver(participantStore, idMappingWrapper, extraResolver, participantPrivateStateModifier, localIdMappings, idsMapper);
    }

    private WaitingRoomParticipants createWaitingRoomParticipants(IdMappingWrapper idMappingWrapper, IdMappingResolver idMappingResolver, final ListenerImpl listenerImpl) {
        return new WaitingRoomParticipants(new WaitingRoomParticipants.Listener() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.3
            @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
            public void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
                listenerImpl.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
            }

            @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
            public void onMeInWaitingRoomChanged(boolean z) {
                listenerImpl.onMeInWaitingRoomChanged(z);
            }
        }, idMappingWrapper, idMappingResolver, this.log);
    }

    private StereoRoomManagerImpl createStereoRoomManager(SignalingProvider signalingProvider, IdMappingResolver idMappingResolver) {
        return new StereoRoomManagerImpl(this.log, this.store, idMappingResolver, new StereoRoomManagerImpl.GrantRolesRequest() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda19
        }, new StereoRoomCommandExecutorImpl(signalingProvider, this.log), this.idMappingWrapper, new StereoRoomListenerManagerImpl(), this.timeProvider);
    }

    void initAsConfJoin() {
        this.expectedChat = true;
    }

    void prepare(ConversationParams conversationParams, Consumer consumer, Consumer consumer2) {
        prepare(conversationParams, false, false, consumer, consumer2);
    }

    void prepare(ConversationParams conversationParams, final boolean z, final boolean z2, final Consumer consumer, final Consumer consumer2) {
        Single singleExecuteWithState = executeWithState(Conversation.State.None, Conversation.State.Preparing, createConversationPrepare(conversationParams), Prepare.PrepareParams.C0061Prepare.INSTANCE);
        io.reactivex.rxjava3.functions.Consumer consumer3 = new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$prepare$8(consumer2, z, z2, consumer, (Prepare.PrepareResult) obj);
            }
        };
        Objects.requireNonNull(consumer2);
        this.disposable.add(singleExecuteWithState.subscribe(consumer3, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                consumer2.accept((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$8(final Consumer consumer, boolean z, boolean z2, Consumer consumer2, Prepare.PrepareResult prepareResult) {
        Consumer consumer3 = new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda38
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$prepare$7(consumer, (Throwable) obj);
            }
        };
        if (this.conversationStart.isFastStartEnabled() || !hasNoInternalId(prepareResult, Boolean.valueOf(z), consumer3)) {
            ConversationParams conversationParams = prepareResult.getConversationParams();
            if (conversationParams == null && !this.isCaller) {
                consumer3.accept(new NullPointerException("Conversation parameters object MUST not be null for a not calling participant"));
                return;
            }
            if (this.isCaller) {
                runStartConversation(conversationParams, z, z2, consumer2, consumer3);
            } else if (this.expectedChat) {
                performConfroomJoin(conversationParams, consumer2, consumer3);
            } else {
                performConnect(conversationParams.endpoint, conversationParams.wtEndpoint, conversationParams, consumer2, consumer3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepare$7(Consumer consumer, Throwable th) {
        if (th instanceof CallTerminatingException) {
            CallTerminatingException callTerminatingException = (CallTerminatingException) th;
            reportCallFinish(callTerminatingException);
            Object cause = callTerminatingException.getCause();
            if (cause == null) {
                cause = new IllegalStateException(callTerminatingException.asString());
            }
            consumer.accept(cause);
            return;
        }
        consumer.accept(th);
    }

    private boolean hasNoInternalId(Prepare.PrepareResult prepareResult, Boolean bool, Consumer consumer) {
        ArrayList arrayList = new ArrayList(prepareResult.getUnresolvedParticipantIds());
        if (!arrayList.isEmpty()) {
            this.eventListener.onCallStartResolutionFailed(arrayList);
        }
        if (!bool.booleanValue()) {
            boolean z = !arrayList.isEmpty();
            int i = 0;
            for (ConversationParticipant conversationParticipant : this.store) {
                boolean zEquals = Objects.equals(conversationParticipant.getExternalId(), this.f4me.getExternalId());
                boolean z2 = conversationParticipant.getInternalId() != null;
                z &= !z2 || zEquals;
                i += (!z2 || zEquals) ? 0 : 1;
            }
            if (z) {
                consumer.accept(new CallFailedException("no call targets left"));
                return true;
            }
            if (i == 1) {
                Iterator it = this.store.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ConversationParticipant conversationParticipant2 = (ConversationParticipant) it.next();
                    if (conversationParticipant2.getInternalId() != null && !Objects.equals(conversationParticipant2.getExternalId(), this.f4me.getExternalId())) {
                        this.initialOpponent = conversationParticipant2;
                        break;
                    }
                }
            }
        }
        return false;
    }

    void prepareJoinByLink(final Consumer consumer, final Consumer consumer2) {
        this.disposable.add(executeWithState(Conversation.State.None, Conversation.State.Preparing, createConversationPrepare(null), new Prepare.PrepareParams.PrepareJoin(this.initialJoinLink, this.anonToken)).subscribe(new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda16
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$prepareJoinByLink$9(consumer2, consumer, (Prepare.PrepareResult) obj);
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda17
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$prepareJoinByLink$10(consumer2, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareJoinByLink$9(Consumer consumer, Consumer consumer2, Prepare.PrepareResult prepareResult) {
        ConversationParams conversationParams = prepareResult.getConversationParams();
        if (conversationParams == null) {
            consumer.accept(new NullPointerException("Conversation parameters object MUST not be null"));
            return;
        }
        this.forceRelayPolicy |= conversationParams.isP2PForbidden;
        performConnect(conversationParams.endpoint, conversationParams.wtEndpoint, conversationParams, consumer2, consumer);
        this.call.joinLink = this.initialJoinLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareJoinByLink$10(Consumer consumer, Throwable th) {
        reportCallFinish(new CallTerminatingException.Builder(Domain.SERVER, th).setSubDomain(SubDomain.API).build());
        consumer.accept(th);
    }

    private Single executeWithState(Conversation.State state, Conversation.State state2, Action action, ActionParams actionParams) {
        if (ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(this.state, state, state2)) {
            return action.execute(actionParams);
        }
        return Single.error(new IllegalStateException("State " + this.state.get() + " doesn't match wanted state " + state));
    }

    private void performConfroomJoin(final ConversationParams conversationParams, final Consumer consumer, final Consumer consumer2) {
        this.disposable.add(this.apiService.joinToConversation(this.cidProvider.getConversationId(), this.peerIdGenerator.generatePeerId(), this.startCallApiParams).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda47
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$performConfroomJoin$11(conversationParams, consumer, consumer2, (JoinConversation$Response) obj);
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda48
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                ConversationImpl.lambda$performConfroomJoin$12(consumer2, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConfroomJoin$11(ConversationParams conversationParams, Consumer consumer, Consumer consumer2, JoinConversation$Response joinConversation$Response) {
        this.forceRelayPolicy |= joinConversation$Response.getP2pForbidden();
        performConnect(joinConversation$Response.getEndpoint(), joinConversation$Response.getWtEndpoint(), conversationParams, consumer, consumer2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$performConfroomJoin$12(Consumer consumer, Throwable th) {
        consumer.accept(new CallTerminatingException.Builder(Domain.SERVER, th).setSubDomain(SubDomain.API).build());
    }

    private Disposable refreshParams(final Runnable runnable, final Consumer consumer) {
        return this.apiService.getConversationParams(this.anonToken, false, null).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda51
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$refreshParams$13(runnable, (ConversationParams) obj);
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda52
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                consumer.accept((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshParams$13(Runnable runnable, ConversationParams conversationParams) {
        this.conversationParams = conversationParams;
        this.prepared = true;
        runnable.run();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void init() {
        this.log.log("Conversation", "init called");
        doStartCall();
        this.call.onUserAnswered();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public String getJoinLink() {
        String str = this.call.joinLink;
        if (str != null) {
            return str;
        }
        CallInfo callInfo = this.callInfo;
        return callInfo != null ? callInfo.joinLink : this.initialJoinLink;
    }

    private void runStartConversation(final ConversationParams conversationParams, boolean z, boolean z2, final Consumer consumer, final Consumer consumer2) {
        if (isDestroyed()) {
            return;
        }
        this.disposable.add(this.conversationStart.execute(new ConversationStart.Params(conversationParams, z, this.initialOpponent, this.startCallApiParams)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda42
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$runStartConversation$15(consumer2, conversationParams, consumer, (ConversationStart.Result) obj);
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda43
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$runStartConversation$16(consumer2, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runStartConversation$15(Consumer consumer, ConversationParams conversationParams, Consumer consumer2, ConversationStart.Result result) {
        String str;
        CallInfo callInfo = result.getCallInfo();
        this.callInfo = callInfo;
        boolean z = true;
        this.wantsApiHangup = true;
        if (!callInfo.isConcurrent && ((str = callInfo.id) == null || str.equals(this.cidProvider.getConversationId()))) {
            z = false;
        }
        this.isConcurrentByApi = z;
        this.forceRelayPolicy |= callInfo.isP2PForbidden;
        String str2 = callInfo.id;
        if (str2 != null) {
            CidExtKt.update(this.cidProvider, str2);
        }
        String str3 = callInfo.endpoint;
        String str4 = callInfo.wtEndpoint;
        if (str3 == null && (!isWebTransportEnabled() || str4 == null)) {
            consumer.accept(new IllegalStateException("couldn't create call endpoint is null"));
            return;
        }
        if (conversationParams == null) {
            conversationParams = callInfo.toParams();
        }
        performConnect(str3, str4, conversationParams, consumer2, consumer);
        this.call.joinLink = callInfo.joinLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runStartConversation$16(Consumer consumer, Throwable th) {
        th.getClass();
        if (th instanceof FastStartException) {
            consumer.accept(new CallTerminatingException.Builder(Domain.EXTERNAL, th).setSubDomain(SubDomain.START).build());
            return;
        }
        if (th instanceof IOException) {
            consumer.accept(new CallTerminatingException.Builder(Domain.NETWORK, th).build());
            return;
        }
        if (th instanceof ApiInvocationException) {
            ApiInvocationException apiInvocationException = (ApiInvocationException) th;
            int errorCode = apiInvocationException.getErrorCode();
            if (errorCode != 1104 && errorCode != 1114) {
                if (errorCode == 2) {
                    consumer.accept(new CallTerminatingException.Builder(Domain.SERVER, new ServiceUnavailableException()).setSubDomain(SubDomain.API).setCode(errorCode).build());
                    return;
                } else {
                    consumer.accept(new CallTerminatingException.Builder(Domain.SERVER, th).setSubDomain(SubDomain.API).setCode(errorCode).build());
                    return;
                }
            }
            ExternErrorParser.ErrorDescription errorDescription = new ExternErrorParser(this.log).parse(apiInvocationException);
            if (errorDescription.getErrorCode() != 0) {
                errorDescription.getErrorCode();
            }
            consumer.accept(new CallTerminatingException.Builder(Domain.EXTERNAL, new ExternApiException("external service failed", apiInvocationException, errorDescription.getErrorCode(), errorDescription.getExtendedError()), errorDescription.getExtendedError()).setSubDomain(SubDomain.API).setCode(errorDescription.getErrorCode()).build());
            return;
        }
        consumer.accept(new CallTerminatingException.Builder(Domain.SERVER, th).setSubDomain(SubDomain.API).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportCallFinish(CallTerminatingException callTerminatingException) {
        if (this.experiments.isNewCallFinishStatEnabled() || this.experiments.isNewSignalingErrorsStatEnabled()) {
            ConversationEndReason error = callTerminatingException != null ? new ConversationEndReason.Error(callTerminatingException) : this.call.callEndInfoHolder.getReason();
            this.conversationStats.callFinish.onCallFinished(error, this.rateManager.getRateHints(), error instanceof ConversationEndReason.Error ? ((ConversationEndReason.Error) error).reasonAsStatString() : null, this.isCaller);
        }
    }

    private void doStartCall() {
        synchronized (this.stateTransitionLock) {
            try {
                if (isDestroyed()) {
                    this.log.log("Conversation", "attempted to continue init after release, ignoring");
                    return;
                }
                assertPrepared();
                ConversationParticipant conversationParticipant = this.initialOpponent;
                if (conversationParticipant != null && conversationParticipant.getInternalId() != null) {
                    ConversationParticipant conversationParticipant2 = this.initialOpponent;
                    conversationParticipant2.setCallParticipant(this.call.getParticipant(conversationParticipant2.getInternalId()), this.localIdMappings);
                }
                this.call.setVideoRendererSource(this.videoRendererProvider);
                if (!this.isCaller) {
                    this.call.onUserAnswered();
                }
                this.inited = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void performConnect(String str, String str2, ConversationParams conversationParams, final Consumer consumer, Consumer consumer2) {
        String str3;
        synchronized (this.stateTransitionLock) {
            try {
                if (isDestroyed()) {
                    return;
                }
                if (conversationParams == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("No conversation parameters in performConnect()");
                    this.log.reportException("Conversation", "An attempt to connect without conversation parameters", illegalStateException);
                    consumer2.accept(illegalStateException);
                    return;
                }
                if (this.startCallApiParams.isMultipleDevicesEnabled()) {
                    this.f4me.setDeviceIndex(conversationParams.deviceIndex, this.localIdMappings);
                    this.store.updateMe(this.f4me);
                }
                this.conversationParams = conversationParams;
                AtomicReference atomicReference = this.state;
                Conversation.State state = Conversation.State.Preparing;
                if (!ByteQuadsCanonicalizer$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, state, Conversation.State.Starting)) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Wrong state within performConnect(): " + this.state.get() + " expected state is " + state);
                    this.log.reportException("Conversation", "An attempt to connect while conversation not in preparing state", illegalStateException2);
                    consumer2.accept(illegalStateException2);
                    return;
                }
                this.conversationStats.startedStat.onConversationStarted();
                CallParticipant callParticipant = this.f4me.getCallParticipant();
                callParticipant.updateId(this.f4me.getInternalId());
                if (this.isCaller || this.expectedChat) {
                    callParticipant.setCallAccepted();
                }
                ConversationParticipant conversationParticipant = this.initialOpponent;
                if (conversationParticipant != null && conversationParticipant.getInternalId() != null) {
                    this.call.updateParticipantInfo(this.initialOpponent.getInternalId());
                }
                if (this.isConcurrentByApi) {
                    this.call.setConcurrent(true);
                }
                this.listenerProxy.unlock();
                this.call.setCustomDataListener(this.listener);
                subscribeCallListeners();
                setupSessionRoomWatchTogetherHandler(this.call);
                setupSessionRoomHandHandler(this.call);
                this.call.setRecordErrorConsumer(new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda29
                    @Override // ru.ok.android.webrtc.utils.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$performConnect$17((String) obj);
                    }
                });
                String strValueOf = this.f4me.getInternalId() != null ? String.valueOf(this.f4me.getInternalId().id) : null;
                Runnable runnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda30
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$performConnect$19();
                    }
                };
                final boolean zIsTokenInvalidationEnabled = this.experiments.isTokenInvalidationEnabled();
                if (zIsTokenInvalidationEnabled) {
                    str3 = conversationParams.token + "_";
                } else {
                    str3 = conversationParams.token;
                }
                EndpointParameters.Builder protocolVersion = new EndpointParameters.Builder().setConversationId(this.cidProvider.getConversationId()).setToken(str3).setUserId(strValueOf).setDeviceIdx(conversationParams.deviceIndex).setAppVersion(this.version).setPeerid(null).setClientType(this.startCallApiParams.getClientType()).setCapabilities(this.clientCapabilities.getHexValueString()).setIspAsNo(conversationParams.ispAsNo).setIspAsOrg(conversationParams.ispAsOrg).setLocCc(conversationParams.locCc).setLocReg(conversationParams.locReg).setLocale(this.locale).setProtocolVersion(this.startCallApiParams.isMultipleDevicesEnabled() ? 6 : 5);
                String str4 = this.isCaller ? "caller" : this.expectedChat ? "join_call" : "incoming";
                try {
                    if (isWebTransportEnabled()) {
                        this.log.log("Conversation", "WebTransport is enabled and available, use fallback aware signaling transport adapter");
                        final SignalingTransportBuilder signalingTransportBuilder = new SignalingTransportBuilder(protocolVersion, str2, str, this.callParams, runnable, this.executorService, this.conversationStats, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return this.f$0.lambda$performConnect$20(zIsTokenInvalidationEnabled);
                            }
                        }, this.logConfiguration, this.log, this.timeProvider);
                        this.signalingTransport = new SignalingTransportAdapter.Builder(new Function1() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return signalingTransportBuilder.build((SignalingTransportAdapter.Params) obj);
                            }
                        }).build();
                    } else {
                        this.signalingTransport = new WSSignaling.Builder().setTimeoutMS(this.callParams.getTimeouts().getSignalingMaxRetryTimeout()).setReconnectTimeoutAction(runnable).setSignalingStat(this.conversationStats.wsSignalingStat).setExecutor(this.executorService).setLog(this.log).setTimeProvider(this.timeProvider).setLogConfiguration(this.logConfiguration).setServerPingTimeoutMs(this.callParams.getTimeouts().getSignalingPingTimeout()).setFastRecoverEnabled(this.callParams.isFastRecoverEnabled()).setEndpointParameters(protocolVersion.setEndpointBaseUrl(str).build()).setIsReplaceParametersInEndpointEnabled(zIsTokenInvalidationEnabled || this.conversationStart.isFastStartEnabled()).setIsSummaryStatsEnabled(this.callParams.getExperiments().isSummaryStatsEnabled()).setIsSignalingLogThrottlingEnabled(this.callParams.getExperiments().isSignalingLogThrottlingEnabled()).build();
                    }
                    Call.OnConnectedListener onConnectedListener = new Call.OnConnectedListener() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda33
                        @Override // ru.ok.android.webrtc.Call.OnConnectedListener
                        public final void onConnected(Call call) {
                            this.f$0.lambda$performConnect$21(consumer, call);
                        }
                    };
                    this.call.setPeerConnectionEventListener(new Call.PeerConnectionEventListener() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.4
                        @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
                        public void onIceRestart() {
                            ConversationImpl.this.conversationStats.iceRestartStat.onIceRestart();
                        }

                        @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
                        public void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) throws JSONException {
                            ConversationImpl.this.conversationStats.iceCandidatePairChangedStat.onSelectedCandidatePairChanged(candidatePairChangeEvent);
                        }

                        @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
                        public void onPeerConnectionStateChanged(PeerConnection.PeerConnectionState peerConnectionState) {
                            ConversationImpl.this.conversationStats.peerConnectionStateChangedStat.onStateChanged(peerConnectionState);
                        }

                        @Override // ru.ok.android.webrtc.Call.PeerConnectionEventListener
                        public void onNegotiationError(NegotiationError negotiationError) throws JSONException {
                            ConversationImpl.this.conversationStats.negotiationErrorStat.onError(negotiationError);
                        }
                    });
                    this.call.init(this.signalingTransport, conversationParams.stunTurnServers, str4, this.hotStart);
                    this.waitingRoomParticipants.setCall(this.call);
                    this.wantsApiHangup = true;
                    this.prepared = true;
                    this.state.set(Conversation.State.Connecting);
                    this.call.setConnectionListener(onConnectedListener);
                } catch (Throwable th) {
                    this.log.logException("Conversation", "Can't connect conversation", th);
                    reportCallFinish(new CallTerminatingException.Builder(Domain.SERVER, th).build());
                    consumer2.accept(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConnect$17(String str) {
        this.recordManager.onRecordError(new CallRecordListener.RecordErrorInfo(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConnect$19() {
        this.mainThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda44
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$performConnect$18();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConnect$18() {
        if (this.listener.listener != null) {
            hangup(new HangupParameters.Builder().setReason(HangupReason.TIMEOUT).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$performConnect$20(boolean z) {
        return Boolean.valueOf(z || this.conversationStart.isFastStartEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performConnect$21(Consumer consumer, Call call) {
        this.conversationStats.connectedToSignalingStat.onConnectedToSignaling();
        this.isConcurrent = call.isConcurrent();
        this.state.getAndSet(Conversation.State.Connected);
        this.stat.log(ExtLogger.simpleBuilderAny("callForceRelay").setCustom("vcid", this.cidProvider.getConversationId()).setCustom("param", this.forceRelayPolicy ? "1" : CommonUrlParts.Values.FALSE_INTEGER).build());
        if (consumer != null) {
            consumer.accept(this);
        }
        call.setConnectionListener(null);
    }

    private void setupSessionRoomWatchTogetherHandler(Call call) {
        call.getCallListenersCollection().addSessionRoomListener(this.sessionRoomWatchTogetherHandler);
    }

    private void setupSessionRoomHandHandler(Call call) {
        call.getCallListenersCollection().addSessionRoomListener(this.sessionRoomParticipantStatesHandler);
        call.getCallListenersCollection().addActiveSessionRoomParticipantsListener(this.sessionRoomParticipantStatesHandler);
    }

    private void subscribeCallListeners() {
        this.call.getCallListenersCollection().addFingerprintListener(this.listener);
        this.call.getCallListenersCollection().addNetworkStatusListener(this.listener);
        this.call.getCallListenersCollection().addParticipantsListener(this.participantsUpdater);
        this.call.getCallListenersCollection().addActiveSessionRoomParticipantsListener(this.participantsUpdater);
        this.call.getCallListenersCollection().addSessionRoomListener(this.participantsUpdater);
        this.call.getCallListenersCollection().addSessionRoomListener(this.sessionRoomManager);
        this.call.getCallListenersCollection().addSessionRoomListener(this.recordManager);
        this.call.getCallListenersCollection().addSessionRoomListener(this.asrListenerManager);
        this.call.getCallListenersCollection().addRecordListener(this.recordManager);
        this.call.getCallListenersCollection().addFeedbackListener(this.feedbackListenerManager);
        this.call.getCallListenersCollection().addAsrListener(this.asrListenerManager);
        this.call.getCallListenersCollection().addParticipantStateListener(this.listener);
        this.call.getCallListenersCollection().addAsrOnlineListener(this.asrOnlineManager);
        this.call.getCallListenersCollection().addContactCallListener(this.contactCallManager);
        this.call.getCallListenersCollection().addCallShouldRateListener(this.listener);
        this.call.getCallListenersCollection().addCallOptionChangedListener(this.listener);
        this.call.getCallListenersCollection().addWaitingRoomListener(this.waitingRoomParticipants);
        this.call.getCallListenersCollection().addWaitingRoomListener(this.stereoRoomManager);
        this.call.getCallListenersCollection().addUrlSharingListener(this.urlSharingListenerManager);
        this.call.getCallListenersCollection().addSessionRoomListener(this.urlSharingListenerManager);
        this.call.getCallListenersCollection().addChatListener(this.chatListenerManager);
        this.call.getCallListenersCollection().addMediaMuteListener(this.mediaMuteListenerManager);
        this.call.getCallListenersCollection().addStatsListener(this.mediaConnectionManager);
        this.call.getCallListenersCollection().addRtcStatsListener(this.statMonitor);
        this.call.getCallListenersCollection().addTopologyUpgradeStatEventListener(this.topologyUpgradeStatEventListener);
    }

    private ClientCapabilities configureSignalingCapabilities(ConversationParticipant conversationParticipant, ClientCapabilities clientCapabilities) {
        if (clientCapabilities == null) {
            clientCapabilities = new ClientCapabilities(ClientCapabilities.Capability.SCREEN_TRACK_PRODUCER, ClientCapabilities.Capability.SCREEN_TRACK_CONSUMER, ClientCapabilities.Capability.ADMIN_MUTE_NOTIFY, ClientCapabilities.Capability.WATCH_MOVIE, ClientCapabilities.Capability.CALL_TO_CONTACTS, ClientCapabilities.Capability.ADD_PARTICIPANT, ClientCapabilities.Capability.USE_P2P_RELAY);
        }
        ClientCapabilities clientCapabilities2 = clientCapabilities.set(ClientCapabilities.Capability.VIDEO_TRACKS, this.callParams.isVideoTracksCountEnabled()).set(ClientCapabilities.Capability.WAITING_HALL, this.callParams.isWaitingRoomActivated()).set(ClientCapabilities.Capability.FILTER_DEFAULTS, this.callParams.isSignalingDefaultValuesFilteringEnabled()).set(ClientCapabilities.Capability.SESSION_ROOMS, this.callParams.isSessionRoomsFeatureEnabled()).set(ClientCapabilities.Capability.VMOJI, this.animojiDataSupplier.enabled()).set(ClientCapabilities.Capability.AUDIENCE_MODE, this.callParams.isAudienceModeEnabled());
        conversationParticipant.setCapabilities(clientCapabilities2);
        return clientCapabilities2;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public String getConversationId() {
        return this.cidProvider.getConversationId();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void connect() {
        assertInited();
        this.call.connectIfReady();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void removeEventsListener(ConversationEventsListener conversationEventsListener) {
        this.eventListener.remove(conversationEventsListener);
    }

    public boolean isWaitingRoomEnabled() {
        return this.call.isWaitingRoomEnabled();
    }

    public boolean isAdminHere() {
        return this.call.isAdminHere();
    }

    public boolean isFeedbackEnabled() {
        return this.call.isFeedbackEnabled();
    }

    public boolean isRecurring() {
        return this.call.isRecurring();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void hangup(HangupParameters hangupParameters) {
        this.call.hangup(hangupParameters);
        this.wasHungUp = true;
        reportCallFinish(this.call.callFinishReason);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ConversationParticipant getMe() {
        return this.f4me;
    }

    private void assertInited() {
        if (!this.inited) {
            throw new IllegalStateException("Conversation not initialized");
        }
        if (isDestroyed()) {
            throw new IllegalStateException("Conversation already destroyed");
        }
    }

    private void assertPrepared() {
        if (!this.prepared) {
            throw new IllegalStateException("Conversation not ready");
        }
        if (isDestroyed()) {
            throw new IllegalStateException("Conversation already destroyed");
        }
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ParticipantCollection getParticipants() {
        return this.store;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void release() {
        SupportedCodecsStatistics.tryToReport(this.apiService, this.preferencesHelper, this.log);
        ThreadUtils.INSTANCE.assertMainThreadSafe();
        this.rateManager.logHints();
        this.disposable.clear();
        this.waitingRoomParticipants.release();
        this.participantStatesManager.release();
        this.mediaConnectionManager.release();
        this.rateManager.release();
        this.remoteSettings.release();
        this.executionTimeInterceptor.release();
        this.keywordSpotterManager.release();
        P2pRelaySwitchTrigger p2pRelaySwitchTrigger = this.p2pRelaySwitchTrigger;
        if (p2pRelaySwitchTrigger != null) {
            p2pRelaySwitchTrigger.release();
        }
        synchronized (this.stateTransitionLock) {
            try {
                if (this.wantsApiHangup && this.wasHungUp) {
                    HangupReason hangupReason = this.call.rejectReason;
                    if (hangupReason == null) {
                        hangupReason = HangupReason.CANCELED;
                    }
                    this.creator.hangup(hangupReason, this.cidProvider.getConversationId(), this.anonToken);
                }
                this.call.setCustomDataListener(null);
                this.call.setRecordErrorConsumer(null);
                this.call.removeEventListener(this.listener);
                this.call.removeAudioSampleCallback(this.audioSampleEnergyCalculator);
                this.call.destroy("release", null);
                this.state.set(Conversation.State.Finished);
                this.listener.release();
                this.eventListener.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSignaling() {
        this.disposable.add(refreshParams(new Runnable() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.onSignalingRefresh();
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda50
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSignalingRefresh() {
        Signaling.Transport transport;
        ConversationParams conversationParams;
        if (this.call.isDestroyed() || (transport = this.signalingTransport) == null || (conversationParams = this.conversationParams) == null) {
            return;
        }
        transport.restart(conversationParams.token);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void addParticipants(Collection collection, final Boolean bool, final boolean z, final Function1 function1, final Function1 function12) {
        if (!this.experiments.isAddParticipantsByExternalIdEnabled()) {
            withInternalIds(collection, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda3
                @Override // ru.ok.android.webrtc.utils.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$addParticipants$29(bool, z, function1, function12, (Collection) obj);
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ParticipantId participantId = (ParticipantId) it.next();
            arrayList.add(new CallExternalId(participantId.id, participantId.isAnon ? CallExternalId.Type.ANONYM : CallExternalId.Type.VK, participantId.deviceIndex));
        }
        this.addParticipantsCommands.addParticipantsExtIds(arrayList, bool, z, function1, function12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addParticipants$29(Boolean bool, boolean z, Function1 function1, Function1 function12, Collection collection) {
        this.addParticipantsCommands.addParticipants(collection, bool, z, function1, function12);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void removeParticipant(ParticipantId participantId, final boolean z) {
        withInternalId(participantId, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$removeParticipant$30(z, (CallParticipant.ParticipantId) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeParticipant$30(boolean z, CallParticipant.ParticipantId participantId) {
        this.call.removeParticipant(participantId, z);
    }

    private void withInternalId(ParticipantId participantId, Consumer consumer) {
        withInternalId(participantId, consumer, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void withInternalId(final ParticipantId participantId, final Consumer consumer, Runnable runnable) {
        CallParticipant.ParticipantId byExternal = this.idMappingWrapper.getByExternal(participantId);
        if (byExternal == null) {
            final MappingContext mappingContext = new MappingContext(this.log, this.callParams.getExperiments().isIdsMappersLoggingEnabled());
            executeOnBg(new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f$0.lambda$withInternalId$32(participantId, mappingContext);
                }
            }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda21
                @Override // ru.ok.android.webrtc.utils.Consumer
                public final void accept(Object obj) {
                    ConversationImpl.lambda$withInternalId$33(participantId, consumer, (Map) obj);
                }
            }, runnable);
            return;
        }
        try {
            consumer.accept(byExternal);
        } catch (Exception e) {
            if (runnable != null) {
                runnable.run();
            }
            this.log.reportException("Conversation", "unable to use internal id", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$withInternalId$32(ParticipantId participantId, MappingContext mappingContext) {
        return this.internalIdsMapper.map(Collections.singleton(participantId), mappingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$withInternalId$33(ParticipantId participantId, Consumer consumer, Map map) {
        CallParticipant.ParticipantId participantId2 = (CallParticipant.ParticipantId) map.get(participantId);
        if (participantId2 != null) {
            consumer.accept(participantId2);
        }
    }

    private void withInternalIds(Collection collection, final Consumer consumer) {
        final ArrayList arrayList = new ArrayList(collection.size());
        final ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ParticipantId participantId = (ParticipantId) it.next();
            CallParticipant.ParticipantId byExternal = this.idMappingWrapper.getByExternal(participantId);
            if (byExternal == null) {
                arrayList.add(participantId);
            } else {
                arrayList2.add(byExternal);
            }
        }
        if (!arrayList.isEmpty()) {
            final MappingContext mappingContext = new MappingContext(this.log, this.callParams.getExperiments().isIdsMappersLoggingEnabled());
            executeOnBg(new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f$0.lambda$withInternalIds$34(arrayList, mappingContext);
                }
            }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda26
                @Override // ru.ok.android.webrtc.utils.Consumer
                public final void accept(Object obj) {
                    ConversationImpl.lambda$withInternalIds$35(consumer, arrayList2, (Map) obj);
                }
            }, null);
        } else if (consumer != null) {
            try {
                consumer.accept(arrayList2);
            } catch (Exception e) {
                this.log.reportException("Conversation", "unable to use internal id", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$withInternalIds$34(ArrayList arrayList, MappingContext mappingContext) {
        return this.internalIdsMapper.map(arrayList, mappingContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$withInternalIds$35(Consumer consumer, ArrayList arrayList, Map map) {
        if (consumer != null) {
            arrayList.addAll(map.values());
            consumer.accept(arrayList);
        }
    }

    private void executeOnBg(Function0 function0, Consumer consumer, Runnable runnable) {
        this.disposable.add(CallsThreadUtilsKt.executeOnIoThread(function0, consumer, runnable));
    }

    public AudioProcessor getAudioLevel(ConversationParticipant conversationParticipant) {
        if (this.f4me == conversationParticipant) {
            return this.audioSampleEnergyCalculator.getProcessor();
        }
        MediaStat participantMediaStat = this.call.getParticipantMediaStat(conversationParticipant.getCallParticipant());
        if (participantMediaStat == null) {
            return null;
        }
        return participantMediaStat.audioProcessor;
    }

    public float getAdjustedAudioLevel(ConversationParticipant conversationParticipant) {
        AudioProcessor audioLevel = getAudioLevel(conversationParticipant);
        if (audioLevel == null) {
            return 0.0f;
        }
        float averageAudioLevel = audioLevel.getAverageAudioLevel();
        if (conversationParticipant == this.f4me) {
            averageAudioLevel *= 5.0f;
        }
        if (averageAudioLevel < 1000.0f) {
            return 0.0f;
        }
        if (averageAudioLevel > 10000.0f) {
            return 1.0f;
        }
        return averageAudioLevel / 9000.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveUnknownExternals() {
        resolveExternalsByInternalsIds(this.externalIdsResolver.collectExternalIdResolutionCandidates(), new Runnable() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.reportIfApplicable();
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveExternalsByInternalsIds(List list, final Runnable runnable, final Runnable runnable2) {
        if (list.isEmpty()) {
            runnable.run();
            return;
        }
        Completable completableObserveOn = this.externalIdsResolver.resolveIds(list, new MappingContext(this.log, this.callParams.getExperiments().isIdsMappersLoggingEnabled())).observeOn(AndroidSchedulers.mainThread());
        Objects.requireNonNull(runnable);
        this.disposable.add(completableObserveOn.subscribe(new io.reactivex.rxjava3.functions.Action() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda45
            @Override // io.reactivex.rxjava3.functions.Action
            public final void run() {
                runnable.run();
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda46
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$resolveExternalsByInternalsIds$38(runnable2, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveExternalsByInternalsIds$38(Runnable runnable, Throwable th) {
        if (runnable != null) {
            runnable.run();
        }
        this.log.reportException("Conversation", "failed to get mapping", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportIfApplicable() {
        ArrayList arrayList = new ArrayList();
        for (ConversationParticipant conversationParticipant : this.store) {
            if (!conversationParticipant.isReported() && conversationParticipant.getExternalId() != null && this.listener.listener != null) {
                conversationParticipant.setReported(true);
                arrayList.add(conversationParticipant);
                this.store.addToActiveSessionRoom(conversationParticipant);
            }
        }
        if (this.listener.listener == null || arrayList.isEmpty()) {
            return;
        }
        this.listener.listener.onParticipantsAdded(arrayList);
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isPrepared() {
        return this.prepared;
    }

    public String getDestroyReason() {
        return this.call.getDestroyReason();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public void setMuteState(ParticipantId participantId, final boolean z) {
        final Signaling signaling = this.call.getSignaling();
        if (signaling != null) {
            withInternalId(participantId, new Consumer() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda4
                @Override // ru.ok.android.webrtc.utils.Consumer
                public final void accept(Object obj) {
                    ConversationImpl.lambda$setMuteState$39(signaling, z, (CallParticipant.ParticipantId) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setMuteState$39(Signaling signaling, boolean z, CallParticipant.ParticipantId participantId) {
        signaling.send(SignalingProtocol.createSwitchMicro(participantId, z));
    }

    private class ListenerImpl implements Call.EventListener, Call.CustomDataListener, CallFingerprintListener, CallNetworkStatusListener, CallParticipantStateListener, WaitingRoomParticipants.Listener, ShouldRateCallListener, CallOptionChangedListener {
        private boolean callAcceptedFired;
        private boolean callAcceptedForwarded;
        private ConversationEventsListener listener;

        public ListenerImpl(ConversationEventsListener conversationEventsListener) {
            this.listener = conversationEventsListener;
        }

        @Override // ru.ok.android.webrtc.Call.EventListener
        public void onEvent(Call call, CallEvents callEvents, Object obj) {
            ConversationImpl.this.log.log("Conversation", "EVENT: " + callEvents);
            if (this.listener != null) {
                switch (AnonymousClass6.$SwitchMap$ru$ok$android$webrtc$CallEvents[callEvents.ordinal()]) {
                    case 1:
                    case 2:
                        handleHangup(call, obj);
                        break;
                    case 3:
                        this.listener.onLocalMediaChanged();
                        break;
                    case 4:
                        this.listener.onOpponentMediaChanged();
                        break;
                    case 5:
                        this.listener.onCallEnded(new ConversationEventsListener.CallEndInfo(HangupReason.CANCELED, Collections.emptySet(), null));
                        call.callEndInfoHolder.setReason(ConversationEndReason.AcceptedOnAnotherDevice.INSTANCE);
                        this.listener.onCallEnded(new ConversationEndInfo(call.callEndInfoHolder.getReason()));
                        ConversationImpl.this.conversationStats.wsSignalingStat.onCallFinished();
                        break;
                    case 6:
                        this.listener.onMicrophoneForciblyMuted();
                        break;
                    case 7:
                        ConversationImpl.this.mediaConnectionManager.onIceDisconnected();
                        ConversationImpl.this.conversationStats.reconnectStat.onDisconnected();
                        this.listener.onDisconnected();
                        break;
                    case 8:
                        this.listener.onCameraChanged();
                        break;
                    case 9:
                        handleCallAccepted();
                        break;
                    case 10:
                        ConversationImpl.this.mediaConnectionManager.onIceConnected();
                        ConversationImpl.this.conversationStats.reconnectStat.onConnected();
                        this.listener.onConnected();
                        if (!ConversationImpl.this.audioSampleEnergyCalculatorRegistered) {
                            ConversationImpl.this.audioSampleEnergyCalculatorRegistered = true;
                            call.registerAudioSampleCallback(ConversationImpl.this.audioSampleEnergyCalculator, ConversationImpl.this.audioLevelFrequencyMs);
                        }
                        break;
                    case 11:
                        this.listener.onOpponentRegistered();
                        break;
                    case 12:
                        this.listener.onDestroyed(ConversationImpl.this.getDestroyReason());
                        this.listener.onDestroyed(new ConversationDestroyedInfo(call.callEndInfoHolder.getReason()));
                        ConversationImpl.this.idMappingWrapper.scheduleWriteCacheToDisk();
                        if (ConversationImpl.this.experiments.isNewSignalingErrorsStatEnabled()) {
                            ConversationImpl.this.reportCallFinish(call.callFinishReason);
                        } else {
                            ConversationImpl.this.conversationStats.callFinish.onCallFinished(call.callEndInfoHolder.getReason(), ConversationImpl.this.rateManager.getRateHints(), null, ConversationImpl.this.isCaller);
                        }
                        ConversationImpl.this.conversationStats.wsSignalingStat.onCallFinished();
                        break;
                    case 13:
                        ConversationImpl.this.resetSignaling();
                        break;
                    case 14:
                        call.setMuted(true);
                        this.listener.onMicChanged(true);
                        break;
                    case 15:
                        call.setMuted(false);
                        this.listener.onMicChanged(false);
                        break;
                    case 16:
                        this.listener.onCallSignalingConnected();
                        break;
                    case 17:
                        if (obj instanceof CallParticipant) {
                            handleRolesChanged((CallParticipant) obj);
                        }
                        break;
                    case 18:
                        if (obj instanceof Set) {
                            Iterator it = ((Set) obj).iterator();
                            while (it.hasNext()) {
                                handleRolesChanged((CallParticipant) it.next());
                            }
                        }
                        break;
                    case 19:
                        if (obj instanceof MuteState) {
                            handleMuteParticipant((MuteState) obj);
                        }
                        break;
                    case 20:
                    case 21:
                        CallParticipant.ParticipantId participantId = obj instanceof CallParticipant.ParticipantId ? (CallParticipant.ParticipantId) obj : null;
                        this.listener.onPinChanged(participantId != null ? ConversationImpl.this.store.getByInternal(participantId) : null, callEvents == CallEvents.PIN_PARTICIPANT_INITIATOR);
                        break;
                    case 23:
                        if ((obj instanceof Long) && ConversationImpl.this.chatStateListener != null) {
                            ConversationImpl.this.chatStateListener.onChatCreated(((Long) obj).longValue());
                            break;
                        }
                        break;
                    case 24:
                        if ((obj instanceof Long) && ConversationImpl.this.chatStateListener != null) {
                            ConversationImpl.this.chatStateListener.onChatUpdated(((Long) obj).longValue());
                            break;
                        }
                        break;
                    case 25:
                        if (obj instanceof MuteState) {
                            handleMuteStateInitialized((MuteState) obj);
                        }
                        break;
                    case 26:
                        this.listener.onMigratedToServerTopology();
                        ConversationImpl.this.asrOnlineManager.onMigratedToServerCallTopology();
                        break;
                    case 27:
                        if (obj instanceof String) {
                            this.listener.onJoinLinkUpdated((String) obj);
                        }
                        break;
                    case 28:
                        if (obj instanceof MovieStartInfo) {
                            ConversationImpl.this.watchTogetherListenerManager.onVideoStarted((MovieStartInfo) obj);
                        }
                        break;
                    case 29:
                        if (obj instanceof MovieStateUpdates) {
                            ConversationImpl.this.watchTogetherListenerManager.onVideoStatesUpdatedChanged((MovieStateUpdates) obj);
                        }
                        break;
                    case 30:
                        if (obj instanceof MovieStopInfo) {
                            ConversationImpl.this.watchTogetherListenerManager.onVideoStopped((MovieStopInfo) obj);
                        }
                        break;
                    case 31:
                        if (obj instanceof CallFeatureSetChangedEvent) {
                            ConversationImpl.this.conversationFeatureListeners.onFeatureSetChanged((CallFeatureSetChangedEvent) obj);
                        }
                        break;
                    case 32:
                        if (obj instanceof CallFeaturesPerRoleChangedEvent) {
                            ConversationImpl.this.conversationFeatureListeners.onFeaturesPerRoleChanged((CallFeaturesPerRoleChangedEvent) obj);
                        }
                        break;
                    case 33:
                        if (obj instanceof SignalingErrors$CallIsUnfeasibleError) {
                            this.listener.onCallIsUnfeasibleError((SignalingErrors$CallIsUnfeasibleError) obj);
                        }
                        break;
                }
            }
        }

        private void handleCallAccepted() {
            if (!this.callAcceptedForwarded && (!ConversationImpl.this.isCaller || this.callAcceptedFired)) {
                this.listener.onCallAccepted();
                maybeInitP2PRelaySwitchTrigger();
                this.callAcceptedForwarded = true;
            }
            this.callAcceptedFired = true;
            this.listener.onCallAcceptedForAll();
        }

        private void maybeInitP2PRelaySwitchTrigger() {
            if (ConversationImpl.this.experiments.getUseP2PRelayEnabled()) {
                if ((!ConversationImpl.this.experiments.getConsiderP2PRelayCapabilityEnabled() || canOpponentsUseP2PRelay()) && ConversationImpl.this.isCaller && ConversationImpl.this.call.topologyIdentity() == Topology.DIRECT) {
                    P2PRelaySwitchConfigProviderImpl p2PRelaySwitchConfigProviderImpl = new P2PRelaySwitchConfigProviderImpl(ConversationImpl.this.remoteSettings, ConversationImpl.this.log);
                    ConversationImpl conversationImpl = ConversationImpl.this;
                    StatMonitor statMonitor = ConversationImpl.this.statMonitor;
                    RTCLog rTCLog = ConversationImpl.this.log;
                    final Call call = ConversationImpl.this.call;
                    Objects.requireNonNull(call);
                    conversationImpl.p2pRelaySwitchTrigger = new P2pRelaySwitchTrigger(statMonitor, rTCLog, new Function0() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$ListenerImpl$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return call.forceP2PRelay();
                        }
                    }, ConversationImpl.this.conversationStats, p2PRelaySwitchConfigProviderImpl);
                }
            }
        }

        private boolean canOpponentsUseP2PRelay() {
            Iterator it = ConversationImpl.this.store.getParticipants().iterator();
            while (it.hasNext()) {
                if (!((ConversationParticipant) it.next()).getCapabilities().has(ClientCapabilities.Capability.USE_P2P_RELAY)) {
                    return false;
                }
            }
            return true;
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onAnonJoinForbiddenChanged() {
            this.listener.onAnonJoinForbiddenChanged(ConversationImpl.this.isAnonJoinForbidden());
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onRecurringChanged() {
            this.listener.onRecurringChanged(ConversationImpl.this.isRecurring());
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onFeedbackEnabledChanged() {
            ConversationImpl.this.feedbackListenerManager.onFeedbackEnabledChanged(ConversationImpl.this.isFeedbackEnabled());
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onAsrOnlineAvailableChanged() {
            ConversationImpl.this.asrOnlineManager.onAsrAvailableChanged(ConversationImpl.this.call.isAsrAvailable());
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onWaitingHallEnabledChanged() {
            ConversationImpl.this.waitingRoomParticipants.onWaitingRoomEnabled(ConversationImpl.this.isWaitingRoomEnabled());
            this.listener.onWaitingRoomEnabledChanged(ConversationImpl.this.isWaitingRoomEnabled());
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onWaitForAdminChanged() {
            this.listener.onWaitForAdminEnabled();
        }

        @Override // ru.ok.android.webrtc.listeners.CallOptionChangedListener
        public void onAdminInCallChanged() {
            this.listener.onAdminInCallChanged(ConversationImpl.this.isAdminHere());
        }

        private void handleHangup(Call call, Object obj) {
            this.listener.onCallEnded(ConversationImpl.this.getCallEndInfo(call.rejectReason, obj));
            this.listener.onCallEnded(new ConversationEndInfo(call.callEndInfoHolder.getReason()));
            ConversationImpl.this.reportCallFinish(call.callFinishReason);
            ConversationImpl.this.conversationStats.wsSignalingStat.onCallFinished();
        }

        private void handleRolesChanged(CallParticipant callParticipant) {
            ParticipantId participantIdConvert;
            CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
            ConversationParticipant byInternal = participantId != null ? ConversationImpl.this.store.getByInternal(participantId) : null;
            if (byInternal == null && ConversationImpl.this.experiments.isStartCallByExternalIdEnabled() && callParticipant.getExternalId() != null && (participantIdConvert = CallExternalIdConverter.convert(callParticipant.getExternalId())) != null) {
                byInternal = ConversationImpl.this.store.getParticipantById(participantIdConvert);
            }
            if (byInternal != null) {
                if (byInternal.getCallParticipant() == null) {
                    byInternal.setCallParticipant(callParticipant, ConversationImpl.this.localIdMappings);
                }
                ConversationEventsListener conversationEventsListener = this.listener;
                if (conversationEventsListener != null) {
                    conversationEventsListener.onRolesChanged(byInternal);
                }
                if ((ConversationImpl.this.f4me.getInternalId() == null || !ConversationImpl.this.f4me.getInternalId().equals(callParticipant.getParticipantId())) && !(ConversationImpl.this.experiments.isStartCallByExternalIdEnabled() && byInternal == ConversationImpl.this.f4me)) {
                    return;
                }
                ConversationImpl.this.waitingRoomParticipants.onIsMeAdminMayHaveChanged(ConversationImpl.this.isMeCreatorOrAdmin());
            }
        }

        void release() {
            this.listener = null;
        }

        @Override // ru.ok.android.webrtc.Call.CustomDataListener
        public void onCustomData(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
            ConversationEventsListener conversationEventsListener = this.listener;
            if (conversationEventsListener != null) {
                conversationEventsListener.onCustomData(jSONObject);
            }
        }

        @Override // ru.ok.android.webrtc.listeners.ShouldRateCallListener
        public void onRateCall(JSONObject jSONObject) {
            RateCallData rateCallData;
            ConversationParams conversationParams = ConversationImpl.this.conversationParams;
            if (conversationParams == null || (rateCallData = conversationParams.rateCallData) == null) {
                rateCallData = new RateCallData(0, Collections.emptyList());
            }
            this.listener.onRateCall(rateCallData);
        }

        @Override // ru.ok.android.webrtc.listeners.CallFingerprintListener
        public void onCallParticipantFingerprint(CallParticipant callParticipant, long j) {
            ConversationEventsListener conversationEventsListener;
            if (ConversationImpl.this.call.getParticipants().size() == 1 && ConversationImpl.this.call.getOpponent() == callParticipant && (conversationEventsListener = this.listener) != null) {
                conversationEventsListener.onOpponentFingerprintChanged(j);
            }
        }

        @Override // ru.ok.android.webrtc.listeners.CallParticipantStateListener
        public void onStateChanged(CallParticipant.ParticipantId participantId, CallParticipant.ParticipantState participantState) {
            if (this.listener != null) {
                ConversationParticipant byInternal = ConversationImpl.this.store.getByInternal(participantId);
                if (byInternal == null) {
                    byInternal = ConversationParticipant.fromInternal(participantId, ConversationImpl.this.idMappingWrapper);
                }
                this.listener.onStateChanged(byInternal, participantState);
                ConversationImpl.this.participantStatesManager.onStateChanged(participantId, participantState);
            }
        }

        @Override // ru.ok.android.webrtc.listeners.CallNetworkStatusListener
        public void onCallParticipantNetworkStatusChanged(List list) {
            ConversationParticipant byInternal;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CallParticipant callParticipant = (CallParticipant) it.next();
                CallParticipant.ParticipantId participantId = callParticipant.getParticipantId();
                if (participantId != null && (byInternal = ConversationImpl.this.store.getByInternal(participantId)) != null) {
                    if (byInternal.getCallParticipant() == null) {
                        byInternal.setCallParticipant(callParticipant, ConversationImpl.this.localIdMappings);
                    }
                    if (ConversationImpl.this.store.getParticipantRoomId(byInternal) == ConversationImpl.this.store.getActiveRoomId()) {
                        arrayList.add(byInternal);
                    }
                }
            }
            if (this.listener == null || arrayList.isEmpty()) {
                return;
            }
            this.listener.onCallParticipantsNetworkStatusChanged(arrayList);
        }

        @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
        public void onMeInWaitingRoomChanged(boolean z) {
            ConversationEventsListener conversationEventsListener = this.listener;
            if (conversationEventsListener != null) {
                conversationEventsListener.onMeInWaitingRoomChanged(z);
            }
        }

        @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
        public void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
            ConversationEventsListener conversationEventsListener = this.listener;
            if (conversationEventsListener != null) {
                conversationEventsListener.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
            }
        }

        private void handleMuteParticipant(MuteState muteState) {
            if (shouldNotifyLegacyListener(muteState)) {
                this.listener.onMuteChanged(muteState.getMuteEvent());
            }
            ConversationImpl.this.mediaMuteListenerManager.onMuteChanged(muteState.getMuteEvent());
        }

        private boolean shouldNotifyLegacyListener(MuteState muteState) {
            Map changedMediaOptionsState;
            if (!muteState.isForAll() || !ConversationImpl.this.isMeCreatorOrAdmin()) {
                return true;
            }
            MuteEvent muteEvent = muteState.getMuteEvent();
            if (muteEvent == null || (changedMediaOptionsState = muteEvent.getChangedMediaOptionsState()) == null) {
                return false;
            }
            Iterator it = muteEvent.getRequestedMedia().iterator();
            while (it.hasNext()) {
                MediaOptionState mediaOptionState = (MediaOptionState) changedMediaOptionsState.get((MediaOption) it.next());
                if (mediaOptionState != null && mediaOptionState == MediaOptionState.UNMUTED) {
                    return true;
                }
            }
            return false;
        }

        private void handleMuteStateInitialized(MuteState muteState) {
            if (!muteState.isForAll() || !ConversationImpl.this.isMeCreatorOrAdmin()) {
                this.listener.onMuteStateInitialized(muteState.getMuteEvent());
            }
            ConversationImpl.this.mediaMuteListenerManager.onMuteStateInitialized(muteState.getMuteEvent());
        }
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.ConversationImpl$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$ru$ok$android$webrtc$CallEvents;

        static {
            int[] iArr = new int[CallEvents.values().length];
            $SwitchMap$ru$ok$android$webrtc$CallEvents = iArr;
            try {
                iArr[CallEvents.PARTICIPANT_HANGUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.CONVERSATION_CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.LOCAL_MEDIA_SETTINGS_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.PEER_MEDIA_SETTINGS_CHANGED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.ACCEPTED_ON_OTHER_DEVICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.MICROPHONE_MUTED_BY_API.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.ICE_DISCONNECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.CAMERA_CHANGED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.CALL_ACCEPTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.ICE_CONNECTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.PEER_REGISTERED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.DESTROYED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.INVALID_TOKEN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.MUTE_MICRO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.UNMUTE_MICRO.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.CALL_SIGNALING_CONNECTED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.ROLES_CHANGED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.ROLES_CHANGED_MULTI_DEVICES.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.MUTE_PARTICIPANT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.PIN_PARTICIPANT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.PIN_PARTICIPANT_INITIATOR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.RTMP_FALLBACK.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.GROUP_CALL_CHAT_CREATED.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.GROUP_CALL_CHAT_EXISTS.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.MUTE_STATE_INITIALIZED.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.MIGRATED_TO_SERVER_TOPOLOGY_FROM_DIRECT.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.JOIN_LINK_CHANGED.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.WATCH_TOGETHER_START.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.WATCH_TOGETHER_UPDATE.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.WATCH_TOGETHER_STOP.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.FEATURE_SET_CHANGED.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.FEATURES_PER_ROLE_CHANGED.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$ru$ok$android$webrtc$CallEvents[CallEvents.SIGNALING_ERROR.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConversationEventsListener.CallEndInfo getCallEndInfo(HangupReason hangupReason, Object obj) {
        HashSet hashSet;
        String str;
        if (obj instanceof HangupInfo) {
            HangupInfo hangupInfo = (HangupInfo) obj;
            hashSet = new HashSet();
            if (hangupInfo.shouldSuggestReconnect()) {
                hashSet.add(HangupHint.SHOULD_RECONNECT);
            }
            str = hangupInfo.explanationHtml;
        } else {
            hashSet = null;
            str = null;
        }
        return new ConversationEventsListener.CallEndInfo(hangupReason, hashSet, str);
    }

    public boolean isDestroyed() {
        return this.state.get() == Conversation.State.Finished;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public boolean isMeCreatorOrAdmin() {
        return this.call.isMeCreatorOrAdmin();
    }

    public boolean isAnonJoinForbidden() {
        return this.call.containsInOptions(Call.Option.REQUIRE_AUTH_TO_JOIN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTalkingParticipants() {
        Call call = this.call;
        ArrayList arrayList = new ArrayList();
        for (ConversationParticipant conversationParticipant : this.store.getParticipants()) {
            CallParticipant callParticipant = conversationParticipant.getCallParticipant();
            boolean z = getAdjustedAudioLevel(conversationParticipant) > 0.0f;
            if (callParticipant != null && z) {
                arrayList.add(callParticipant.getParticipantId());
            }
        }
        call.updateTalkingParticipants(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CallParticipant.ParticipantId getCallParticipantId(ParticipantId participantId) {
        ConversationParticipant byExternal;
        CallParticipant callParticipant;
        if (participantId == null || (byExternal = this.store.getByExternal(participantId)) == null || (callParticipant = byExternal.getCallParticipant()) == null) {
            return null;
        }
        return callParticipant.getParticipantId();
    }

    private SignalingProvider createSignalingProvider() {
        final Call call = this.call;
        Objects.requireNonNull(call);
        return new SignalingProvider() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl$$ExternalSyntheticLambda24
            @Override // ru.ok.android.externcalls.sdk.signaling.SignalingProvider
            public final Signaling getSignaling() {
                return call.getSignaling();
            }
        };
    }

    private IdMappingResolver createIdMappingResolver() {
        return new IdMappingResolver() { // from class: ru.ok.android.externcalls.sdk.ConversationImpl.5
            @Override // ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver
            public void resolveExternalsByInternalsIds(List list, Runnable runnable, Runnable runnable2) {
                ConversationImpl.this.resolveExternalsByInternalsIds(list, runnable, runnable2);
            }

            @Override // ru.ok.android.externcalls.sdk.id.mapping.IdMappingResolver
            public void withInternalId(ParticipantId participantId, Consumer consumer, Runnable runnable) {
                ConversationImpl.this.withInternalId(participantId, consumer, runnable);
            }
        };
    }

    private boolean isWebTransportEnabled() {
        return this.callParams.getExperiments().isWebTransportEnabled() && WTSignaling.isAvailable();
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public DisplayLayoutSender getDisplayLayoutSender() {
        return this.displayLayoutSender;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public MicrophoneManager getMicrophoneManager() {
        return this.microphoneManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public CameraManager getCameraManager() {
        return this.cameraManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public VideoRenderManager getVideoRenderManager() {
        return this.videoRenderManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public ScreenCaptureManager getScreenCaptureManager() {
        return this.screenCaptureManager;
    }

    @Override // ru.ok.android.externcalls.sdk.Conversation
    public NetworkConnectionManager getNetworkConnectionManager() {
        return this.networkConnectionManager;
    }
}
