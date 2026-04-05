package ru.ok.android.externcalls.sdk.api;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;

/* JADX INFO: compiled from: OkApiServiceInternal.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class OkApiServiceInternal$startConversationImpl$request$2 extends FunctionReferenceImpl implements Function4 {
    OkApiServiceInternal$startConversationImpl$request$2(Object obj) {
        super(4, obj, OkApiService.class, "addCreateConversationParamsByExternalOpponentIds", "addCreateConversationParamsByExternalOpponentIds(Lru/ok/android/externcalls/sdk/ConversationParticipant;Ljava/util/List;Lru/ok/android/externcalls/sdk/conversation/StartCallApiParams;Lru/ok/android/api/common/BasicApiRequest$Builder;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((ConversationParticipant) obj, (List) obj2, (StartCallApiParams) obj3, (BasicApiRequest.Builder) obj4);
        return Unit.INSTANCE;
    }

    public final void invoke(ConversationParticipant conversationParticipant, List p1, StartCallApiParams p2, BasicApiRequest.Builder p3) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        ((OkApiService) this.receiver).addCreateConversationParamsByExternalOpponentIds(conversationParticipant, p1, p2, p3);
    }
}
