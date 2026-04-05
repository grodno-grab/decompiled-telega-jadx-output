package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CompletionStateKt {
    public static final Object toState(Object obj) {
        Throwable thM831exceptionOrNullimpl = Result.m831exceptionOrNullimpl(obj);
        return thM831exceptionOrNullimpl == null ? obj : new CompletedExceptionally(thM831exceptionOrNullimpl, false, 2, null);
    }

    public static final Object toState(Object obj, CancellableContinuation cancellableContinuation) {
        Throwable thM831exceptionOrNullimpl = Result.m831exceptionOrNullimpl(obj);
        return thM831exceptionOrNullimpl == null ? obj : new CompletedExceptionally(thM831exceptionOrNullimpl, false, 2, null);
    }

    public static final Object recoverResult(Object obj, Continuation continuation) {
        if (obj instanceof CompletedExceptionally) {
            Result.Companion companion = Result.Companion;
            return Result.m829constructorimpl(ResultKt.createFailure(((CompletedExceptionally) obj).cause));
        }
        return Result.m829constructorimpl(obj);
    }
}
