package ru.ok.android.sdk.api;

import ru.ok.android.sdk.api.config.SdkApiConfig;

/* JADX INFO: compiled from: ExternApiConfigProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ExternApiConfigProvider {
    void clearSession();

    SdkApiConfig getApiConfig();

    void setApiConfig(SdkApiConfig sdkApiConfig);
}
