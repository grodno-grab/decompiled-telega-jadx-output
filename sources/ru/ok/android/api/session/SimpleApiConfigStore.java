package ru.ok.android.api.session;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;

/* JADX INFO: compiled from: SimpleApiConfigStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SimpleApiConfigStore implements ApiConfigStore {
    private ApiConfig apiConfig;

    public SimpleApiConfigStore(ApiConfig apiConfig) {
        Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
        this.apiConfig = apiConfig;
    }

    @Override // ru.ok.android.api.session.ApiConfigStore
    public ApiConfig getApiConfig() {
        return this.apiConfig;
    }

    @Override // ru.ok.android.api.session.ApiConfigStore
    public void setApiConfig(ApiConfig apiConfig) {
        Intrinsics.checkNotNullParameter(apiConfig, "<set-?>");
        this.apiConfig = apiConfig;
    }
}
