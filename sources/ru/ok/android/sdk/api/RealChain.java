package ru.ok.android.sdk.api;

import java.io.InterruptedIOException;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.sdk.api.OkApiInterceptor;

/* JADX INFO: compiled from: OkApiInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
final class RealChain implements OkApiInterceptor.Chain {
    private final ApiClientEngine apiClientEngine;
    private final int index;
    private final List interceptors;
    private final OkApiRequest request;

    public RealChain(ApiClientEngine apiClientEngine, OkApiRequest request, List interceptors, int i) {
        Intrinsics.checkNotNullParameter(apiClientEngine, "apiClientEngine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.apiClientEngine = apiClientEngine;
        this.request = request;
        this.interceptors = interceptors;
        this.index = i;
    }

    public /* synthetic */ RealChain(ApiClientEngine apiClientEngine, OkApiRequest okApiRequest, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiClientEngine, okApiRequest, list, (i2 & 8) != 0 ? 0 : i);
    }

    @Override // ru.ok.android.sdk.api.OkApiInterceptor.Chain
    public OkApiRequest request() {
        return this.request;
    }

    @Override // ru.ok.android.sdk.api.OkApiInterceptor.Chain
    public OkApiResponse proceed(OkApiRequest request) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.index >= this.interceptors.size()) {
            try {
                return new OkApiResponse(this.apiClientEngine.execute(request.getRequest(), request.getConfig()));
            } catch (InterruptedIOException e) {
                if (request.getRequest() instanceof OkApiInterruptedIOHandler) {
                    return new OkApiResponse(((OkApiInterruptedIOHandler) request.getRequest()).handleInterruptedIO());
                }
                throw e;
            }
        }
        return ((OkApiInterceptor) this.interceptors.get(this.index)).intercept(new RealChain(this.apiClientEngine, request, this.interceptors, this.index + 1));
    }
}
