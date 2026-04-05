package ru.dahl.messenger.data.repository;

import io.github.aakira.napier.Napier;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import ru.dahl.messenger.data.entity.BlockedPeers;

/* JADX INFO: compiled from: BlockedPeersRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$blockedPeers$1", f = "BlockedPeersRepository.kt", l = {70}, m = "invokeSuspend")
final class BlockedPeersRepository$blockedPeers$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    BlockedPeersRepository$blockedPeers$1(Continuation<? super BlockedPeersRepository$blockedPeers$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        BlockedPeersRepository$blockedPeers$1 blockedPeersRepository$blockedPeers$1 = new BlockedPeersRepository$blockedPeers$1(continuation);
        blockedPeersRepository$blockedPeers$1.L$0 = flowCollector;
        blockedPeersRepository$blockedPeers$1.L$1 = th;
        return blockedPeersRepository$blockedPeers$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Napier.e$default(Napier.INSTANCE, "Error loading blocked peers", (Throwable) this.L$1, null, 4, null);
            BlockedPeers defaultInstance = BlockedPeers.getDefaultInstance();
            Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(defaultInstance, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
