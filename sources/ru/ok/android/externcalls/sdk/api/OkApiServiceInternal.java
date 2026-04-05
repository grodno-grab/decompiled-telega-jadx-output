package ru.ok.android.externcalls.sdk.api;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.api.methods.batch.execute.BatchApiResult;
import ru.ok.android.api.rx.core.RxApiClient;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.api.request.BatchRequestKt;
import ru.ok.android.externcalls.sdk.api.request.ClientSupportedCodecs$Request;
import ru.ok.android.externcalls.sdk.api.request.GetConversationParams$Request;
import ru.ok.android.externcalls.sdk.api.request.GetExternalIdsByOkIds;
import ru.ok.android.externcalls.sdk.api.request.GetOkIdsByExternalIds;
import ru.ok.android.externcalls.sdk.api.request.GetSettings$Request;
import ru.ok.android.externcalls.sdk.api.request.HangupConversation$Request;
import ru.ok.android.externcalls.sdk.api.request.JoinConversation$Request;
import ru.ok.android.externcalls.sdk.api.request.JoinConversationByLink$Request;
import ru.ok.android.externcalls.sdk.api.request.StartConversation$Request;
import ru.ok.android.externcalls.sdk.api.retry.RetryKt;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.externcalls.sdk.stat.api.ApiStats;
import ru.ok.android.webrtc.HangupReason;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.utils.time.TimeProviderExtKt;

/* JADX INFO: compiled from: OkApiServiceInternal.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class OkApiServiceInternal {
    private static final Companion Companion = new Companion(null);
    private ApiStats apiStats;
    private final OkApiService okApiService;
    private RTCLog rtcLog;
    private final RxApiClient rxApiClient;
    private TimeProvider timeProvider;

    public OkApiServiceInternal(RxApiClient rxApiClient, OkApiService okApiService, ApiStats apiStats, RTCLog rtcLog, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(rxApiClient, "rxApiClient");
        Intrinsics.checkNotNullParameter(okApiService, "okApiService");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.rxApiClient = rxApiClient;
        this.okApiService = okApiService;
        this.apiStats = apiStats;
        this.rtcLog = rtcLog;
        this.timeProvider = timeProvider;
    }

    public final Single joinToConversation(String cid, long j, StartCallApiParams params) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(params, "params");
        Single singleExecute = this.rxApiClient.execute(new JoinConversation$Request(cid, j, params, new OkApiServiceInternal$joinToConversation$request$1(this.okApiService)));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        return RetryKt.retryApiCallForJoining(singleExecute, this.rtcLog);
    }

    public final Single getConversationParams(String str, boolean z, String str2) {
        Single singleExecute = this.rxApiClient.execute(new GetConversationParams$Request(str, str2));
        if (z) {
            Intrinsics.checkNotNull(singleExecute);
            RetryKt.retryApiCallForFastWorkRequired(singleExecute, this.rtcLog);
        } else {
            Intrinsics.checkNotNull(singleExecute);
            RetryKt.retryApiCallForBackgroundWork(singleExecute, this.rtcLog);
        }
        Intrinsics.checkNotNullExpressionValue(singleExecute, "apply(...)");
        return singleExecute;
    }

    public final Single joinConversationByLink(String str, String str2, long j, StartCallApiParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Single singleExecute = this.rxApiClient.execute(new JoinConversationByLink$Request(str, str2, j, params));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        Single map = RetryKt.retryApiCallForJoining(singleExecute, this.rtcLog).map(new Function() { // from class: ru.ok.android.externcalls.sdk.api.OkApiServiceInternal.joinConversationByLink.1
            @Override // io.reactivex.rxjava3.functions.Function
            public final ConversationParams apply(JoinByLinkResponse joinByLinkResponse) {
                return joinByLinkResponse.toParams();
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final Single startConversation(String servers, String cid, boolean z, ConversationParticipant conversationParticipant, List opponents, StartCallApiParams params) {
        Intrinsics.checkNotNullParameter(servers, "servers");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(opponents, "opponents");
        Intrinsics.checkNotNullParameter(params, "params");
        return startConversationImpl(servers, cid, z, conversationParticipant, opponents, null, params);
    }

    public final Single startConversationWithExternalIds(String servers, String cid, boolean z, ConversationParticipant conversationParticipant, List opponentIds, StartCallApiParams params) {
        Intrinsics.checkNotNullParameter(servers, "servers");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(opponentIds, "opponentIds");
        Intrinsics.checkNotNullParameter(params, "params");
        return startConversationImpl(servers, cid, z, conversationParticipant, null, opponentIds, params);
    }

    private final Single startConversationImpl(String str, String str2, boolean z, ConversationParticipant conversationParticipant, List list, List list2, StartCallApiParams startCallApiParams) {
        Single singleExecute = this.rxApiClient.execute(new StartConversation$Request(str, str2, z, conversationParticipant, list, list2, startCallApiParams, new OkApiServiceInternal$startConversationImpl$request$1(this.okApiService), new OkApiServiceInternal$startConversationImpl$request$2(this.okApiService)));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        return RetryKt.retryApiCallForOutgoing(singleExecute, this.rtcLog);
    }

    public final Single getSettings(Set keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Single singleExecute = this.rxApiClient.execute(new GetSettings$Request(keys));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        return singleExecute;
    }

    public final Single sendSupportedCodecsStatistics(JSONObject codecList) {
        Intrinsics.checkNotNullParameter(codecList, "codecList");
        Single singleExecute = this.rxApiClient.execute(new ClientSupportedCodecs$Request(codecList));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        return RetryKt.retryApiCallForBackgroundWork(singleExecute, this.rtcLog);
    }

    public final Single hangupConversation(String cId, HangupReason reason, String str) {
        Intrinsics.checkNotNullParameter(cId, "cId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Single singleExecute = this.rxApiClient.execute(new HangupConversation$Request(cId, reason, str));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        return singleExecute;
    }

    public final Single getExternalIdsByOkIds(Collection candidates) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        List listChunked = CollectionsKt.chunked(candidates, 200);
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(new GetExternalIdsByOkIds.Request((List) it.next()));
        }
        Single singleExecute = this.rxApiClient.execute(BatchRequestKt.toBatchRequest(arrayList));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        Single map = TimeProviderExtKt.measureExecutionTime(singleExecute, this.timeProvider, new Function1() { // from class: ru.ok.android.externcalls.sdk.api.OkApiServiceInternal.getExternalIdsByOkIds.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j) {
                ApiStats apiStats = OkApiServiceInternal.this.apiStats;
                if (apiStats != null) {
                    apiStats.reportExecutionTime("batch.execute/vchat.getExternalIdsByOkIds", j);
                }
            }
        }).map(new Function() { // from class: ru.ok.android.externcalls.sdk.api.OkApiServiceInternal.getExternalIdsByOkIds.2
            @Override // io.reactivex.rxjava3.functions.Function
            public final List apply(BatchApiResult batchApiResult) {
                Intrinsics.checkNotNull(batchApiResult);
                return BatchRequestKt.parseBatchResponse(batchApiResult, arrayList);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return RetryKt.retryApiCallForFastWorkRequired(map, this.rtcLog);
    }

    public final Single getOkIdsByExternalIds(Collection candidates) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        List listChunked = CollectionsKt.chunked(candidates, 100);
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(new GetOkIdsByExternalIds.Request((List) it.next()));
        }
        Single singleExecute = this.rxApiClient.execute(BatchRequestKt.toBatchRequest(arrayList));
        Intrinsics.checkNotNullExpressionValue(singleExecute, "execute(...)");
        Single map = TimeProviderExtKt.measureExecutionTime(singleExecute, this.timeProvider, new Function1() { // from class: ru.ok.android.externcalls.sdk.api.OkApiServiceInternal.getOkIdsByExternalIds.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j) {
                ApiStats apiStats = OkApiServiceInternal.this.apiStats;
                if (apiStats != null) {
                    apiStats.reportExecutionTime("batch.execute/vchat.getOkIdsByExternalIds", j);
                }
            }
        }).map(new Function() { // from class: ru.ok.android.externcalls.sdk.api.OkApiServiceInternal.getOkIdsByExternalIds.2
            @Override // io.reactivex.rxjava3.functions.Function
            public final List apply(BatchApiResult batchApiResult) {
                Intrinsics.checkNotNull(batchApiResult);
                return BatchRequestKt.parseBatchResponse(batchApiResult, arrayList);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return RetryKt.retryApiCallForFastWorkRequired(map, this.rtcLog);
    }

    /* JADX INFO: compiled from: OkApiServiceInternal.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
