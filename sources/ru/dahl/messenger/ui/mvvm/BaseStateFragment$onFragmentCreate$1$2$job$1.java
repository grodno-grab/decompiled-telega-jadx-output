package ru.dahl.messenger.ui.mvvm;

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

/* JADX INFO: compiled from: BaseStateFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$job$1", f = "BaseStateFragment.kt", l = {37}, m = "invokeSuspend")
final class BaseStateFragment$onFragmentCreate$1$2$job$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ BaseStateFragment<T, VM> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseStateFragment$onFragmentCreate$1$2$job$1(BaseStateFragment<T, VM> baseStateFragment, Continuation<? super BaseStateFragment$onFragmentCreate$1$2$job$1> continuation) {
        super(2, continuation);
        this.this$0 = baseStateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseStateFragment$onFragmentCreate$1$2$job$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseStateFragment$onFragmentCreate$1$2$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow state = this.this$0.getViewModel().getState();
            final BaseStateFragment<T, VM> baseStateFragment = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$job$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    baseStateFragment.renderState(t);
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
