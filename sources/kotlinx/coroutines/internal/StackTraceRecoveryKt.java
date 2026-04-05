package kotlinx.coroutines.internal;

import _COROUTINE.ArtificialStackFrames;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: compiled from: StackTraceRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class StackTraceRecoveryKt {
    private static final StackTraceElement ARTIFICIAL_FRAME = new ArtificialStackFrames().coroutineBoundary();
    private static final String baseContinuationImplClassName;
    private static final String stackTraceRecoveryClassName;

    public static final Throwable recoverStackTrace(Throwable th) {
        return th;
    }

    static {
        Object objM829constructorimpl;
        Object objM829constructorimpl2;
        try {
            Result.Companion companion = Result.Companion;
            objM829constructorimpl = Result.m829constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m831exceptionOrNullimpl(objM829constructorimpl) != null) {
            objM829constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        baseContinuationImplClassName = (String) objM829constructorimpl;
        try {
            objM829constructorimpl2 = Result.m829constructorimpl(StackTraceRecoveryKt.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objM829constructorimpl2 = Result.m829constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m831exceptionOrNullimpl(objM829constructorimpl2) != null) {
            objM829constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        stackTraceRecoveryClassName = (String) objM829constructorimpl2;
    }
}
