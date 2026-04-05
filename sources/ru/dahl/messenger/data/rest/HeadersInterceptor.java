package ru.dahl.messenger.data.rest;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: HeadersInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HeadersInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.proceed(chain.request().newBuilder().header("User-Agent", "DAHL-Mobile-App").header("X-Platform", "Android").header("X-Version", "2.4.0").build());
    }
}
