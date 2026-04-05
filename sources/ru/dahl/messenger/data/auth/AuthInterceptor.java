package ru.dahl.messenger.data.auth;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: AuthInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AuthInterceptor implements Interceptor {
    private final long userId;

    public AuthInterceptor(long j) {
        this.userId = j;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String string = request.url().toString();
        String accessToken = TokenHolder.INSTANCE.getAccessToken(this.userId);
        if (StringsKt.isBlank(accessToken) && StringsKt.contains$default((CharSequence) string, (CharSequence) "/auth", false, 2, (Object) null)) {
            return chain.proceed(request);
        }
        return chain.proceed(request.newBuilder().header("Authorization", "Bearer " + accessToken).build());
    }
}
