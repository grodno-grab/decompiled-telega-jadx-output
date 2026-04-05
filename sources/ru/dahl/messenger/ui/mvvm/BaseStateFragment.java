package ru.dahl.messenger.ui.mvvm;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.telegram.ui.ActionBar.BaseFragment;
import ru.dahl.messenger.ui.mvvm.BaseViewModel;

/* JADX INFO: compiled from: BaseStateFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseStateFragment<T, VM extends BaseViewModel<T>> extends BaseFragment {
    protected VM viewModel;
    private final CoroutineScope lifecycleScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getMain().getImmediate()));
    private final MutableSharedFlow lifecycleEvents = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);

    public abstract VM createViewModel();

    public abstract void renderState(T t);

    protected final VM getViewModel() {
        VM vm = this.viewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    protected final void setViewModel(VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.viewModel = vm;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean onFragmentCreate() {
        setViewModel(createViewModel());
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new AnonymousClass1(this, null), 3, null);
        return super.onFragmentCreate();
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseStateFragment.kt */
    @DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1", f = "BaseStateFragment.kt", l = {35}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseStateFragment<T, VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseStateFragment<T, VM> baseStateFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = baseStateFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final MutableSharedFlow mutableSharedFlow = ((BaseStateFragment) this.this$0).lifecycleEvents;
                Flow flow = new Flow() { // from class: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2", f = "BaseStateFragment.kt", l = {50}, m = "emit")
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r7
                                ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r7)
                            L18:
                                java.lang.Object r7 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r7)
                                goto L46
                            L29:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L31:
                                kotlin.ResultKt.throwOnFailure(r7)
                                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                                r2 = r6
                                ru.dahl.messenger.ui.mvvm.LifecycleEvent r2 = (ru.dahl.messenger.ui.mvvm.LifecycleEvent) r2
                                ru.dahl.messenger.ui.mvvm.LifecycleEvent r4 = ru.dahl.messenger.ui.mvvm.LifecycleEvent.RESUME
                                if (r2 != r4) goto L46
                                r0.label = r3
                                java.lang.Object r6 = r7.emit(r6, r0)
                                if (r6 != r1) goto L46
                                return r1
                            L46:
                                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(coroutineScope, this.this$0);
                this.label = 1;
                if (flow.collect(anonymousClass2, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: BaseStateFragment.kt */
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ BaseStateFragment<T, VM> this$0;

            AnonymousClass2(CoroutineScope coroutineScope, BaseStateFragment<T, VM> baseStateFragment) {
                this.$$this$launch = coroutineScope;
                this.this$0 = baseStateFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((LifecycleEvent) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(ru.dahl.messenger.ui.mvvm.LifecycleEvent r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
                /*
                    r11 = this;
                    boolean r12 = r13 instanceof ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1
                    if (r12 == 0) goto L13
                    r12 = r13
                    ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1 r12 = (ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1) r12
                    int r0 = r12.label
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r0 & r1
                    if (r2 == 0) goto L13
                    int r0 = r0 - r1
                    r12.label = r0
                    goto L18
                L13:
                    ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1 r12 = new ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1
                    r12.<init>(r11, r13)
                L18:
                    java.lang.Object r13 = r12.result
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r12.label
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L3d
                    if (r1 == r3) goto L35
                    if (r1 != r2) goto L2d
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L72
                L2d:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L35:
                    java.lang.Object r1 = r12.L$0
                    kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L67
                L3d:
                    kotlin.ResultKt.throwOnFailure(r13)
                    kotlinx.coroutines.CoroutineScope r5 = r11.$$this$launch
                    ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$job$1 r8 = new ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$job$1
                    ru.dahl.messenger.ui.mvvm.BaseStateFragment<T, VM extends ru.dahl.messenger.ui.mvvm.BaseViewModel<T>> r13 = r11.this$0
                    r8.<init>(r13, r4)
                    r9 = 3
                    r10 = 0
                    r6 = 0
                    r7 = 0
                    kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
                    ru.dahl.messenger.ui.mvvm.BaseStateFragment<T, VM extends ru.dahl.messenger.ui.mvvm.BaseViewModel<T>> r13 = r11.this$0
                    kotlinx.coroutines.flow.MutableSharedFlow r13 = ru.dahl.messenger.ui.mvvm.BaseStateFragment.access$getLifecycleEvents$p(r13)
                    ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$1 r5 = new ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$1
                    r5.<init>(r4)
                    r12.L$0 = r1
                    r12.label = r3
                    java.lang.Object r13 = kotlinx.coroutines.flow.FlowKt.first(r13, r5, r12)
                    if (r13 != r0) goto L67
                    return r0
                L67:
                    r12.L$0 = r4
                    r12.label = r2
                    java.lang.Object r12 = kotlinx.coroutines.JobKt.cancelAndJoin(r1, r12)
                    if (r12 != r0) goto L72
                    return r0
                L72:
                    kotlin.Unit r12 = kotlin.Unit.INSTANCE
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.mvvm.BaseStateFragment.AnonymousClass1.AnonymousClass2.emit(ru.dahl.messenger.ui.mvvm.LifecycleEvent, kotlin.coroutines.Continuation):java.lang.Object");
            }

            /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: BaseStateFragment.kt */
            @DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$1", f = "BaseStateFragment.kt", l = {}, m = "invokeSuspend")
            static final class C00591 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;

                C00591(Continuation<? super C00591> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00591 c00591 = new C00591(continuation);
                    c00591.L$0 = obj;
                    return c00591;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(LifecycleEvent lifecycleEvent, Continuation<? super Boolean> continuation) {
                    return ((C00591) create(lifecycleEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(((LifecycleEvent) this.L$0) == LifecycleEvent.PAUSE);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        CoroutineScopeKt.cancel$default(this.lifecycleScope, null, 1, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStateFragment.kt */
    @DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onResume$1", f = "BaseStateFragment.kt", l = {58}, m = "invokeSuspend")
    static final class C08281 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ BaseStateFragment<T, VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08281(BaseStateFragment<T, VM> baseStateFragment, Continuation<? super C08281> continuation) {
            super(2, continuation);
            this.this$0 = baseStateFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08281(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = ((BaseStateFragment) this.this$0).lifecycleEvents;
                LifecycleEvent lifecycleEvent = LifecycleEvent.RESUME;
                this.label = 1;
                if (mutableSharedFlow.emit(lifecycleEvent, this) == coroutine_suspended) {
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

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new C08281(this, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onPause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStateFragment.kt */
    @DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onPause$1", f = "BaseStateFragment.kt", l = {65}, m = "invokeSuspend")
    static final class C08271 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ BaseStateFragment<T, VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08271(BaseStateFragment<T, VM> baseStateFragment, Continuation<? super C08271> continuation) {
            super(2, continuation);
            this.this$0 = baseStateFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08271(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = ((BaseStateFragment) this.this$0).lifecycleEvents;
                LifecycleEvent lifecycleEvent = LifecycleEvent.PAUSE;
                this.label = 1;
                if (mutableSharedFlow.emit(lifecycleEvent, this) == coroutine_suspended) {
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

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onPause() {
        super.onPause();
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new C08271(this, null), 3, null);
    }
}
