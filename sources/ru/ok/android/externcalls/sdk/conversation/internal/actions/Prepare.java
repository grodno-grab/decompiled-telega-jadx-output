package ru.ok.android.externcalls.sdk.conversation.internal.actions;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleSource;
import io.reactivex.rxjava3.functions.BiConsumer;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.functions.Function3;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.commons.util.Optional;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.externcalls.sdk.api.retry.RetryKt;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.externcalls.sdk.id.ExternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.InternalIdsResolver;
import ru.ok.android.externcalls.sdk.id.mapping.MappingContext;
import ru.ok.android.externcalls.sdk.id.peer.PeerIdGenerator;
import ru.ok.android.externcalls.sdk.stat.warmup.ConversationPreparedStat;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.CidExtKt;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: Prepare.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Prepare implements Action {
    private static final Companion Companion = new Companion(null);
    private final CallParams callParams;
    private final ConversationIdProvider cidProvider;
    private final ExternalIdsResolver externalIdsResolver;
    private final InternalIdsResolver internalIdsResolver;
    private final boolean isAnswer;
    private final boolean isCaller;
    private final boolean isFastStartEnabled;
    private final RTCLog log;
    private final OkApiServiceInternal okApiServiceInternal;
    private final PeerIdGenerator peerIdGenerator;
    private final ConversationPreparedStat preparedStat;
    private final ConversationParams providedParams;
    private final StartCallApiParams startCallApiParams;

    public Prepare(OkApiServiceInternal okApiServiceInternal, ConversationIdProvider cidProvider, ConversationParams conversationParams, InternalIdsResolver internalIdsResolver, ExternalIdsResolver externalIdsResolver, StartCallApiParams startCallApiParams, PeerIdGenerator peerIdGenerator, ConversationPreparedStat preparedStat, boolean z, boolean z2, RTCLog log, CallParams callParams, boolean z3) {
        Intrinsics.checkNotNullParameter(okApiServiceInternal, "okApiServiceInternal");
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        Intrinsics.checkNotNullParameter(internalIdsResolver, "internalIdsResolver");
        Intrinsics.checkNotNullParameter(externalIdsResolver, "externalIdsResolver");
        Intrinsics.checkNotNullParameter(startCallApiParams, "startCallApiParams");
        Intrinsics.checkNotNullParameter(peerIdGenerator, "peerIdGenerator");
        Intrinsics.checkNotNullParameter(preparedStat, "preparedStat");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        this.okApiServiceInternal = okApiServiceInternal;
        this.cidProvider = cidProvider;
        this.providedParams = conversationParams;
        this.internalIdsResolver = internalIdsResolver;
        this.externalIdsResolver = externalIdsResolver;
        this.startCallApiParams = startCallApiParams;
        this.peerIdGenerator = peerIdGenerator;
        this.preparedStat = preparedStat;
        this.isAnswer = z;
        this.isCaller = z2;
        this.log = log;
        this.callParams = callParams;
        this.isFastStartEnabled = z3;
    }

    /* JADX INFO: compiled from: Prepare.kt */
    public interface PrepareParams extends ActionParams {

        /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare$PrepareParams$Prepare, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Prepare.kt */
        public static final class C0061Prepare implements PrepareParams {
            public static final C0061Prepare INSTANCE = new C0061Prepare();

            private C0061Prepare() {
            }
        }

        /* JADX INFO: compiled from: Prepare.kt */
        public static final class PrepareJoin implements PrepareParams {
            private final String anonToken;
            private final String initialJoinLink;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PrepareJoin)) {
                    return false;
                }
                PrepareJoin prepareJoin = (PrepareJoin) obj;
                return Intrinsics.areEqual(this.initialJoinLink, prepareJoin.initialJoinLink) && Intrinsics.areEqual(this.anonToken, prepareJoin.anonToken);
            }

            public int hashCode() {
                String str = this.initialJoinLink;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.anonToken;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "PrepareJoin(initialJoinLink=" + this.initialJoinLink + ", anonToken=" + this.anonToken + ")";
            }

            public PrepareJoin(String str, String str2) {
                this.initialJoinLink = str;
                this.anonToken = str2;
            }

            public final String getAnonToken() {
                return this.anonToken;
            }

            public final String getInitialJoinLink() {
                return this.initialJoinLink;
            }
        }
    }

    /* JADX INFO: compiled from: Prepare.kt */
    public static final class PrepareResult {
        private final ConversationParams conversationParams;
        private final Set unresolvedParticipantIds;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrepareResult)) {
                return false;
            }
            PrepareResult prepareResult = (PrepareResult) obj;
            return Intrinsics.areEqual(this.conversationParams, prepareResult.conversationParams) && Intrinsics.areEqual(this.unresolvedParticipantIds, prepareResult.unresolvedParticipantIds);
        }

        public int hashCode() {
            ConversationParams conversationParams = this.conversationParams;
            return ((conversationParams == null ? 0 : conversationParams.hashCode()) * 31) + this.unresolvedParticipantIds.hashCode();
        }

        public String toString() {
            return "PrepareResult(conversationParams=" + this.conversationParams + ", unresolvedParticipantIds=" + this.unresolvedParticipantIds + ")";
        }

        public PrepareResult(ConversationParams conversationParams, Set unresolvedParticipantIds) {
            Intrinsics.checkNotNullParameter(unresolvedParticipantIds, "unresolvedParticipantIds");
            this.conversationParams = conversationParams;
            this.unresolvedParticipantIds = unresolvedParticipantIds;
        }

        public final ConversationParams getConversationParams() {
            return this.conversationParams;
        }

        public final Set getUnresolvedParticipantIds() {
            return this.unresolvedParticipantIds;
        }
    }

    @Override // ru.ok.android.externcalls.sdk.conversation.internal.actions.Action
    public Single execute(PrepareParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof PrepareParams.C0061Prepare) {
            return executeSimple();
        }
        if (!(params instanceof PrepareParams.PrepareJoin)) {
            throw new NoWhenBranchMatchedException();
        }
        PrepareParams.PrepareJoin prepareJoin = (PrepareParams.PrepareJoin) params;
        return executeWithJoinLink(prepareJoin.getInitialJoinLink(), prepareJoin.getAnonToken());
    }

    private final Single executeSimple() {
        if (this.isFastStartEnabled) {
            Single singleObserveOn = Single.just(new PrepareResult(null, SetsKt.emptySet())).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNull(singleObserveOn);
            return singleObserveOn;
        }
        return prepareImpl(false, new Function0() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.executeSimple.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Single invoke() {
                if (Prepare.this.providedParams != null || Prepare.this.isCaller) {
                    ConversationParams conversationParams = Prepare.this.providedParams;
                    Optional optionalOf = conversationParams != null ? Optional.of(conversationParams) : null;
                    if (optionalOf == null) {
                        optionalOf = Optional.empty();
                        Intrinsics.checkNotNullExpressionValue(optionalOf, "empty(...)");
                    }
                    Single singleJust = Single.just(optionalOf);
                    Intrinsics.checkNotNull(singleJust);
                    return singleJust;
                }
                Single map = Prepare.this.okApiServiceInternal.getConversationParams(null, !Prepare.this.isAnswer, Prepare.this.isAnswer ? Prepare.this.cidProvider.getConversationId() : null).observeOn(AndroidSchedulers.mainThread()).map(new Function() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.executeSimple.1.2
                    @Override // io.reactivex.rxjava3.functions.Function
                    public final Optional apply(ConversationParams it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Optional.of(it);
                    }
                });
                Intrinsics.checkNotNull(map);
                return map;
            }
        });
    }

    private final Single retryForApiCall(Single single) {
        if (this.isAnswer) {
            return RetryKt.retryApiCallForIncoming(single, this.log);
        }
        return RetryKt.retryApiCallForOutgoing(single, this.log);
    }

    private final Single executeWithJoinLink(final String str, final String str2) {
        return prepareImpl(true, new Function0() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.executeWithJoinLink.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Single invoke() {
                Single singleJoinConversationByLink = Prepare.this.okApiServiceInternal.joinConversationByLink(str, str2, Prepare.this.peerIdGenerator.generatePeerId(), Prepare.this.startCallApiParams);
                final Prepare prepare = Prepare.this;
                Single map = singleJoinConversationByLink.doOnSuccess(new Consumer() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.executeWithJoinLink.1.1
                    @Override // io.reactivex.rxjava3.functions.Consumer
                    public final void accept(ConversationParams params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Prepare prepare2 = prepare;
                        if (params.id != null) {
                            ConversationIdProvider conversationIdProvider = prepare2.cidProvider;
                            String id = params.id;
                            Intrinsics.checkNotNullExpressionValue(id, "id");
                            CidExtKt.update(conversationIdProvider, id);
                        }
                    }
                }).map(new Function() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.executeWithJoinLink.1.2
                    @Override // io.reactivex.rxjava3.functions.Function
                    public final Optional apply(ConversationParams it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Optional.of(it);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }
        });
    }

    private final Single prepareImpl(boolean z, Function0 function0) {
        Single singleDoOnEvent = getPrepareResult(z, function0).observeOn(AndroidSchedulers.mainThread()).doOnEvent(new BiConsumer() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.prepareImpl.1
            @Override // io.reactivex.rxjava3.functions.BiConsumer
            public final void accept(PrepareResult prepareResult, Throwable th) {
                Prepare.this.preparedStat.onConversationPrepared();
                if (th != null) {
                    Prepare.this.log.logException("ConversationPrepare", "Conversation prepare failed", th);
                } else {
                    Prepare.this.log.log("ConversationPrepare", "Conversation prepared");
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnEvent, "doOnEvent(...)");
        return singleDoOnEvent;
    }

    private final Single getPrepareResult(boolean z, Function0 function0) {
        if (this.callParams.getExperiments().isStartCallByExternalIdEnabled() && (this.isCaller || z)) {
            return getPrepareResultWithoutInternalIds(function0);
        }
        return getPrepareResultWithInternalIds(function0, new MappingContext(this.log, this.callParams.getExperiments().isIdsMappersLoggingEnabled()));
    }

    private final Single getPrepareResultWithoutInternalIds(Function0 function0) {
        Single map = ((Single) function0.invoke()).map(new Function() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.getPrepareResultWithoutInternalIds.1
            @Override // io.reactivex.rxjava3.functions.Function
            public final PrepareResult apply(Optional params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return new PrepareResult(params.isPresent() ? (ConversationParams) params.get() : null, SetsKt.emptySet());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    private final Single getPrepareResultWithInternalIds(Function0 function0, MappingContext mappingContext) {
        SingleSource singleSource = (SingleSource) function0.invoke();
        Single singleResolveIdsAndGetFailed = this.internalIdsResolver.resolveIdsAndGetFailed(mappingContext);
        Intrinsics.checkNotNullExpressionValue(singleResolveIdsAndGetFailed, "resolveIdsAndGetFailed(...)");
        Single singleRetryForApiCall = retryForApiCall(singleResolveIdsAndGetFailed);
        ExternalIdsResolver externalIdsResolver = this.externalIdsResolver;
        Single singleDefault = externalIdsResolver.resolveIds(externalIdsResolver.collectExternalIdResolutionCandidates(), mappingContext).toSingleDefault(Unit.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(singleDefault, "toSingleDefault(...)");
        Single singleZip = Single.zip(singleSource, singleRetryForApiCall, retryForApiCall(singleDefault), new Function3() { // from class: ru.ok.android.externcalls.sdk.conversation.internal.actions.Prepare.getPrepareResultWithInternalIds.1
            @Override // io.reactivex.rxjava3.functions.Function3
            public final PrepareResult apply(Optional optional, Set set, Unit unit) {
                ConversationParams conversationParams = optional.isPresent() ? (ConversationParams) optional.get() : null;
                Intrinsics.checkNotNull(set);
                return new PrepareResult(conversationParams, CollectionsKt.toSet(CollectionsKt.filterNotNull(set)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleZip, "zip(...)");
        return singleZip;
    }

    /* JADX INFO: compiled from: Prepare.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
