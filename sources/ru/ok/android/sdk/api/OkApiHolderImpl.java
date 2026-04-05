package ru.ok.android.sdk.api;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.debug.ApiRequestDebugger;
import ru.ok.android.api.http.HttpApiClient;

/* JADX INFO: compiled from: OkApiHolderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class OkApiHolderImpl implements OkApiHolder {
    private final HttpApiClient apiClientEngine;
    private final ExternApiConfigProvider apiConfigProvider;
    private final SimpleApiClient simpleApiClient;

    public OkApiHolderImpl(ExternApiConfigProvider apiConfigProvider, SimpleApiClient simpleApiClient, HttpApiClient apiClientEngine) {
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
        this.apiClientEngine.setRequestDebugger(debugger);
    }
}
