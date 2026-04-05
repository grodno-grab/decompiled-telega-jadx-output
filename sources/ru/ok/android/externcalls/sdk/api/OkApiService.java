package ru.ok.android.externcalls.sdk.api;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.rx.core.RxApiClient;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;

/* JADX INFO: compiled from: OkApiService.kt */
/* JADX INFO: loaded from: classes5.dex */
public class OkApiService {
    public void addJoinToConversationParams(StartCallApiParams params, BasicApiRequest.Builder joinReq) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(joinReq, "joinReq");
    }

    public OkApiService() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkApiService(RxApiClient rxApiClient) {
        this();
        Intrinsics.checkNotNullParameter(rxApiClient, "rxApiClient");
    }

    public void addCreateConversationParams(ConversationParticipant conversationParticipant, List opponents, StartCallApiParams params, BasicApiRequest.Builder startReq) {
        Intrinsics.checkNotNullParameter(opponents, "opponents");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(startReq, "startReq");
        if (opponents.isEmpty()) {
            return;
        }
        startReq.param("uids", CollectionsKt.joinToString$default(opponents, StringUtils.COMMA, null, null, 0, null, null, 62, null));
    }

    public void addCreateConversationParamsByExternalOpponentIds(ConversationParticipant conversationParticipant, List opponents, StartCallApiParams params, BasicApiRequest.Builder startReq) {
        Intrinsics.checkNotNullParameter(opponents, "opponents");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(startReq, "startReq");
        if (opponents.isEmpty()) {
            return;
        }
        startReq.param("externalIds", CollectionsKt.joinToString$default(opponents, StringUtils.COMMA, null, null, 0, null, null, 62, null));
    }
}
