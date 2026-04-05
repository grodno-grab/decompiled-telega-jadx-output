package ru.dahl.messenger.calls;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import io.github.aakira.napier.Napier;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.webrtc.GlRectDrawer;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;
import ru.dahl.messenger.calls.DahlCallManager;
import ru.dahl.messenger.calls.entity.AudioDeviceInfo;
import ru.dahl.messenger.calls.entity.AudioDeviceType;
import ru.dahl.messenger.calls.entity.CallData;
import ru.dahl.messenger.calls.entity.CallParticipant;
import ru.dahl.messenger.calls.entity.CallResponseBody;
import ru.dahl.messenger.calls.entity.Participant;
import ru.dahl.messenger.calls.enums.CallAckReason;
import ru.dahl.messenger.utils.ResultCompat;
import ru.dahl.messenger.utils.Utils;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.ext.OneLogger;
import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationFactory;
import ru.ok.android.externcalls.sdk.ConversationFactoryInitParams;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.android.ext.lifecycle.api.SharedPreferencesApiSessionStore;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.audio.ProximityTracker;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.android.externcalls.sdk.factory.AnswerCallParams;
import ru.ok.android.externcalls.sdk.factory.JoinByLinkParams;
import ru.ok.android.externcalls.sdk.factory.StartCallParams;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.layout.ConversationDisplayLayoutItem;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;
import ru.ok.android.externcalls.sdk.net.NetworkConnectionManager;
import ru.ok.android.externcalls.sdk.participant.add.AddParticipantsResult;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;
import ru.ok.android.externcalls.sdk.video.VideoRenderManager;
import ru.ok.android.sdk.api.ApiAppKeyProvider;
import ru.ok.android.sdk.api.ApiDeviceIdProvider;
import ru.ok.android.sdk.api.OkApi;
import ru.ok.android.sdk.api.token.ApiTokenInfoProvider;
import ru.ok.android.webrtc.HangupReason;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.enumerator.camera.CameraParams;
import ru.ok.android.webrtc.hangup.HangupParameters;
import ru.ok.android.webrtc.layout.VideoDisplayLayout;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;
import ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: compiled from: DahlCallManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlCallManager {
    private static final long CAMERA_GROUP_TIMEOUT_MS = 1000;
    private static final long CAMERA_P2P_TIMEOUT_MS = 500;
    public static final Companion Companion = new Companion(null);
    private static final long DEBOUNCE_TIMEOUT_MS = 500;
    private static final int VIEW_SIZE_DELTA_PX = 100;
    private static final int VIEW_SIZE_LARGE_PX = 600;
    private static final int VIEW_SIZE_MEDIUM_PX = 400;
    public static final int VIEW_SIZE_SMALL_PX = 200;
    private static final int VIEW_SIZE_XLARGE_PX = 800;
    private static volatile DahlCallManager instance;
    private Runnable afterSwitchCameraRunnable;
    private final ConcurrentHashMap<Long, OkApi> apiClients;
    private final String appKey;
    private final Context applicationContext;
    private CallsAudioManager audioManager;
    private final String baseUrl;
    private final ConcurrentHashMap<Long, ConversationFactory> callFactories;
    private Conversation conversation;
    private String currentCallId;
    private final int deviceClass;
    private final DahlCallManager$eventsListener$1 eventsListener;
    private final Map<Long, Boolean> isAlreadyReset;
    private boolean isFrontCamera;
    private final Set<ParticipantId> justAddedParticipants;
    private boolean justJoined;
    private Listener listener;
    private final DahlCallManager$micLevelListener$1 micLevelListener;
    private final ConcurrentHashMap<Long, String> participantsNames;
    private boolean participantsUpdateScheduled;
    private boolean participantsVideoRequestScheduled;
    private Intent screenCaptureIntent;
    private final Function1 sendEvent;
    private final DahlCallManager$topologyChangedListener$1 topologyChangedListener;
    private boolean videoCall;
    private final Map<Long, Integer> visibleParticipantViewSizes;

    /* JADX INFO: compiled from: DahlCallManager.kt */
    public interface Listener {
        void onAudioDeviceChanged(AudioDeviceInfo audioDeviceInfo);

        void onCallParticipantsUpdated(List<Participant> list);

        void onCameraSwitched(boolean z);

        void onLocalMediaChanged();

        void onMicLevelChanged(float f);

        void onMuteChanged(boolean z);

        void onParticipantsChanged(List<Participant> list);

        void onParticipantsRemoved(List<Participant> list);

        void onPrepared(List<Participant> list, boolean z);

        void onStateChanged(CallState callState);

        void startTrackingProximity();

        void stopTrackingProximity();
    }

    /* JADX INFO: compiled from: DahlCallManager.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[CallsAudioManager.AudioDeviceType.values().length];
            try {
                iArr[CallsAudioManager.AudioDeviceType.BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallsAudioManager.AudioDeviceType.EARPIECE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallsAudioManager.AudioDeviceType.WIRED_HEADSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallsAudioManager.AudioDeviceType.SPEAKER_PHONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CallsAudioManager.AudioDeviceType.BLUETOOTH_INTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CallsAudioManager.AudioDeviceType.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AudioDeviceType.values().length];
            try {
                iArr2[AudioDeviceType.BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AudioDeviceType.WIRED_HEADSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AudioDeviceType.EARPIECE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AudioDeviceType.SPEAKER_PHONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AudioDeviceType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[AudioDeviceType.BLUETOOTH_INTENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Conversation.State.values().length];
            try {
                iArr3[Conversation.State.Connected.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Conversation.State.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Conversation.State.Connecting.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[Conversation.State.Preparing.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[Conversation.State.Starting.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[Conversation.State.Finished.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public /* synthetic */ DahlCallManager(Context context, String str, String str2, int i, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, i, function1);
    }

    public static final DahlCallManager getInstance(Context context, String str, String str2, int i, Function1 function1) {
        return Companion.getInstance(context, str, str2, i, function1);
    }

    public final void answerP2PCall(final long j, final long j2, String link, boolean z, Function0 onError) {
        NetworkConnectionManager networkConnectionManager;
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Uri uri = Uri.parse(link);
        final String queryParameter = uri.getQueryParameter(DahlCallRepositoryKt.QUERY_CONVERSATION_ID);
        this.currentCallId = uri.getLastPathSegment();
        if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
            onError.invoke();
            return;
        }
        this.videoCall = z;
        initAudioManager();
        ConversationFactory callFactory = getCallFactory(j);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, this.isAlreadyReset.get(Long.valueOf(j))) && isNeedReset(j)) {
            Napier.d$default(Napier.INSTANCE, "reset call factory", null, null, 6, null);
            callFactory.reset();
            this.isAlreadyReset.put(Long.valueOf(j), bool);
            setNeedReset(j, false);
        }
        Conversation conversationAnswer = callFactory.answer(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.answerP2PCall$lambda$20(queryParameter, j2, j, this, (AnswerCallParams.Builder) obj);
            }
        });
        this.conversation = conversationAnswer;
        if (conversationAnswer != null && (networkConnectionManager = conversationAnswer.getNetworkConnectionManager()) != null) {
            networkConnectionManager.plusAssign(this.topologyChangedListener);
        }
        String str = this.currentCallId;
        if (str != null) {
            DahlCallRepository.Companion.getInstance(j).acknowledgeCall(str, CallAckReason.answered);
        }
    }

    public final void connect(String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        String queryParameter = Uri.parse(link).getQueryParameter(DahlCallRepositoryKt.QUERY_JOIN_LINK);
        Conversation conversation = this.conversation;
        if (Intrinsics.areEqual(conversation != null ? conversation.getJoinLink() : null, queryParameter)) {
            setMuted(true);
            this.justJoined = false;
            Conversation conversation2 = this.conversation;
            if (conversation2 != null) {
                conversation2.init();
            }
            Conversation conversation3 = this.conversation;
            if (conversation3 != null) {
                conversation3.connect();
            }
        }
    }

    public final void declineCall(long j, String str) {
        Uri uri;
        String queryParameter;
        if (str == null || (uri = Uri.parse(str)) == null || (queryParameter = uri.getQueryParameter(DahlCallRepositoryKt.QUERY_CONVERSATION_ID)) == null) {
            return;
        }
        String lastPathSegment = uri.getLastPathSegment();
        getCallFactory(j).hangup(HangupReason.BUSY, queryParameter);
        if (lastPathSegment != null) {
            DahlCallRepository.Companion.getInstance(j).acknowledgeCall(lastPathSegment, CallAckReason.declined);
        }
    }

    public final void joinLink(final long j, String callLink, final CallData callData, final boolean z) {
        NetworkConnectionManager networkConnectionManager;
        Intrinsics.checkNotNullParameter(callLink, "callLink");
        Uri uri = Uri.parse(callLink);
        this.currentCallId = uri.getLastPathSegment();
        String queryParameter = uri.getQueryParameter(DahlCallRepositoryKt.QUERY_JOIN_LINK);
        if (queryParameter == null) {
            queryParameter = "";
        }
        final String str = queryParameter;
        this.justJoined = true;
        initAudioManager();
        Conversation conversationJoinByLink = getCallFactory(j).joinByLink(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.joinLink$lambda$29(str, j, this, z, callData, (JoinByLinkParams.Builder) obj);
            }
        });
        this.conversation = conversationJoinByLink;
        if (conversationJoinByLink == null || (networkConnectionManager = conversationJoinByLink.getNetworkConnectionManager()) == null) {
            return;
        }
        networkConnectionManager.plusAssign(this.topologyChangedListener);
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [ru.dahl.messenger.calls.DahlCallManager$topologyChangedListener$1] */
    private DahlCallManager(Context context, String str, String str2, int i, Function1 function1) {
        this.applicationContext = context;
        this.baseUrl = str;
        this.appKey = str2;
        this.deviceClass = i;
        this.sendEvent = function1;
        RxJavaPlugins.setErrorHandler(new Consumer() { // from class: ru.dahl.messenger.calls.DahlCallManager.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Napier.w$default(Napier.INSTANCE, "Error occurred!", e, null, 4, null);
            }
        });
        ConversationFactory.init(new ConversationFactoryInitParams.Builder(context).setPeerConnection(new ConversationFactoryInitParams.PeerConnection.Builder().setLogger(new RTCLog() { // from class: ru.dahl.messenger.calls.DahlCallManager.2
            @Override // ru.ok.android.webrtc.RTCLog
            public void log(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Napier.INSTANCE.d(msg, null, tag);
            }

            @Override // ru.ok.android.webrtc.RTCLog
            public void logException(String tag, String msg, Throwable throwable) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Napier.INSTANCE.w(msg, throwable, tag);
            }

            @Override // ru.ok.android.webrtc.RTCLog
            public void reportException(String tag, String msg, Throwable throwable) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Napier.INSTANCE.e(msg, throwable, tag);
            }
        }).build()).build());
        OneLogger.init(OneLogger.mkDefaultApiClient(str2, null));
        this.apiClients = new ConcurrentHashMap<>();
        this.callFactories = new ConcurrentHashMap<>();
        this.isFrontCamera = true;
        this.justJoined = true;
        this.justAddedParticipants = new LinkedHashSet();
        this.participantsNames = new ConcurrentHashMap<>();
        this.visibleParticipantViewSizes = new LinkedHashMap();
        this.isAlreadyReset = new LinkedHashMap();
        this.topologyChangedListener = new TopologyChangedListener() { // from class: ru.dahl.messenger.calls.DahlCallManager$topologyChangedListener$1
            @Override // ru.ok.android.external.sdk.TopologyChangedListener
            public void onTopologyUpdated(Topology oldTopology, Topology newTopology) {
                Intrinsics.checkNotNullParameter(oldTopology, "oldTopology");
                Intrinsics.checkNotNullParameter(newTopology, "newTopology");
                if (newTopology == Topology.SERVER) {
                    this.this$0.requestVideoForParticipants();
                }
            }
        };
        this.eventsListener = new DahlCallManager$eventsListener$1(this);
        this.micLevelListener = new DahlCallManager$micLevelListener$1(this);
    }

    /* JADX INFO: compiled from: DahlCallManager.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DahlCallManager getInstance(Context applicationContext, String appKey, String baseUrl, int i, Function1 sendEvent) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(sendEvent, "sendEvent");
            DahlCallManager dahlCallManager = DahlCallManager.instance;
            if (dahlCallManager == null) {
                synchronized (this) {
                    dahlCallManager = DahlCallManager.instance;
                    if (dahlCallManager == null) {
                        dahlCallManager = new DahlCallManager(applicationContext, baseUrl, appKey, i, sendEvent, null);
                        DahlCallManager.instance = dahlCallManager;
                    }
                }
            }
            return dahlCallManager;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDeviceId(long j) {
        SharedPreferences sharedPreferences = this.applicationContext.getSharedPreferences("calls_session_" + j, 0);
        String string = sharedPreferences.getString("device_id", "");
        if (string != null && !StringsKt.isBlank(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("device_id", string2);
        editorEdit.apply();
        return string2;
    }

    private final OkApi getApi(final long j) {
        ConcurrentHashMap<Long, OkApi> concurrentHashMap = this.apiClients;
        Long lValueOf = Long.valueOf(j);
        OkApi okApi = concurrentHashMap.get(lValueOf);
        if (okApi == null) {
            OkApi.Builder appKeyProvider = new OkApi.Builder().setAppKeyProvider(new ApiAppKeyProvider() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda4
                @Override // ru.ok.android.sdk.api.ApiAppKeyProvider
                public final String getAppKey() {
                    return this.f$0.appKey;
                }
            });
            SharedPreferences sharedPreferences = this.applicationContext.getSharedPreferences("calls_session_" + j, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            OkApi okApiBuild = appKeyProvider.setSessionStore(new SharedPreferencesApiSessionStore(sharedPreferences)).setDeviceIdProvider(new ApiDeviceIdProvider() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda5
                @Override // ru.ok.android.sdk.api.ApiDeviceIdProvider
                public final String getDeviceId() {
                    return this.f$0.getDeviceId(j);
                }
            }).setTokenInfoProvider(new ApiTokenInfoProvider() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda6
                @Override // ru.ok.android.sdk.api.token.ApiTokenInfoProvider
                public final ApiTokenInfoProvider.Info getTokenInfo() {
                    return DahlCallManager.getApi$lambda$4$lambda$3(j, this);
                }
            }).build();
            OkApi okApiPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, okApiBuild);
            okApi = okApiPutIfAbsent == null ? okApiBuild : okApiPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(okApi, "getOrPut(...)");
        return okApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiTokenInfoProvider.Info getApi$lambda$4$lambda$3(long j, DahlCallManager dahlCallManager) {
        return new ApiTokenInfoProvider.Info(DahlCallRepository.Companion.getInstance(j).getToken(), dahlCallManager.baseUrl);
    }

    private final ConversationFactory getCallFactory(long j) {
        ConcurrentHashMap<Long, ConversationFactory> concurrentHashMap = this.callFactories;
        Long lValueOf = Long.valueOf(j);
        ConversationFactory conversationFactory = concurrentHashMap.get(lValueOf);
        if (conversationFactory == null) {
            OkApi api = getApi(j);
            Context context = this.applicationContext;
            conversationFactory = new ConversationFactory(api, context, context.getString(R.string.calls_client_type));
            conversationFactory.setScreenCapturePermissionProvider(new ScreenCapturePermissionProvider() { // from class: ru.dahl.messenger.calls.DahlCallManager$getCallFactory$1$1$1
                @Override // ru.ok.android.webrtc.screenshare.ScreenCapturePermissionProvider
                public Intent getPermissions() {
                    return this.this$0.screenCaptureIntent;
                }
            });
            int i = this.deviceClass;
            conversationFactory.setVideoTracksCount(i != 0 ? i != 1 ? 12 : 8 : 4);
            conversationFactory.setOnDemandTracksEnabled(true);
            conversationFactory.setConsumerUpdateEnabled(true);
            conversationFactory.setLogger(new RTCLog() { // from class: ru.dahl.messenger.calls.DahlCallManager$getCallFactory$1$1$2
                @Override // ru.ok.android.webrtc.RTCLog
                public void log(String tag, String msg) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Napier.INSTANCE.d(msg, null, tag);
                }

                @Override // ru.ok.android.webrtc.RTCLog
                public void logException(String tag, String msg, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Napier.INSTANCE.w(msg, throwable, tag);
                }

                @Override // ru.ok.android.webrtc.RTCLog
                public void reportException(String tag, String msg, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Napier.INSTANCE.e(msg, throwable, tag);
                }
            });
            ConversationFactory conversationFactoryPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, conversationFactory);
            if (conversationFactoryPutIfAbsent != null) {
                conversationFactory = conversationFactoryPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(conversationFactory, "getOrPut(...)");
        return conversationFactory;
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    private final boolean isNeedReset(long j) {
        return this.applicationContext.getSharedPreferences("calls_session_" + j, 0).getBoolean("need_reset", false);
    }

    public final void setNeedReset(long j, boolean z) {
        SharedPreferences sharedPreferences = this.applicationContext.getSharedPreferences("calls_session_" + j, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("need_reset", z);
        editorEdit.apply();
    }

    public final String startP2PCall(final long j, final long j2, boolean z, final Function1 onSuccess, final Function1 onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.videoCall = z;
        initAudioManager();
        ConversationFactory callFactory = getCallFactory(j);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, this.isAlreadyReset.get(Long.valueOf(j))) && isNeedReset(j)) {
            Napier.d$default(Napier.INSTANCE, "reset call factory", null, null, 6, null);
            callFactory.reset();
            this.isAlreadyReset.put(Long.valueOf(j), bool);
            setNeedReset(j, false);
        }
        final Conversation conversationCall = callFactory.call(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.startP2PCall$lambda$13(j2, j, this, (StartCallParams.Builder) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(conversationCall, "call(...)");
        this.conversation = conversationCall;
        conversationCall.getNetworkConnectionManager().plusAssign(this.topologyChangedListener);
        return DahlCallRepository.createP2PCall$default(DahlCallRepository.Companion.getInstance(j), j2, conversationCall.getConversationId(), this.videoCall, false, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.startP2PCall$lambda$15(onSuccess, conversationCall, this, onError, j, j2, (ResultCompat) obj);
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StartCallParams startP2PCall$lambda$13(long j, long j2, final DahlCallManager dahlCallManager, StartCallParams.Builder builder) {
        ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
        StartCallParams.Builder builder2 = (StartCallParams.Builder) builder.setOpponentId(participantIdAuthorized).setStartWithVideo(false);
        ParticipantId participantIdAuthorized2 = ParticipantId.authorized(String.valueOf(j2));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized2, "authorized(...)");
        return ((StartCallParams.Builder) ((StartCallParams.Builder) ((StartCallParams.Builder) ((StartCallParams.Builder) builder2.setMyId(participantIdAuthorized2)).setOnPrepared(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.startP2PCall$lambda$13$lambda$10(this.f$0, (Conversation) obj);
            }
        })).setOnError(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.startP2PCall$lambda$13$lambda$12(this.f$0, (Throwable) obj);
            }
        })).setEventListener(dahlCallManager.eventsListener)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startP2PCall$lambda$13$lambda$10(final DahlCallManager dahlCallManager, Conversation conv) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        conv.init();
        conv.connect();
        Utils utils = Utils.INSTANCE;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.startP2PCall$lambda$13$lambda$10$lambda$8(this.f$0);
            }
        });
        if (dahlCallManager.videoCall) {
            utils.runOnUiThreadDelayed(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    DahlCallManager.startP2PCall$lambda$13$lambda$10$lambda$9(this.f$0);
                }
            }, 500L);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startP2PCall$lambda$13$lambda$10$lambda$8(DahlCallManager dahlCallManager) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onPrepared(CollectionsKt.emptyList(), false);
        }
        Listener listener2 = dahlCallManager.listener;
        if (listener2 != null) {
            listener2.onStateChanged(CallState.Ringing.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startP2PCall$lambda$13$lambda$10$lambda$9(DahlCallManager dahlCallManager) {
        CameraManager cameraManager;
        Conversation conversation = dahlCallManager.conversation;
        if (conversation == null || (cameraManager = conversation.getCameraManager()) == null) {
            return;
        }
        cameraManager.setCameraEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startP2PCall$lambda$13$lambda$12(final DahlCallManager dahlCallManager, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Napier.e$default(Napier.INSTANCE, "Start call error.", error, null, 4, null);
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda42
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.startP2PCall$lambda$13$lambda$12$lambda$11(this.f$0);
            }
        });
        dahlCallManager.releaseCall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startP2PCall$lambda$13$lambda$12$lambda$11(DahlCallManager dahlCallManager) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onStateChanged(CallState.Failed.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startP2PCall$lambda$15(Function1 function1, Conversation conversation, DahlCallManager dahlCallManager, Function1 function12, long j, long j2, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            CallResponseBody callResponseBody = (CallResponseBody) result.getOrNull();
            if (callResponseBody != null) {
                dahlCallManager.currentCallId = callResponseBody.getCallId();
                dahlCallManager.setNeedReset(j, callResponseBody.getNeedReset());
                dahlCallManager.sendEvent.invoke(new LogEvent.CallInvite(conversation.getConversationId(), j, j2));
            }
            function1.invoke(conversation.getConversationId());
        } else {
            Conversation conversation2 = dahlCallManager.conversation;
            if (conversation2 != null) {
                HangupParameters hangupParametersBuild = new HangupParameters.Builder().setReason(HangupReason.FAILED).build();
                Intrinsics.checkNotNullExpressionValue(hangupParametersBuild, "build(...)");
                conversation2.hangup(hangupParametersBuild);
            }
            dahlCallManager.releaseCall();
            Throwable thExceptionOrNull = result.exceptionOrNull();
            if (thExceptionOrNull == null) {
                thExceptionOrNull = new Throwable("P2P call creating error.");
            }
            function12.invoke(thExceptionOrNull);
        }
        return Unit.INSTANCE;
    }

    public final void cancelCallRequest(long j, String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        DahlCallRepository.Companion.getInstance(j).cancelRequest(requestId);
        releaseCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnswerCallParams answerP2PCall$lambda$20(String str, final long j, final long j2, final DahlCallManager dahlCallManager, AnswerCallParams.Builder builder) {
        AnswerCallParams.Builder conversationId = builder.setConversationId(str);
        ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
        AnswerCallParams.Builder builder2 = (AnswerCallParams.Builder) conversationId.setOpponentId(participantIdAuthorized).setStartWithVideo(false);
        ParticipantId participantIdAuthorized2 = ParticipantId.authorized(String.valueOf(j2));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized2, "authorized(...)");
        return ((AnswerCallParams.Builder) ((AnswerCallParams.Builder) ((AnswerCallParams.Builder) ((AnswerCallParams.Builder) builder2.setMyId(participantIdAuthorized2)).setOnPrepared(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.answerP2PCall$lambda$20$lambda$17(this.f$0, j2, j, (Conversation) obj);
            }
        })).setOnError(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.answerP2PCall$lambda$20$lambda$19(this.f$0, (Throwable) obj);
            }
        })).setEventListener(dahlCallManager.eventsListener)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit answerP2PCall$lambda$20$lambda$17(final DahlCallManager dahlCallManager, final long j, final long j2, final Conversation conv) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        conv.init();
        conv.connect();
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.answerP2PCall$lambda$20$lambda$17$lambda$16(this.f$0, conv, j, j2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void answerP2PCall$lambda$20$lambda$17$lambda$16(DahlCallManager dahlCallManager, Conversation conversation, long j, long j2) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onPrepared(CollectionsKt.emptyList(), false);
        }
        Listener listener2 = dahlCallManager.listener;
        if (listener2 != null) {
            listener2.onStateChanged(CallState.Connecting.INSTANCE);
        }
        dahlCallManager.sendEvent.invoke(new LogEvent.CallJoin(conversation.getConversationId(), j, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit answerP2PCall$lambda$20$lambda$19(final DahlCallManager dahlCallManager, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Napier.e$default(Napier.INSTANCE, "Answer to call error.", error, null, 4, null);
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.answerP2PCall$lambda$20$lambda$19$lambda$18(this.f$0);
            }
        });
        dahlCallManager.releaseCall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void answerP2PCall$lambda$20$lambda$19$lambda$18(DahlCallManager dahlCallManager) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onStateChanged(CallState.Failed.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JoinByLinkParams joinLink$lambda$29(String str, final long j, final DahlCallManager dahlCallManager, final boolean z, final CallData callData, JoinByLinkParams.Builder builder) {
        JoinByLinkParams.Builder builder2 = (JoinByLinkParams.Builder) builder.setLink(str).setTokenInfoProvider(new ApiTokenInfoProvider() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda17
            @Override // ru.ok.android.sdk.api.token.ApiTokenInfoProvider
            public final ApiTokenInfoProvider.Info getTokenInfo() {
                return DahlCallManager.joinLink$lambda$29$lambda$22(j, dahlCallManager);
            }
        }).setStartWithVideo(false);
        ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
        return ((JoinByLinkParams.Builder) ((JoinByLinkParams.Builder) ((JoinByLinkParams.Builder) ((JoinByLinkParams.Builder) builder2.setMyId(participantIdAuthorized)).setOnPrepared(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.joinLink$lambda$29$lambda$26(z, dahlCallManager, callData, j, (Conversation) obj);
            }
        })).setOnError(new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.joinLink$lambda$29$lambda$28(this.f$0, (Throwable) obj);
            }
        })).setEventListener(dahlCallManager.eventsListener)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiTokenInfoProvider.Info joinLink$lambda$29$lambda$22(long j, DahlCallManager dahlCallManager) {
        return new ApiTokenInfoProvider.Info(DahlCallRepository.Companion.getInstance(j).getToken(), dahlCallManager.baseUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinLink$lambda$29$lambda$26(final boolean z, final DahlCallManager dahlCallManager, final CallData callData, final long j, final Conversation conv) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        if (z) {
            conv.init();
            conv.connect();
            dahlCallManager.justJoined = false;
        }
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.joinLink$lambda$29$lambda$26$lambda$25(callData, dahlCallManager, conv, z, j);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void joinLink$lambda$29$lambda$26$lambda$25(CallData callData, DahlCallManager dahlCallManager, Conversation conversation, boolean z, long j) {
        List<CallParticipant> participants;
        if (callData != null && (participants = callData.getParticipants()) != null) {
            for (CallParticipant callParticipant : participants) {
                dahlCallManager.participantsNames.put(Long.valueOf(callParticipant.getUserId()), callParticipant.getDisplayName());
            }
        }
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            List<Participant> participants2 = dahlCallManager.getParticipants(conversation);
            ArrayList arrayList = new ArrayList();
            for (Object obj : participants2) {
                if (!Intrinsics.areEqual(((Participant) obj).getId(), conversation.getMe().getExternalId().id)) {
                    arrayList.add(obj);
                }
            }
            listener.onPrepared(arrayList, !z);
        }
        dahlCallManager.sendEvent.invoke(z ? new LogEvent.CallInvite(conversation.getConversationId(), j, 0L) : new LogEvent.CallJoin(conversation.getConversationId(), j, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinLink$lambda$29$lambda$28(final DahlCallManager dahlCallManager, Throwable error) {
        final CallState callState;
        String message;
        Intrinsics.checkNotNullParameter(error, "error");
        Napier.e$default(Napier.INSTANCE, "Join call error.", error, null, 4, null);
        if ((error instanceof ApiInvocationException) && (message = error.getMessage()) != null && true == StringsKt.contains$default((CharSequence) message, (CharSequence) "banned", false, 2, (Object) null)) {
            callState = CallState.Banned.INSTANCE;
        } else {
            callState = CallState.Failed.INSTANCE;
        }
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.joinLink$lambda$29$lambda$28$lambda$27(this.f$0, callState);
            }
        });
        dahlCallManager.releaseCall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinLink$lambda$29$lambda$28$lambda$27(DahlCallManager dahlCallManager, CallState callState) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onStateChanged(callState);
        }
    }

    public final void dispose() {
        releaseCall();
        this.listener = null;
    }

    public final void onCallDeclined(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (Intrinsics.areEqual(callId, this.currentCallId)) {
            Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    DahlCallManager.onCallDeclined$lambda$31(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCallDeclined$lambda$31(DahlCallManager dahlCallManager) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onStateChanged(new CallState.Ended(EndReason.Busy));
        }
        dahlCallManager.releaseCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadCurrentCallParticipants() {
        String str;
        Conversation conversation = this.conversation;
        if (conversation == null || (str = this.currentCallId) == null) {
            return;
        }
        String id = conversation.getParticipants().getMe().getExternalId().id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        Long longOrNull = StringsKt.toLongOrNull(id);
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            Iterator it = conversation.getParticipants().iterator();
            while (it.hasNext()) {
                String id2 = ((ConversationParticipant) it.next()).getExternalId().id;
                Intrinsics.checkNotNullExpressionValue(id2, "id");
                Long longOrNull2 = StringsKt.toLongOrNull(id2);
                if (longOrNull2 != null && this.participantsNames.get(longOrNull2) == null) {
                    DahlCallRepository.Companion.getInstance(jLongValue).getCallParticipants(str, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DahlCallManager.loadCurrentCallParticipants$lambda$35(this.f$0, (ResultCompat) obj);
                        }
                    });
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadCurrentCallParticipants$lambda$35(final DahlCallManager dahlCallManager, final ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.loadCurrentCallParticipants$lambda$35$lambda$34(result, dahlCallManager);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadCurrentCallParticipants$lambda$35$lambda$34(ResultCompat resultCompat, DahlCallManager dahlCallManager) {
        List<CallParticipant> list = (List) resultCompat.getOrNull();
        if (list != null) {
            for (CallParticipant callParticipant : list) {
                dahlCallManager.participantsNames.put(Long.valueOf(callParticipant.getUserId()), callParticipant.getDisplayName());
            }
            dahlCallManager.updateParticipants();
        }
    }

    private final void initAudioManager() {
        CallsAudioManager callsAudioManagerBuild = new CallsAudioManager.Builder().setContext(this.applicationContext).setProximityTracker(new C08031()).build();
        callsAudioManagerBuild.setOnAudioDeviceChangeListener(new CallsAudioManager.OnAudioDeviceInfoChangeListener() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda24
            @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager.OnAudioDeviceInfoChangeListener
            public final void onAudioDeviceChanged(CallsAudioManager.AudioDeviceInfoChangedEvent audioDeviceInfoChangedEvent) {
                DahlCallManager.initAudioManager$lambda$38$lambda$37(this.f$0, audioDeviceInfoChangedEvent);
            }
        });
        this.audioManager = callsAudioManagerBuild;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallManager$initAudioManager$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallManager.kt */
    public static final class C08031 implements ProximityTracker {
        @Override // ru.ok.android.externcalls.sdk.audio.ProximityTracker
        public /* bridge */ /* synthetic */ boolean getCanUseSpeaker() {
            return super.getCanUseSpeaker();
        }

        C08031() {
        }

        @Override // ru.ok.android.externcalls.sdk.audio.ProximityTracker
        public void startTrackingProximity() {
            Utils utils = Utils.INSTANCE;
            final DahlCallManager dahlCallManager = DahlCallManager.this;
            utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$initAudioManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DahlCallManager.C08031.startTrackingProximity$lambda$0(dahlCallManager);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void startTrackingProximity$lambda$0(DahlCallManager dahlCallManager) {
            Listener listener = dahlCallManager.getListener();
            if (listener != null) {
                listener.startTrackingProximity();
            }
        }

        @Override // ru.ok.android.externcalls.sdk.audio.ProximityTracker
        public void stopTrackingProximity() {
            Utils utils = Utils.INSTANCE;
            final DahlCallManager dahlCallManager = DahlCallManager.this;
            utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$initAudioManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    DahlCallManager.C08031.stopTrackingProximity$lambda$1(dahlCallManager);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void stopTrackingProximity$lambda$1(DahlCallManager dahlCallManager) {
            Listener listener = dahlCallManager.getListener();
            if (listener != null) {
                listener.stopTrackingProximity();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAudioManager$lambda$38$lambda$37(final DahlCallManager dahlCallManager, CallsAudioManager.AudioDeviceInfoChangedEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.initAudioManager$lambda$38$lambda$37$lambda$36(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAudioManager$lambda$38$lambda$37$lambda$36(DahlCallManager dahlCallManager) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onAudioDeviceChanged(dahlCallManager.getAudioDeviceInfo());
        }
    }

    public final void callTimeout(long j) {
        Conversation conversation = this.conversation;
        if (conversation != null) {
            HangupParameters hangupParametersBuild = new HangupParameters.Builder().setReason(HangupReason.CALL_TIMEOUT).build();
            Intrinsics.checkNotNullExpressionValue(hangupParametersBuild, "build(...)");
            conversation.hangup(hangupParametersBuild);
        }
        String str = this.currentCallId;
        if (str != null) {
            DahlCallRepository.Companion.getInstance(j).acknowledgeCall(str, CallAckReason.canceled);
        }
        releaseCall();
    }

    public final void callMissed(long j) {
        Conversation conversation = this.conversation;
        if (conversation != null) {
            HangupParameters hangupParametersBuild = new HangupParameters.Builder().setReason(HangupReason.MISSED).build();
            Intrinsics.checkNotNullExpressionValue(hangupParametersBuild, "build(...)");
            conversation.hangup(hangupParametersBuild);
        }
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.callMissed$lambda$40(this.f$0);
            }
        });
        String str = this.currentCallId;
        if (str != null) {
            DahlCallRepository.Companion.getInstance(j).acknowledgeCall(str, CallAckReason.canceled);
        }
        releaseCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callMissed$lambda$40(DahlCallManager dahlCallManager) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onStateChanged(new CallState.Ended(EndReason.Missed));
        }
    }

    public final void hangUp(long j, boolean z) {
        Object next;
        ParticipantId externalId;
        String str;
        Conversation conversation = this.conversation;
        if (conversation != null) {
            String joinLink = conversation.getJoinLink();
            boolean z2 = joinLink == null || StringsKt.isBlank(joinLink);
            long j2 = 0;
            if (z2) {
                Iterator<E> it = conversation.getParticipants().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (!Intrinsics.areEqual((ConversationParticipant) next, conversation.getParticipants().getMe())) {
                            break;
                        }
                    }
                }
                ConversationParticipant conversationParticipant = (ConversationParticipant) next;
                if (conversationParticipant != null && (externalId = conversationParticipant.getExternalId()) != null && (str = externalId.id) != null) {
                    j2 = Long.parseLong(str);
                }
            }
            long j3 = j2;
            HangupParameters hangupParametersBuild = new HangupParameters.Builder().setReason(HangupReason.HUNGUP).build();
            Intrinsics.checkNotNullExpressionValue(hangupParametersBuild, "build(...)");
            conversation.hangup(hangupParametersBuild);
            this.sendEvent.invoke(new LogEvent.CallLeave(conversation.getConversationId(), j, j3));
            String str2 = this.currentCallId;
            if (str2 != null) {
                if (z2 || !z) {
                    DahlCallRepository.Companion.getInstance(j).endCall(str2, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DahlCallManager.hangUp$lambda$45$lambda$43((ResultCompat) obj);
                        }
                    });
                } else {
                    DahlCallRepository.Companion.getInstance(j).kill(str2, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DahlCallManager.hangUp$lambda$45$lambda$44((ResultCompat) obj);
                        }
                    });
                }
            }
        }
        releaseCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hangUp$lambda$45$lambda$43(ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            Napier.d$default(Napier.INSTANCE, "Call ended", null, null, 6, null);
        } else {
            Napier.w$default(Napier.INSTANCE, "End call error", result.exceptionOrNull(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hangUp$lambda$45$lambda$44(ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            Napier.d$default(Napier.INSTANCE, "Join link removed", null, null, 6, null);
        } else {
            Napier.w$default(Napier.INSTANCE, "Remove join link error", result.exceptionOrNull(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public final void removeParticipant(long j) {
        Conversation conversation = this.conversation;
        if (conversation != null) {
            ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
            conversation.removeParticipant(participantIdAuthorized, true);
        }
    }

    public final void muteParticipant(long j) {
        Conversation conversation = this.conversation;
        if (conversation != null) {
            ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
            Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
            conversation.setMuteState(participantIdAuthorized, true);
        }
    }

    public final void addParticipants(Collection<Long> userIds, final Function0 onSuccess, final Function0 onError) {
        Intrinsics.checkNotNullParameter(userIds, "userIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final Conversation conversation = this.conversation;
        if (conversation == null) {
            return;
        }
        final Runnable runnable = new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                onSuccess.invoke();
            }
        };
        Utils.INSTANCE.runOnUiThreadDelayed(runnable, 1500L);
        Collection<Long> collection = userIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(((Number) it.next()).longValue()));
            Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
            arrayList.add(participantIdAuthorized);
        }
        Conversation.addParticipants$default(conversation, arrayList, Boolean.TRUE, false, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.addParticipants$lambda$49(runnable, onSuccess, conversation, (AddParticipantsResult) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DahlCallManager.addParticipants$lambda$50(runnable, onError, (Throwable) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addParticipants$lambda$49(Runnable runnable, Function0 function0, Conversation conversation, AddParticipantsResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Utils.INSTANCE.cancelRunOnUiThread(runnable);
        Iterator it = result.getAddedIds().iterator();
        while (it.hasNext()) {
            conversation.removeParticipant((ParticipantId) it.next(), false);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addParticipants$lambda$50(Runnable runnable, Function0 function0, Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        Napier.w$default(Napier.INSTANCE, "Add participants error", t, null, 4, null);
        Utils.INSTANCE.cancelRunOnUiThread(runnable);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final boolean isConversationPrepared() {
        Conversation conversation = this.conversation;
        return conversation != null && true == conversation.isPrepared();
    }

    public final boolean isMuted() {
        MicrophoneManager microphoneManager;
        Conversation conversation = this.conversation;
        boolean z = false;
        if (conversation != null && (microphoneManager = conversation.getMicrophoneManager()) != null && true == microphoneManager.isMicEnabled()) {
            z = true;
        }
        return !z;
    }

    public final void setMuted(boolean z) {
        MicrophoneManager microphoneManager;
        Conversation conversation = this.conversation;
        if (conversation == null || (microphoneManager = conversation.getMicrophoneManager()) == null) {
            return;
        }
        microphoneManager.setMicEnabled(!z);
    }

    public final boolean isCameraEnabled() {
        CameraManager cameraManager;
        Conversation conversation = this.conversation;
        if (conversation == null || this.afterSwitchCameraRunnable == null) {
            return (conversation == null || (cameraManager = conversation.getCameraManager()) == null || true != cameraManager.isCameraEnabled()) ? false : true;
        }
        return true;
    }

    public final void setCameraEnabled(boolean z) {
        CameraManager cameraManager;
        CameraManager cameraManager2;
        ScreenCaptureManager screenCaptureManager;
        Runnable runnable = this.afterSwitchCameraRunnable;
        if (runnable != null) {
            Utils.INSTANCE.cancelRunOnUiThread(runnable);
        }
        this.afterSwitchCameraRunnable = null;
        Conversation conversation = this.conversation;
        boolean z2 = false;
        if (conversation != null && (screenCaptureManager = conversation.getScreenCaptureManager()) != null) {
            screenCaptureManager.setScreenCaptureEnabled(false, false);
        }
        Conversation conversation2 = this.conversation;
        if (conversation2 != null && (cameraManager2 = conversation2.getCameraManager()) != null) {
            cameraManager2.setCameraEnabled(z);
        }
        if (z) {
            Conversation conversation3 = this.conversation;
            if (conversation3 != null && (cameraManager = conversation3.getCameraManager()) != null && true == cameraManager.isCapturingFromFrontCamera()) {
                z2 = true;
            }
            this.isFrontCamera = z2;
        }
    }

    public final boolean isScreenCapturing() {
        ScreenCaptureManager screenCaptureManager;
        Conversation conversation = this.conversation;
        return (conversation == null || (screenCaptureManager = conversation.getScreenCaptureManager()) == null || true != screenCaptureManager.isScreenCaptureEnabled()) ? false : true;
    }

    public final void setScreenCapturing(boolean z, Intent intent) {
        ScreenCaptureManager screenCaptureManager;
        CameraManager cameraManager;
        Runnable runnable = this.afterSwitchCameraRunnable;
        if (runnable != null) {
            Utils.INSTANCE.cancelRunOnUiThread(runnable);
        }
        this.afterSwitchCameraRunnable = null;
        Conversation conversation = this.conversation;
        if (conversation != null && (cameraManager = conversation.getCameraManager()) != null) {
            cameraManager.setCameraEnabled(false);
        }
        boolean z2 = z && intent != null;
        this.screenCaptureIntent = intent;
        Conversation conversation2 = this.conversation;
        if (conversation2 == null || (screenCaptureManager = conversation2.getScreenCaptureManager()) == null) {
            return;
        }
        screenCaptureManager.setScreenCaptureEnabled(z2, false);
    }

    public final boolean isFrontFaceCamera() {
        return this.isFrontCamera;
    }

    public final boolean isHasEarpiece() {
        List availableAudioDevices;
        CallsAudioManager callsAudioManager = this.audioManager;
        Object obj = null;
        if (callsAudioManager != null && (availableAudioDevices = callsAudioManager.getAvailableAudioDevices()) != null) {
            Iterator it = availableAudioDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CallsAudioDeviceInfo) next).getDeviceType() == CallsAudioManager.AudioDeviceType.EARPIECE) {
                    obj = next;
                    break;
                }
            }
            obj = (CallsAudioDeviceInfo) obj;
        }
        return obj != null;
    }

    public final boolean isHasBluetooth() {
        List availableAudioDevices;
        CallsAudioManager callsAudioManager = this.audioManager;
        Object obj = null;
        if (callsAudioManager != null && (availableAudioDevices = callsAudioManager.getAvailableAudioDevices()) != null) {
            Iterator it = availableAudioDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CallsAudioDeviceInfo) next).getDeviceType() == CallsAudioManager.AudioDeviceType.BLUETOOTH) {
                    obj = next;
                    break;
                }
            }
            obj = (CallsAudioDeviceInfo) obj;
        }
        return obj != null;
    }

    public final boolean isCreatorOrAdmin() {
        Conversation conversation = this.conversation;
        return conversation != null && true == conversation.isMeCreatorOrAdmin();
    }

    public final AudioDeviceInfo getAudioDeviceInfo() {
        CallsAudioDeviceInfo currentDevice;
        AudioDeviceType audioDeviceType;
        CallsAudioManager callsAudioManager = this.audioManager;
        if (callsAudioManager == null || (currentDevice = callsAudioManager.getCurrentDevice()) == null) {
            return new AudioDeviceInfo(AudioDeviceType.NONE, null);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[currentDevice.getDeviceType().ordinal()]) {
            case 1:
                audioDeviceType = AudioDeviceType.BLUETOOTH;
                break;
            case 2:
                audioDeviceType = AudioDeviceType.EARPIECE;
                break;
            case 3:
                audioDeviceType = AudioDeviceType.WIRED_HEADSET;
                break;
            case 4:
                audioDeviceType = AudioDeviceType.SPEAKER_PHONE;
                break;
            case 5:
                audioDeviceType = AudioDeviceType.BLUETOOTH_INTENT;
                break;
            case 6:
                audioDeviceType = AudioDeviceType.NONE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new AudioDeviceInfo(audioDeviceType, currentDevice.getName());
    }

    public final List<Participant> getParticipants() {
        List<Participant> participants;
        Conversation conversation = this.conversation;
        return (conversation == null || (participants = getParticipants(conversation)) == null) ? CollectionsKt.emptyList() : participants;
    }

    public final boolean isSwitchingCamera() {
        return this.afterSwitchCameraRunnable != null;
    }

    public final boolean isParticipantVideoEnabled(long j) {
        ParticipantCollection participants;
        Conversation conversation = this.conversation;
        if (conversation == null || (participants = conversation.getParticipants()) == null) {
            return false;
        }
        ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
        ConversationParticipant participantById = participants.getParticipantById(participantIdAuthorized);
        if (participantById == null) {
            return false;
        }
        return participantById.isVideoEnabled() || participantById.isScreenCaptureEnabled();
    }

    public final boolean isParticipantAudioEnabled(long j) {
        ParticipantCollection participants;
        Conversation conversation = this.conversation;
        if (conversation == null || (participants = conversation.getParticipants()) == null) {
            return false;
        }
        ParticipantId participantIdAuthorized = ParticipantId.authorized(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(participantIdAuthorized, "authorized(...)");
        ConversationParticipant participantById = participants.getParticipantById(participantIdAuthorized);
        return participantById != null && true == participantById.isAudioEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseCall() {
        MicrophoneManager microphoneManager;
        MicrophoneManager microphoneManager2;
        CameraManager cameraManager;
        ScreenCaptureManager screenCaptureManager;
        ScreenCaptureManager screenCaptureManager2;
        NetworkConnectionManager networkConnectionManager;
        this.participantsNames.clear();
        this.justAddedParticipants.clear();
        Runnable runnable = this.afterSwitchCameraRunnable;
        if (runnable != null) {
            Utils.INSTANCE.cancelRunOnUiThread(runnable);
        }
        this.afterSwitchCameraRunnable = null;
        CallsAudioManager callsAudioManager = this.audioManager;
        if (callsAudioManager != null) {
            CallsAudioManager.changeStateAsync$default(callsAudioManager, CallsAudioManager.State.IDLE, null, null, 6, null);
        }
        this.audioManager = null;
        Conversation conversation = this.conversation;
        if (conversation != null && (networkConnectionManager = conversation.getNetworkConnectionManager()) != null) {
            networkConnectionManager.minusAssign(this.topologyChangedListener);
        }
        Conversation conversation2 = this.conversation;
        if (conversation2 != null && (screenCaptureManager2 = conversation2.getScreenCaptureManager()) != null) {
            screenCaptureManager2.setScreenCaptureEnabled(false, false);
        }
        Conversation conversation3 = this.conversation;
        if (conversation3 != null && (screenCaptureManager = conversation3.getScreenCaptureManager()) != null) {
            screenCaptureManager.setAudioCaptureEnabled(false);
        }
        Conversation conversation4 = this.conversation;
        if (conversation4 != null && (cameraManager = conversation4.getCameraManager()) != null) {
            cameraManager.setCameraEnabled(false);
        }
        Conversation conversation5 = this.conversation;
        if (conversation5 != null && (microphoneManager2 = conversation5.getMicrophoneManager()) != null) {
            microphoneManager2.removeAudioSampleCallback(this.micLevelListener);
        }
        Conversation conversation6 = this.conversation;
        if (conversation6 != null && (microphoneManager = conversation6.getMicrophoneManager()) != null) {
            microphoneManager.setMicEnabled(false);
        }
        Conversation conversation7 = this.conversation;
        if (conversation7 != null) {
            conversation7.removeEventsListener(this.eventsListener);
        }
        Conversation conversation8 = this.conversation;
        if (conversation8 != null) {
            conversation8.release();
        }
        this.conversation = null;
        this.currentCallId = null;
        this.videoCall = false;
        this.isFrontCamera = true;
        this.participantsUpdateScheduled = false;
        this.participantsVideoRequestScheduled = false;
        this.screenCaptureIntent = null;
    }

    public final void setRenderers(String userId, List<? extends VideoSink> renderers) {
        Object obj;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(renderers, "renderers");
        Conversation conversation = this.conversation;
        if (conversation == null) {
            return;
        }
        Iterator<E> it = conversation.getParticipants().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ParticipantId externalId = ((ConversationParticipant) next).getExternalId();
            if (Intrinsics.areEqual(externalId != null ? externalId.id : null, userId)) {
                obj = next;
                break;
            }
        }
        ConversationParticipant conversationParticipant = (ConversationParticipant) obj;
        if (conversationParticipant == null) {
            return;
        }
        ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKeyBuild = new ConversationVideoTrackParticipantKey.Builder().setType(VideoTrackType.VIDEO).setParticipantId(conversationParticipant.getExternalId()).build();
        ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKeyBuild2 = new ConversationVideoTrackParticipantKey.Builder().setType(VideoTrackType.SCREEN_CAPTURE).setParticipantId(conversationParticipant.getExternalId()).build();
        if (conversationParticipant.isScreenCaptureEnabled()) {
            VideoRenderManager videoRenderManager = conversation.getVideoRenderManager();
            Intrinsics.checkNotNull(conversationVideoTrackParticipantKeyBuild);
            videoRenderManager.setRenderers(conversationVideoTrackParticipantKeyBuild, CollectionsKt.emptyList());
            VideoRenderManager videoRenderManager2 = conversation.getVideoRenderManager();
            Intrinsics.checkNotNull(conversationVideoTrackParticipantKeyBuild2);
            videoRenderManager2.setRenderers(conversationVideoTrackParticipantKeyBuild2, renderers);
            return;
        }
        if (conversationParticipant.isVideoEnabled()) {
            VideoRenderManager videoRenderManager3 = conversation.getVideoRenderManager();
            Intrinsics.checkNotNull(conversationVideoTrackParticipantKeyBuild2);
            videoRenderManager3.setRenderers(conversationVideoTrackParticipantKeyBuild2, CollectionsKt.emptyList());
            VideoRenderManager videoRenderManager4 = conversation.getVideoRenderManager();
            Intrinsics.checkNotNull(conversationVideoTrackParticipantKeyBuild);
            videoRenderManager4.setRenderers(conversationVideoTrackParticipantKeyBuild, renderers);
            return;
        }
        VideoRenderManager videoRenderManager5 = conversation.getVideoRenderManager();
        Intrinsics.checkNotNull(conversationVideoTrackParticipantKeyBuild);
        videoRenderManager5.setRenderers(conversationVideoTrackParticipantKeyBuild, CollectionsKt.emptyList());
        VideoRenderManager videoRenderManager6 = conversation.getVideoRenderManager();
        Intrinsics.checkNotNull(conversationVideoTrackParticipantKeyBuild2);
        videoRenderManager6.setRenderers(conversationVideoTrackParticipantKeyBuild2, CollectionsKt.emptyList());
    }

    public final void switchCamera() {
        Runnable runnable = this.afterSwitchCameraRunnable;
        if (runnable != null) {
            Utils.INSTANCE.cancelRunOnUiThread(runnable);
        }
        Utils utils = Utils.INSTANCE;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.switchCamera$lambda$59(this.f$0);
            }
        });
        Conversation conversation = this.conversation;
        String joinLink = conversation != null ? conversation.getJoinLink() : null;
        long j = (joinLink == null || StringsKt.isBlank(joinLink)) ? 500L : CAMERA_GROUP_TIMEOUT_MS;
        Runnable runnable2 = new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.setCameraEnabled(true);
            }
        };
        utils.runOnUiThreadDelayed(runnable2, j);
        this.afterSwitchCameraRunnable = runnable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void switchCamera$lambda$59(DahlCallManager dahlCallManager) {
        CameraManager cameraManager;
        Conversation conversation = dahlCallManager.conversation;
        if (conversation == null || (cameraManager = conversation.getCameraManager()) == null) {
            return;
        }
        cameraManager.switchCamera(null);
    }

    public final void enableCamera(final boolean z) {
        setCameraEnabled(true);
        Runnable runnable = this.afterSwitchCameraRunnable;
        if (runnable != null) {
            Utils.INSTANCE.cancelRunOnUiThread(runnable);
        }
        Utils utils = Utils.INSTANCE;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.enableCamera$lambda$63(this.f$0, z);
            }
        });
        Conversation conversation = this.conversation;
        String joinLink = conversation != null ? conversation.getJoinLink() : null;
        long j = (joinLink == null || StringsKt.isBlank(joinLink)) ? 500L : CAMERA_GROUP_TIMEOUT_MS;
        Runnable runnable2 = new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.setCameraEnabled(true);
            }
        };
        utils.runOnUiThreadDelayed(runnable2, j);
        this.afterSwitchCameraRunnable = runnable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableCamera$lambda$63(DahlCallManager dahlCallManager, boolean z) {
        CameraManager cameraManager;
        Conversation conversation = dahlCallManager.conversation;
        if (conversation == null || (cameraManager = conversation.getCameraManager()) == null) {
            return;
        }
        cameraManager.switchCamera(new CameraParams(z ? CameraParams.Facing.FRONT : CameraParams.Facing.BACK));
    }

    public final void setAudioDevice(AudioDeviceType type) {
        final CallsAudioManager.AudioDeviceType audioDeviceType;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case 1:
                audioDeviceType = CallsAudioManager.AudioDeviceType.BLUETOOTH;
                break;
            case 2:
                audioDeviceType = CallsAudioManager.AudioDeviceType.WIRED_HEADSET;
                break;
            case 3:
                audioDeviceType = CallsAudioManager.AudioDeviceType.EARPIECE;
                break;
            case 4:
                audioDeviceType = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
                break;
            case 5:
                audioDeviceType = CallsAudioManager.AudioDeviceType.NONE;
                break;
            case 6:
                audioDeviceType = CallsAudioManager.AudioDeviceType.BLUETOOTH_INTENT;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        CallsAudioManager callsAudioManager = this.audioManager;
        if (callsAudioManager != null) {
            callsAudioManager.setAudioDeviceTypeAsync(audioDeviceType, new Function0() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DahlCallManager.setAudioDevice$lambda$66(audioDeviceType, this);
                }
            }, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DahlCallManager.setAudioDevice$lambda$67(audioDeviceType, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAudioDevice$lambda$66(CallsAudioManager.AudioDeviceType audioDeviceType, DahlCallManager dahlCallManager) {
        CallsAudioDeviceInfo currentDevice;
        Napier napier = Napier.INSTANCE;
        CallsAudioManager callsAudioManager = dahlCallManager.audioManager;
        Napier.d$default(napier, "Set audio device: " + audioDeviceType + " " + ((callsAudioManager == null || (currentDevice = callsAudioManager.getCurrentDevice()) == null) ? null : currentDevice.getDeviceType()), null, null, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAudioDevice$lambda$67(CallsAudioManager.AudioDeviceType audioDeviceType, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Napier.e$default(Napier.INSTANCE, "Set audio device type error: " + audioDeviceType, it, null, 4, null);
        return Unit.INSTANCE;
    }

    public final void switchToSpeaker(boolean z, final Function0 onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        CallsAudioManager callsAudioManager = this.audioManager;
        if (callsAudioManager != null) {
            CallsAudioManager.setSpeakerEnabledAsync$default(callsAudioManager, z, false, new Function0() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DahlCallManager.switchToSpeaker$lambda$69(onComplete);
                }
            }, new Function1() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DahlCallManager.switchToSpeaker$lambda$70((Throwable) obj);
                }
            }, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit switchToSpeaker$lambda$69(final Function0 function0) {
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit switchToSpeaker$lambda$70(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Napier.e$default(Napier.INSTANCE, "Switch to speaker error.", e, null, 4, null);
        return Unit.INSTANCE;
    }

    public final void initRenderer(DahlTextureViewRenderer renderer, RendererCommon.RendererEvents rendererEvents) {
        VideoRenderManager videoRenderManager;
        CallOpenGLRenderer callRenderer;
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Conversation conversation = this.conversation;
        if (conversation == null || (videoRenderManager = conversation.getVideoRenderManager()) == null || (callRenderer = videoRenderManager.getCallRenderer()) == null) {
            return;
        }
        renderer.init$DahlCalls_release(callRenderer, rendererEvents, new GlRectDrawer());
    }

    public final void updateParticipantViewSize(long j, int i, boolean z) {
        if (!z || i <= 0) {
            if (this.visibleParticipantViewSizes.remove(Long.valueOf(j)) != null) {
                requestVideoForParticipants();
                return;
            }
            return;
        }
        Integer num = this.visibleParticipantViewSizes.get(Long.valueOf(j));
        this.visibleParticipantViewSizes.put(Long.valueOf(j), Integer.valueOf(i));
        if (num == null || Math.abs(num.intValue() - i) > 100) {
            requestVideoForParticipants();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestVideoForParticipants() {
        if (this.participantsVideoRequestScheduled) {
            return;
        }
        this.participantsVideoRequestScheduled = true;
        Utils.INSTANCE.runOnUiThreadDelayed(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.requestVideoForParticipants$lambda$73(this.f$0);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestVideoForParticipants$lambda$73(DahlCallManager dahlCallManager) {
        dahlCallManager.requestVideoForParticipantsImmediate();
        dahlCallManager.participantsVideoRequestScheduled = false;
    }

    private final void requestVideoForParticipantsImmediate() {
        Object obj;
        Conversation conversation = this.conversation;
        if (conversation != null && conversation.getNetworkConnectionManager().getTopology() == Topology.SERVER) {
            ArrayList arrayList = new ArrayList();
            Napier.d$default(Napier.INSTANCE, "Updating video for " + this.visibleParticipantViewSizes.size() + " visible participants", null, null, 6, null);
            for (Map.Entry<Long, Integer> entry : this.visibleParticipantViewSizes.entrySet()) {
                long jLongValue = entry.getKey().longValue();
                int iIntValue = entry.getValue().intValue();
                Iterator<E> it = conversation.getParticipants().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ParticipantId externalId = ((ConversationParticipant) next).getExternalId();
                    if (Intrinsics.areEqual(externalId != null ? externalId.id : null, String.valueOf(jLongValue))) {
                        obj = next;
                        break;
                    }
                }
                ConversationParticipant conversationParticipant = (ConversationParticipant) obj;
                if (conversationParticipant == null) {
                    Napier.w$default(Napier.INSTANCE, "Participant " + jLongValue + " not found in conversation", null, null, 6, null);
                } else if (!Intrinsics.areEqual(conversationParticipant.getExternalId(), conversation.getMe().getExternalId())) {
                    Pair optimalResolution = getOptimalResolution(iIntValue);
                    int iIntValue2 = ((Number) optimalResolution.component1()).intValue();
                    int iIntValue3 = ((Number) optimalResolution.component2()).intValue();
                    if (conversationParticipant.isScreenCaptureEnabled()) {
                        try {
                            arrayList.add(new ConversationDisplayLayoutItem(new ConversationVideoTrackParticipantKey.Builder().setParticipantId(conversationParticipant.getExternalId()).setType(VideoTrackType.SCREEN_CAPTURE).build(), new VideoDisplayLayout.Builder().setWidth(iIntValue2).setHeight(iIntValue3).setFit(VideoDisplayLayout.Fit.CONTAIN).build()));
                            Napier.d$default(Napier.INSTANCE, "Added SCREEN for " + jLongValue, null, null, 6, null);
                        } catch (Exception e) {
                            Napier.e$default(Napier.INSTANCE, "Failed to add SCREEN for " + jLongValue, e, null, 4, null);
                        }
                    } else if (conversationParticipant.isVideoEnabled()) {
                        try {
                            arrayList.add(new ConversationDisplayLayoutItem(new ConversationVideoTrackParticipantKey.Builder().setParticipantId(conversationParticipant.getExternalId()).setType(VideoTrackType.VIDEO).build(), new VideoDisplayLayout.Builder().setWidth(iIntValue2).setHeight(iIntValue3).setFit(VideoDisplayLayout.Fit.COVER).build()));
                            Napier.d$default(Napier.INSTANCE, "Added VIDEO " + iIntValue2 + "x" + iIntValue3 + " for " + jLongValue, null, null, 6, null);
                        } catch (Exception e2) {
                            Napier.e$default(Napier.INSTANCE, "Failed to add VIDEO for " + jLongValue, e2, null, 4, null);
                        }
                    }
                }
            }
            try {
                conversation.getDisplayLayoutSender().sendDisplayLayouts(arrayList);
                Napier.w$default(Napier.INSTANCE, "Sent " + arrayList.size() + " layouts for " + this.visibleParticipantViewSizes.size() + " visible participants", null, null, 6, null);
            } catch (Exception e3) {
                Napier.e$default(Napier.INSTANCE, "Failed to send display layouts", e3, null, 4, null);
            }
        }
    }

    private final Pair getOptimalResolution(int i) {
        if (i <= 200) {
            return TuplesKt.to(320, 180);
        }
        if (i <= VIEW_SIZE_MEDIUM_PX) {
            return TuplesKt.to(480, 270);
        }
        if (i <= VIEW_SIZE_LARGE_PX) {
            return TuplesKt.to(640, 360);
        }
        if (i <= VIEW_SIZE_XLARGE_PX) {
            return TuplesKt.to(960, 540);
        }
        return TuplesKt.to(1280, 720);
    }

    private final List<Participant> getParticipants(Conversation conversation) {
        ParticipantCollection participants = conversation.getParticipants();
        ArrayList arrayList = new ArrayList();
        for (Object obj : participants) {
            if (!this.justAddedParticipants.contains(((ConversationParticipant) obj).getExternalId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Participant((ConversationParticipant) it.next(), this.participantsNames));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateParticipants() {
        if (this.afterSwitchCameraRunnable == null && !this.participantsUpdateScheduled) {
            this.participantsUpdateScheduled = true;
            Utils.INSTANCE.runOnUiThreadDelayed(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda33
                @Override // java.lang.Runnable
                public final void run() {
                    DahlCallManager.updateParticipants$lambda$77(this.f$0);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateParticipants$lambda$77(DahlCallManager dahlCallManager) {
        dahlCallManager.updateParticipantsImmediate();
        dahlCallManager.participantsUpdateScheduled = false;
    }

    private final void updateParticipantsImmediate() {
        final List<Participant> listEmptyList;
        Conversation conversation = this.conversation;
        if (conversation == null || (listEmptyList = getParticipants(conversation)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.updateParticipantsImmediate$lambda$79(this.f$0, listEmptyList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateParticipantsImmediate$lambda$79(DahlCallManager dahlCallManager, List list) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onCallParticipantsUpdated(list);
        }
    }

    static /* synthetic */ void handleStateChange$default(DahlCallManager dahlCallManager, Conversation.State state, ConversationEndReason conversationEndReason, int i, Object obj) {
        if ((i & 2) != 0) {
            conversationEndReason = null;
        }
        dahlCallManager.handleStateChange(state, conversationEndReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleStateChange(final Conversation.State state, final ConversationEndReason conversationEndReason) {
        if ((state == null ? -1 : WhenMappings.$EnumSwitchMapping$2[state.ordinal()]) == 1) {
            CallsAudioManager callsAudioManager = this.audioManager;
            if (callsAudioManager != null) {
                CallsAudioManager.changeStateAsync$default(callsAudioManager, CallsAudioManager.State.CONVERSATION, null, null, 6, null);
            }
        } else {
            CallsAudioManager callsAudioManager2 = this.audioManager;
            if (callsAudioManager2 != null) {
                CallsAudioManager.changeStateAsync$default(callsAudioManager2, CallsAudioManager.State.IDLE, null, null, 6, null);
            }
        }
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager.handleStateChange$lambda$80(this.f$0, state, conversationEndReason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleStateChange$lambda$80(DahlCallManager dahlCallManager, Conversation.State state, ConversationEndReason conversationEndReason) {
        Listener listener = dahlCallManager.listener;
        if (listener != null) {
            listener.onStateChanged(dahlCallManager.getState(state, conversationEndReason));
        }
    }

    static /* synthetic */ CallState getState$default(DahlCallManager dahlCallManager, Conversation.State state, ConversationEndReason conversationEndReason, int i, Object obj) {
        if ((i & 2) != 0) {
            conversationEndReason = null;
        }
        return dahlCallManager.getState(state, conversationEndReason);
    }

    private final CallState getState(Conversation.State state, ConversationEndReason conversationEndReason) {
        EndReason endReason;
        if (conversationEndReason == null) {
            endReason = null;
        } else if (Intrinsics.areEqual(conversationEndReason, ConversationEndReason.Busy.INSTANCE)) {
            endReason = EndReason.Busy;
        } else if (Intrinsics.areEqual(conversationEndReason, ConversationEndReason.CallTimeout.INSTANCE)) {
            endReason = EndReason.Timeout;
        } else if (Intrinsics.areEqual(conversationEndReason, ConversationEndReason.Hangup.INSTANCE)) {
            endReason = EndReason.Hangup;
        } else if (Intrinsics.areEqual(conversationEndReason, ConversationEndReason.Missed.INSTANCE)) {
            endReason = EndReason.Missed;
        } else if (Intrinsics.areEqual(conversationEndReason, ConversationEndReason.Rejected.INSTANCE)) {
            endReason = EndReason.Rejected;
        } else {
            endReason = Intrinsics.areEqual(conversationEndReason, ConversationEndReason.Banned.INSTANCE) ? EndReason.Banned : EndReason.Unknown;
        }
        switch (state == null ? -1 : WhenMappings.$EnumSwitchMapping$2[state.ordinal()]) {
            case 1:
                return CallState.Connected.INSTANCE;
            case 2:
            case 3:
            case 4:
            case 5:
                return CallState.Connecting.INSTANCE;
            case 6:
                if (endReason == null) {
                    endReason = EndReason.Unknown;
                }
                return new CallState.Ended(endReason);
            default:
                return CallState.Connecting.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: DahlCallManager.kt */
    public static abstract class CallState {
        public /* synthetic */ CallState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class Ringing extends CallState {
            public static final Ringing INSTANCE = new Ringing();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Ringing);
            }

            public int hashCode() {
                return -850206303;
            }

            public String toString() {
                return "Ringing";
            }

            private Ringing() {
                super(null);
            }
        }

        private CallState() {
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class Connecting extends CallState {
            public static final Connecting INSTANCE = new Connecting();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Connecting);
            }

            public int hashCode() {
                return 1412457065;
            }

            public String toString() {
                return "Connecting";
            }

            private Connecting() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class Connected extends CallState {
            public static final Connected INSTANCE = new Connected();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Connected);
            }

            public int hashCode() {
                return -1894099656;
            }

            public String toString() {
                return "Connected";
            }

            private Connected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class Ended extends CallState {
            private final EndReason reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ended(EndReason reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final EndReason getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class Failed extends CallState {
            public static final Failed INSTANCE = new Failed();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Failed);
            }

            public int hashCode() {
                return -1348339602;
            }

            public String toString() {
                return "Failed";
            }

            private Failed() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class Banned extends CallState {
            public static final Banned INSTANCE = new Banned();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Banned);
            }

            public int hashCode() {
                return -1462705329;
            }

            public String toString() {
                return "Banned";
            }

            private Banned() {
                super(null);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DahlCallManager.kt */
    public static final class EndReason {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EndReason[] $VALUES;
        public static final EndReason Hangup = new EndReason("Hangup", 0);
        public static final EndReason Missed = new EndReason("Missed", 1);
        public static final EndReason Rejected = new EndReason("Rejected", 2);
        public static final EndReason Busy = new EndReason("Busy", 3);
        public static final EndReason Timeout = new EndReason("Timeout", 4);
        public static final EndReason Banned = new EndReason("Banned", 5);
        public static final EndReason Unknown = new EndReason("Unknown", 6);

        private static final /* synthetic */ EndReason[] $values() {
            return new EndReason[]{Hangup, Missed, Rejected, Busy, Timeout, Banned, Unknown};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        private EndReason(String str, int i) {
        }

        static {
            EndReason[] endReasonArr$values = $values();
            $VALUES = endReasonArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(endReasonArr$values);
        }

        public static EndReason valueOf(String str) {
            return (EndReason) Enum.valueOf(EndReason.class, str);
        }

        public static EndReason[] values() {
            return (EndReason[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: DahlCallManager.kt */
    public static abstract class LogEvent {
        private final String callId;
        private final long selfId;
        private final String type;
        private final long userId;

        public /* synthetic */ LogEvent(String str, long j, long j2, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, j2, str2);
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class CallInvite extends LogEvent {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CallInvite(String callId, long j, long j2) {
                super(callId, j, j2, "call.invite", null);
                Intrinsics.checkNotNullParameter(callId, "callId");
            }
        }

        private LogEvent(String str, long j, long j2, String str2) {
            this.callId = str;
            this.selfId = j;
            this.userId = j2;
            this.type = str2;
        }

        public final String getCallId() {
            return this.callId;
        }

        public final long getSelfId() {
            return this.selfId;
        }

        public final String getType() {
            return this.type;
        }

        public final long getUserId() {
            return this.userId;
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class CallJoin extends LogEvent {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CallJoin(String callId, long j, long j2) {
                super(callId, j, j2, "call.join", null);
                Intrinsics.checkNotNullParameter(callId, "callId");
            }
        }

        /* JADX INFO: compiled from: DahlCallManager.kt */
        public static final class CallLeave extends LogEvent {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CallLeave(String callId, long j, long j2) {
                super(callId, j, j2, "call.leave", null);
                Intrinsics.checkNotNullParameter(callId, "callId");
            }
        }
    }
}
