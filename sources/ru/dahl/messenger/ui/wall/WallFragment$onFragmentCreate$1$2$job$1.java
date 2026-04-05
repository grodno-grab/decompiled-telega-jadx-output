package ru.dahl.messenger.ui.wall;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import ru.dahl.messenger.wall.ui.WallState;
import ru.dahl.messenger.wall.ui.WallViewModel;

/* JADX INFO: compiled from: WallFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$job$1", f = "WallFragment.kt", l = {76}, m = "invokeSuspend")
final class WallFragment$onFragmentCreate$1$2$job$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ WallFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WallFragment$onFragmentCreate$1$2$job$1(WallFragment wallFragment, Continuation<? super WallFragment$onFragmentCreate$1$2$job$1> continuation) {
        super(2, continuation);
        this.this$0 = wallFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WallFragment$onFragmentCreate$1$2$job$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WallFragment$onFragmentCreate$1$2$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        StateFlow state;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WallViewModel wallViewModel = this.this$0.viewModel;
            if (wallViewModel == null || (state = wallViewModel.getState()) == null) {
                return Unit.INSTANCE;
            }
            final WallFragment wallFragment = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$job$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((WallState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(WallState wallState, Continuation<? super Unit> continuation) {
                    wallFragment.renderState(wallState);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (state.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
