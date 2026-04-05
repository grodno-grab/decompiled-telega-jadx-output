package ru.ok.android.externcalls.sdk;

import ru.ok.android.sdk.api.ConfigurationStore;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleConfigurationStore implements ConfigurationStore {
    private final String appKey;
    private final String baseEndpoint;
    private ConfigurationStore.SessionInfo sessionInfo;

    public SimpleConfigurationStore(ConfigurationStore configurationStore) {
        this.appKey = configurationStore.getAppKey();
        this.baseEndpoint = configurationStore.getBaseEndpoint();
    }

    @Override // ru.ok.android.sdk.api.ConfigurationStore
    public String getAppKey() {
        return this.appKey;
    }

    @Override // ru.ok.android.sdk.api.ConfigurationStore
    public String getBaseEndpoint() {
        return this.baseEndpoint;
    }

    @Override // ru.ok.android.sdk.api.ConfigurationStore
    public void setSessionInfo(ConfigurationStore.SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    @Override // ru.ok.android.sdk.api.ConfigurationStore
    public ConfigurationStore.SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }
}
