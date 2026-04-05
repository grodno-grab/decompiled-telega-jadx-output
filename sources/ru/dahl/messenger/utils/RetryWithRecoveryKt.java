package ru.dahl.messenger.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RetryWithRecovery.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RetryWithRecoveryKt {

    /* JADX INFO: renamed from: ru.dahl.messenger.utils.RetryWithRecoveryKt$retryWithRecovery$1, reason: invalid class name */
    /* JADX INFO: compiled from: RetryWithRecovery.kt */
    @DebugMetadata(c = "ru.dahl.messenger.utils.RetryWithRecoveryKt", f = "RetryWithRecovery.kt", l = {16, 23, 27}, m = "retryWithRecovery")
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RetryWithRecoveryKt.retryWithRecovery(0, 0L, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0138 -> B:40:0x0142). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object retryWithRecovery(int r20, long r21, kotlin.jvm.functions.Function2 r23, kotlin.jvm.functions.Function1 r24, kotlin.coroutines.Continuation<? super T> r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.utils.RetryWithRecoveryKt.retryWithRecovery(int, long, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object retryWithRecovery$default(int i, long j, Function2 function2, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 3;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            j = 100;
        }
        return retryWithRecovery(i3, j, function2, function1, continuation);
    }
}
