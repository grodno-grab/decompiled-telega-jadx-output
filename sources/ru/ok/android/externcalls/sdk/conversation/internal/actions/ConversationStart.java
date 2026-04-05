package ru.ok.android.externcalls.sdk.conversation.internal.actions;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.functions.Function;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.webrtc.PeerConnection;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.api.CallInfo;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.externcalls.sdk.api.delegate.StartConversationDelegate;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.externcalls.sdk.exception.Domain;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.sdk.api.ApiAppKeyProvider;
import ru.ok.android.sdk.api.ApiDeviceIdProvider;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: ConversationStart.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationStart implements Action {
    private static final Companion Companion = new Companion(null);
    private final ApiAppKeyProvider appKeyProvider;
    private final ConversationIdProvider conversationIdProvider;
    private final ApiDeviceIdProvider deviceIdProvider;
    private final Domain emulatedCallStartError;
    private final boolean isNewCallFinishStatEnabled;
    private final boolean isServerUnavailableEmulationEnabled;
    private final boolean isStartCallByExternalIdsEnabled;
    private final RTCLog logger;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    private final ConversationParticipant f5me;
    private final OkApiServiceInternal okApiServiceInternal;
    private final ParticipantStore store;

    /* JADX INFO: compiled from: ConversationStart.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Domain.values().length];
            try {
                iArr[Domain.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Domain.SERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Domain.EXTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean isFastStartEnabled() {
        return false;
    }

    public ConversationStart(OkApiServiceInternal okApiServiceInternal, ApiDeviceIdProvider apiDeviceIdProvider, ApiAppKeyProvider apiAppKeyProvider, StartConversationDelegate startConversationDelegate, ConversationIdProvider conversationIdProvider, boolean z, ParticipantStore store, ConversationParticipant me2, boolean z2, Domain domain, boolean z3, RTCLog logger) {
        Intrinsics.checkNotNullParameter(okApiServiceInternal, "okApiServiceInternal");
        Intrinsics.checkNotNullParameter(conversationIdProvider, "conversationIdProvider");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(me2, "me");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.okApiServiceInternal = okApiServiceInternal;
        this.deviceIdProvider = apiDeviceIdProvider;
        this.appKeyProvider = apiAppKeyProvider;
        this.conversationIdProvider = conversationIdProvider;
        this.isStartCallByExternalIdsEnabled = z;
        this.store = store;
        this.f5me = me2;
        this.isNewCallFinishStatEnabled = z2;
        this.emulatedCallStartError = domain;
        this.isServerUnavailableEmulationEnabled = z3;
        this.logger = logger;
    }

    /* JADX INFO: compiled from: ConversationStart.kt */
    public static final class Params implements ActionParams {
        private final boolean createLink;
        private final ConversationParticipant opponent;
        private final ConversationParams providedParams;
        private final StartCallApiParams startCallApiParams;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return Intrinsics.areEqual(this.providedParams, params.providedParams) && this.createLink == params.createLink && Intrinsics.areEqual(this.opponent, params.opponent) && Intrinsics.areEqual(this.startCallApiParams, params.startCallApiParams);
        }

        public int hashCode() {
            ConversationParams conversationParams = this.providedParams;
            int iHashCode = (((conversationParams == null ? 0 : conversationParams.hashCode()) * 31) + Boolean.hashCode(this.createLink)) * 31;
            ConversationParticipant conversationParticipant = this.opponent;
            return ((iHashCode + (conversationParticipant != null ? conversationParticipant.hashCode() : 0)) * 31) + this.startCallApiParams.hashCode();
        }

        public String toString() {
            return "Params(providedParams=" + this.providedParams + ", createLink=" + this.createLink + ", opponent=" + this.opponent + ", startCallApiParams=" + this.startCallApiParams + ")";
        }

        public Params(ConversationParams conversationParams, boolean z, ConversationParticipant conversationParticipant, StartCallApiParams startCallApiParams) {
            Intrinsics.checkNotNullParameter(startCallApiParams, "startCallApiParams");
            this.providedParams = conversationParams;
            this.createLink = z;
            this.opponent = conversationParticipant;
            this.startCallApiParams = startCallApiParams;
        }

        public final ConversationParams getProvidedParams() {
            return this.providedParams;
        }

        public final boolean getCreateLink() {
            return this.createLink;
        }

        public final ConversationParticipant getOpponent() {
            return this.opponent;
        }

        public final StartCallApiParams getStartCallApiParams() {
            return this.startCallApiParams;
        }
    }

    /* JADX INFO: compiled from: ConversationStart.kt */
    public static final class Result {
        private final CallInfo callInfo;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Result) && Intrinsics.areEqual(this.callInfo, ((Result) obj).callInfo);
        }

        public int hashCode() {
            return this.callInfo.hashCode();
        }

        public String toString() {
            return "Result(callInfo=" + this.callInfo + ")";
        }

        public Result(CallInfo callInfo) {
            Intrinsics.checkNotNullParameter(callInfo, "callInfo");
            this.callInfo = callInfo;
        }

        public final CallInfo getCallInfo() {
            return this.callInfo;
        }
    }

    @Override // ru.ok.android.externcalls.sdk.conversation.internal.actions.Action
    public Single execute(Params params) {
        Single map;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.isServerUnavailableEmulationEnabled) {
            map = Single.error(new ApiInvocationException(2, "Emulated service unavailable"));
        } else {
            if (this.isStartCallByExternalIdsEnabled) {
                OkApiServiceInternal okApiServiceInternal = this.okApiServiceInternal;
                ConversationParams providedParams = params.getProvidedParams();
                String turnServers = parseTurnServers(providedParams != null ? providedParams.stunTurnServers : null);
                String conversationId = this.conversationIdProvider.getConversationId();
                boolean createLink = params.getCreateLink();
                ConversationParticipant opponent = params.getOpponent();
                ParticipantStore participantStore = this.store;
                ParticipantId externalId = this.f5me.getExternalId();
                Intrinsics.checkNotNullExpressionValue(externalId, "getExternalId(...)");
                map = okApiServiceInternal.startConversationWithExternalIds(turnServers, conversationId, createLink, opponent, collectOpponentExternalIds(participantStore, externalId), params.getStartCallApiParams()).map(new Function() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.ConversationStart.execute.3
                    @Override // io.reactivex.rxjava3.functions.Function
                    public final CallInfo apply(CallInfo p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        return ConversationStart.this.maybeEmulateError(p0);
                    }
                });
            } else {
                OkApiServiceInternal okApiServiceInternal2 = this.okApiServiceInternal;
                ConversationParams providedParams2 = params.getProvidedParams();
                String turnServers2 = parseTurnServers(providedParams2 != null ? providedParams2.stunTurnServers : null);
                String conversationId2 = this.conversationIdProvider.getConversationId();
                boolean createLink2 = params.getCreateLink();
                ConversationParticipant opponent2 = params.getOpponent();
                ParticipantStore participantStore2 = this.store;
                CallParticipant.ParticipantId internalId = this.f5me.getInternalId();
                Intrinsics.checkNotNullExpressionValue(internalId, "getInternalId(...)");
                map = okApiServiceInternal2.startConversation(turnServers2, conversationId2, createLink2, opponent2, collectOpponentInternalIds(participantStore2, internalId), params.getStartCallApiParams()).map(new Function() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.ConversationStart.execute.4
                    @Override // io.reactivex.rxjava3.functions.Function
                    public final CallInfo apply(CallInfo p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        return ConversationStart.this.maybeEmulateError(p0);
                    }
                });
            }
        }
        Single map2 = map.map(new Function() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.ConversationStart.execute.5
            @Override // io.reactivex.rxjava3.functions.Function
            public final Result apply(CallInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new Result(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CallInfo maybeEmulateError(CallInfo callInfo) throws ApiInvocationException, IOException {
        Domain domain = this.emulatedCallStartError;
        int i = domain == null ? -1 : WhenMappings.$EnumSwitchMapping$0[domain.ordinal()];
        if (i == 1) {
            throw new IOException("test network error");
        }
        if (i == 2) {
            throw new ApiInvocationException(2, "test server error");
        }
        if (i != 3) {
            return callInfo;
        }
        throw new ApiInvocationException(1104, "test external error");
    }

    private final String parseTurnServers(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                PeerConnection.IceServer iceServer = (PeerConnection.IceServer) obj;
                if ((iceServer != null ? iceServer.hostname : null) != null) {
                    String hostname = iceServer.hostname;
                    Intrinsics.checkNotNullExpressionValue(hostname, "hostname");
                    if (StringsKt.startsWith$default(hostname, "turn", false, 2, (Object) null)) {
                        arrayList.add(obj);
                    }
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.COMMA, null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.ConversationStart.parseTurnServers.2
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(PeerConnection.IceServer iceServer2) {
                    String str = iceServer2 != null ? iceServer2.hostname : null;
                    return str == null ? "" : str;
                }
            }, 30, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    private final List collectOpponentInternalIds(ParticipantStore participantStore, CallParticipant.ParticipantId participantId) {
        ArrayList arrayList = new ArrayList();
        Iterator it = participantStore.iterator();
        while (it.hasNext()) {
            ConversationParticipant conversationParticipant = (ConversationParticipant) it.next();
            if (conversationParticipant.getInternalId() != null && !Intrinsics.areEqual(conversationParticipant.getInternalId(), participantId)) {
                arrayList.add(Long.valueOf(conversationParticipant.getInternalId().id));
            }
        }
        return arrayList;
    }

    private final List collectOpponentExternalIds(ParticipantStore participantStore, ParticipantId participantId) {
        ArrayList arrayList = new ArrayList();
        Iterator it = participantStore.iterator();
        while (it.hasNext()) {
            ConversationParticipant conversationParticipant = (ConversationParticipant) it.next();
            if (conversationParticipant.getExternalId() != null && !Intrinsics.areEqual(conversationParticipant.getExternalId(), participantId)) {
                String id = conversationParticipant.getExternalId().id;
                Intrinsics.checkNotNullExpressionValue(id, "id");
                arrayList.add(id);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: ConversationStart.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
