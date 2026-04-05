package ru.dahl.messenger.ui.mvvm;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ru.dahl.messenger.ui.mvvm.BaseStateFragment;

/* JADX INFO: compiled from: BaseStateFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2", f = "BaseStateFragment.kt", l = {42, 43}, m = "emit")
final class BaseStateFragment$onFragmentCreate$1$2$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseStateFragment.AnonymousClass1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BaseStateFragment$onFragmentCreate$1$2$emit$1(BaseStateFragment.AnonymousClass1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super BaseStateFragment$onFragmentCreate$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1 for r1v1 'this'  kotlin.coroutines.Continuation
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
        /*
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2<T> r2 = r1.this$0
            r0 = 0
            java.lang.Object r2 = r2.emit(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.mvvm.BaseStateFragment$onFragmentCreate$1$2$emit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
