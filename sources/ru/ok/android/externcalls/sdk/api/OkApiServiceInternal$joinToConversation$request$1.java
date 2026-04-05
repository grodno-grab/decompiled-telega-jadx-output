package ru.ok.android.externcalls.sdk.api;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;

/* JADX INFO: compiled from: OkApiServiceInternal.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class OkApiServiceInternal$joinToConversation$request$1 extends FunctionReferenceImpl implements Function2 {
    OkApiServiceInternal$joinToConversation$request$1(Object obj) {
        super(2, obj, OkApiService.class, "addJoinToConversationParams", "addJoinToConversationParams(Lru/ok/android/externcalls/sdk/conversation/StartCallApiParams;Lru/ok/android/api/common/BasicApiRequest$Builder;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((StartCallApiParams) obj, (BasicApiRequest.Builder) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(StartCallApiParams p0, BasicApiRequest.Builder p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((OkApiService) this.receiver).addJoinToConversationParams(p0, p1);
    }
}
