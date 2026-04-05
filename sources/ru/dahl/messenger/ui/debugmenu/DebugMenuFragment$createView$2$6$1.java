package ru.dahl.messenger.ui.debugmenu;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DebugMenuFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.ui.debugmenu.DebugMenuFragment$createView$2$6$1", f = "DebugMenuFragment.kt", l = {}, m = "invokeSuspend")
final class DebugMenuFragment$createView$2$6$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $version;
    int label;
    final /* synthetic */ DebugMenuFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DebugMenuFragment$createView$2$6$1(DebugMenuFragment debugMenuFragment, int i, Continuation<? super DebugMenuFragment$createView$2$6$1> continuation) {
        super(2, continuation);
        this.this$0 = debugMenuFragment;
        this.$version = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DebugMenuFragment$createView$2$6$1(this.this$0, this.$version, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DebugMenuFragment$createView$2$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.showChangeDCVersionAlert(this.$version);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
