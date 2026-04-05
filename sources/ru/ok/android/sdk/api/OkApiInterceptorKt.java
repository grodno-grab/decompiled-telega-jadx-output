package ru.ok.android.sdk.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiExecutableRequest;

/* JADX INFO: compiled from: OkApiInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class OkApiInterceptorKt {
    public static final Object executeWithInterceptors(ApiClientEngine apiClientEngine, ApiExecutableRequest request, ApiConfig config, List interceptors) {
        Intrinsics.checkNotNullParameter(apiClientEngine, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        RealChain realChain = new RealChain(apiClientEngine, new OkApiRequest(request, config), interceptors, 0, 8, null);
        return realChain.proceed(realChain.request()).getResponse();
    }
}
