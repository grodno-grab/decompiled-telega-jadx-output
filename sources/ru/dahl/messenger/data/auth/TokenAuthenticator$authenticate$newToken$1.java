package ru.dahl.messenger.data.auth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import org.telegram.messenger.NotificationCenter;

/* JADX INFO: compiled from: TokenAuthenticator.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.data.auth.TokenAuthenticator$authenticate$newToken$1", f = "TokenAuthenticator.kt", l = {NotificationCenter.walletPendingTransactionsChanged, 36}, m = "invokeSuspend")
final class TokenAuthenticator$authenticate$newToken$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $failedToken;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TokenAuthenticator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TokenAuthenticator$authenticate$newToken$1(TokenAuthenticator tokenAuthenticator, String str, Continuation<? super TokenAuthenticator$authenticate$newToken$1> continuation) {
        super(2, continuation);
        this.this$0 = tokenAuthenticator;
        this.$failedToken = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TokenAuthenticator$authenticate$newToken$1(this.this$0, this.$failedToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((TokenAuthenticator$authenticate$newToken$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        TokenAuthenticator tokenAuthenticator;
        String str;
        Mutex mutex2;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.this$0.refreshTokenMutex;
                TokenAuthenticator tokenAuthenticator2 = this.this$0;
                String str2 = this.$failedToken;
                this.L$0 = mutex;
                this.L$1 = tokenAuthenticator2;
                this.L$2 = str2;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tokenAuthenticator = tokenAuthenticator2;
                str = str2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        String str3 = (String) obj;
                        mutex2.unlock(null);
                        return str3;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                str = (String) this.L$2;
                tokenAuthenticator = (TokenAuthenticator) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            Object objRefreshToken = tokenAuthenticator.refreshToken(str, this);
            if (objRefreshToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            obj = objRefreshToken;
            String str32 = (String) obj;
            mutex2.unlock(null);
            return str32;
        } catch (Throwable th3) {
            mutex2 = mutex;
            th = th3;
            mutex2.unlock(null);
            throw th;
        }
    }
}
