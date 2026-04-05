package ru.ok.android.sdk.api.deprecated;

import android.net.Uri;
import ru.ok.android.sdk.api.ConfigurationStore;
import ru.ok.android.sdk.api.ExternApiConfigProvider;
import ru.ok.android.sdk.api.config.SdkApiConfig;

/* JADX INFO: loaded from: classes5.dex */
public class DeprecatedExternApiConfigProvider implements ExternApiConfigProvider {
    private volatile SdkApiConfig config;
    private final ConfigurationStore store;

    public DeprecatedExternApiConfigProvider(ConfigurationStore configurationStore) {
        this.store = configurationStore;
    }

    @Override // ru.ok.android.sdk.api.ExternApiConfigProvider
    public SdkApiConfig getApiConfig() {
        if (this.config == null) {
            read();
        }
        return this.config;
    }

    @Override // ru.ok.android.sdk.api.ExternApiConfigProvider
    public void setApiConfig(SdkApiConfig sdkApiConfig) {
        this.config = sdkApiConfig;
        write();
    }

    private void write() {
        Uri uri = this.config.getUri("api");
        this.store.setSessionInfo(new ConfigurationStore.SessionInfo(this.config.getSessionKey(), this.config.getSessionSecret(), uri == null ? null : uri.toString(), this.config.getAuthToken()));
    }

    private void read() {
        String str;
        String str2;
        ConfigurationStore.SessionInfo sessionInfo = this.store.getSessionInfo();
        SdkApiConfig sdkApiConfigWithUri = SdkApiConfig.EMPTY.withApplication(this.store.getAppKey()).withUri("api", Uri.parse(this.store.getBaseEndpoint()));
        if (sessionInfo != null && (str = sessionInfo.sessionKey) != null && (str2 = sessionInfo.sessionSecret) != null) {
            sdkApiConfigWithUri = sdkApiConfigWithUri.withSession(str, str2);
        }
        this.config = sdkApiConfigWithUri;
    }

    @Override // ru.ok.android.sdk.api.ExternApiConfigProvider
    public void clearSession() {
        this.store.setSessionInfo(null);
        this.config = null;
    }
}
