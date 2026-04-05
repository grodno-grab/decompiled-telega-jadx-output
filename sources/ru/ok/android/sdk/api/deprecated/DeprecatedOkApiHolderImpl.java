package ru.ok.android.sdk.api.deprecated;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.debug.ApiRequestDebugger;
import ru.ok.android.api.http.HttpApiClient;
import ru.ok.android.sdk.api.ExternApiConfigProvider;
import ru.ok.android.sdk.api.OkApiHolder;

/* JADX INFO: compiled from: DeprecatedOkApiHolderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DeprecatedOkApiHolderImpl implements OkApiHolder {
    private final HttpApiClient apiClientEngine;
    private final ExternApiConfigProvider apiConfigProvider;
    private final DeprecatedSimpleApiClient simpleApiClient;

    public DeprecatedOkApiHolderImpl(ExternApiConfigProvider apiConfigProvider, DeprecatedSimpleApiClient simpleApiClient, HttpApiClient apiClientEngine) {
        Intrinsics.checkNotNullParameter(apiConfigProvider, "apiConfigProvider");
        Intrinsics.checkNotNullParameter(simpleApiClient, "simpleApiClient");
        Intrinsics.checkNotNullParameter(apiClientEngine, "apiClientEngine");
        this.apiConfigProvider = apiConfigProvider;
        this.simpleApiClient = simpleApiClient;
        this.apiClientEngine = apiClientEngine;
    }

    @Override // ru.ok.android.sdk.api.OkApiHolder
    public void clearSession() {
        this.apiConfigProvider.clearSession();
        this.simpleApiClient.markSessionExpired();
    }

    @Override // ru.ok.android.sdk.api.OkApiHolder
    public void setRequestDebugger(ApiRequestDebugger debugger) {
        Intrinsics.checkNotNullParameter(debugger, "debugger");
        HttpApiClient httpApiClient = this.apiClientEngine;
        if (httpApiClient != null) {
            httpApiClient.setRequestDebugger(debugger);
        }
    }
}
