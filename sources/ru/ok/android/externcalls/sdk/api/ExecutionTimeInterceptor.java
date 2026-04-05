package ru.ok.android.externcalls.sdk.api;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.methods.batch.execute.BatchApiRequest;
import ru.ok.android.externcalls.sdk.stat.api.ApiStats;
import ru.ok.android.sdk.api.OkApiInterceptor;
import ru.ok.android.sdk.api.OkApiResponse;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: ExecutionTimeInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExecutionTimeInterceptor implements OkApiInterceptor {
    private ApiStats apiStats;
    private final TimeProvider timeProvider;

    public ExecutionTimeInterceptor(ApiStats apiStats, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.apiStats = apiStats;
        this.timeProvider = timeProvider;
    }

    public final void setApiStats(ApiStats apiStats) {
        this.apiStats = apiStats;
    }

    @Override // ru.ok.android.sdk.api.OkApiInterceptor
    public OkApiResponse intercept(OkApiInterceptor.Chain okApiChain) {
        ApiStats apiStats;
        Intrinsics.checkNotNullParameter(okApiChain, "okApiChain");
        String method = getMethod(okApiChain.request().getRequest());
        TimeProvider timeProvider = this.timeProvider;
        long msSinceBoot = timeProvider.getMsSinceBoot();
        OkApiResponse okApiResponseProceed = okApiChain.proceed(okApiChain.request());
        long msSinceBoot2 = timeProvider.getMsSinceBoot() - msSinceBoot;
        if (method != null && (apiStats = this.apiStats) != null) {
            apiStats.reportExecutionTime(method, msSinceBoot2);
        }
        return okApiResponseProceed;
    }

    public final void release() {
        this.apiStats = null;
    }

    private final String getMethod(ApiRequest apiRequest) {
        if (apiRequest instanceof BatchApiRequest) {
            return null;
        }
        return ApiUris.parseMethod(apiRequest.getUri());
    }
}
