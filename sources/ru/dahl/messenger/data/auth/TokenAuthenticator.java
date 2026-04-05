package ru.dahl.messenger.data.auth;

import io.github.aakira.napier.Napier;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.Authenticator;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: TokenAuthenticator.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TokenAuthenticator implements Authenticator {
    private long lastRefreshAttemptTime;
    private final long userId;
    private final Mutex refreshTokenMutex = MutexKt.Mutex$default(false, 1, null);
    private final long MIN_REFRESH_INTERVAL_MS = 1000;

    /* JADX INFO: renamed from: ru.dahl.messenger.data.auth.TokenAuthenticator$refreshToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: TokenAuthenticator.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.auth.TokenAuthenticator", f = "TokenAuthenticator.kt", l = {64, 83}, m = "refreshToken")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TokenAuthenticator.this.refreshToken(null, this);
        }
    }

    public TokenAuthenticator(long j) {
        this.userId = j;
    }

    @Override // okhttp3.Authenticator
    public Request authenticate(Route route, Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (responseCount(response) >= 3) {
            Napier.w$default(Napier.INSTANCE, "Max retry attempts reached for authentication", null, null, 6, null);
            return null;
        }
        String strHeader = response.request().header("Authorization");
        String str = (String) BuildersKt__BuildersKt.runBlocking$default(null, new TokenAuthenticator$authenticate$newToken$1(this, strHeader != null ? StringsKt.removePrefix(strHeader, "Bearer ") : null, null), 1, null);
        if (str == null || str.length() == 0) {
            return null;
        }
        return response.request().newBuilder().header("Authorization", "Bearer " + str).build();
    }

    private final int responseCount(Response response) {
        int i = 1;
        for (Response responsePriorResponse = response.priorResponse(); responsePriorResponse != null; responsePriorResponse = responsePriorResponse.priorResponse()) {
            i++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #2 {Exception -> 0x0032, blocks: (B:13:0x002d, B:50:0x00cd, B:51:0x00cf, B:53:0x00d5, B:56:0x00dc, B:58:0x00e8, B:60:0x00f7, B:62:0x0102, B:24:0x004d, B:35:0x0075, B:37:0x0089, B:39:0x008f, B:41:0x0097, B:43:0x00a3, B:45:0x00af, B:47:0x00b5, B:27:0x0054, B:29:0x0061), top: B:66:0x0023, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5 A[Catch: Exception -> 0x0032, IOException -> 0x0036, HttpException -> 0x003a, TRY_ENTER, TryCatch #3 {IOException -> 0x0036, HttpException -> 0x003a, blocks: (B:13:0x002d, B:50:0x00cd, B:47:0x00b5), top: B:66:0x0023, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v9, types: [ru.dahl.messenger.data.auth.TokenAuthenticator] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshToken(java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.String> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.data.auth.TokenAuthenticator.refreshToken(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void handleRefreshFailure(Integer num) {
        if ((num != null && num.intValue() == 401) || (num != null && num.intValue() == 403)) {
            Napier.e$default(Napier.INSTANCE, "Refresh token is invalid (code: " + num + "), performing logout for user " + this.userId, null, null, 6, null);
            TokenHolder.INSTANCE.refresh(this.userId);
            return;
        }
        IntRange intRange = new IntRange(500, 599);
        if (num != null && intRange.contains(num.intValue())) {
            Napier.e$default(Napier.INSTANCE, "Server error during token refresh (code: " + num + ")", null, null, 6, null);
            return;
        }
        if (num == null) {
            Napier.e$default(Napier.INSTANCE, "Invalid response from server, performing logout for user " + this.userId, null, null, 6, null);
            TokenHolder.INSTANCE.refresh(this.userId);
            return;
        }
        Napier.e$default(Napier.INSTANCE, "Token refresh failed with code: " + num, null, null, 6, null);
    }
}
