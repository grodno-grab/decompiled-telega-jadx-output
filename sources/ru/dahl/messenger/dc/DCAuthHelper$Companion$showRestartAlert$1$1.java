package ru.dahl.messenger.dc;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DCAuthHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.dc.DCAuthHelper$Companion$showRestartAlert$1$1", f = "DCAuthHelper.kt", l = {68}, m = "invokeSuspend")
final class DCAuthHelper$Companion$showRestartAlert$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ SharedPreferences $prefs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DCAuthHelper$Companion$showRestartAlert$1$1(SharedPreferences sharedPreferences, Context context, Continuation<? super DCAuthHelper$Companion$showRestartAlert$1$1> continuation) {
        super(2, continuation);
        this.$prefs = sharedPreferences;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DCAuthHelper$Companion$showRestartAlert$1$1(this.$prefs, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DCAuthHelper$Companion$showRestartAlert$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedPreferences.Editor editorEdit = this.$prefs.edit();
            editorEdit.putInt(DCAuthHelper.KEY_RESTART_COUNT, 1);
            editorEdit.apply();
            this.label = 1;
            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        DCAuthHelper.Companion.restartApp(this.$context);
        return Unit.INSTANCE;
    }
}
