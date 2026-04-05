package ru.ok.android.sdk.api.deprecated;

import java.util.List;
import java.util.Objects;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.core.ApiScopeException;
import ru.ok.android.sdk.api.ApiDeviceIdProvider;
import ru.ok.android.sdk.api.ApiErrorCasesKt;
import ru.ok.android.sdk.api.ExternApiConfigProvider;
import ru.ok.android.sdk.api.OkApiInterceptorKt;
import ru.ok.android.sdk.api.TokenProvider;
import ru.ok.android.sdk.api.config.SdkApiConfig;
import ru.ok.android.sdk.api.dns.dns.ApiEndpointResolver;
import ru.ok.android.sdk.api.login.AuthTokenLoginRequest;
import ru.ok.android.sdk.api.login.LoginResponse;

/* JADX INFO: loaded from: classes5.dex */
class DeprecatedSimpleApiClient implements ApiClient {
    private final ApiClientEngine apiClientEngine;
    private final ExternApiConfigProvider apiConfigProvider;
    final ApiDeviceIdProvider deviceIdProvider;
    private final List okApiInterceptors;
    private final TokenProvider provider;
    private final Object sessionLock = new Object();
    private volatile boolean sessionExpired = false;

    DeprecatedSimpleApiClient(ApiClientEngine apiClientEngine, ExternApiConfigProvider externApiConfigProvider, TokenProvider tokenProvider, ApiDeviceIdProvider apiDeviceIdProvider, List list) {
        this.apiClientEngine = apiClientEngine;
        this.apiConfigProvider = externApiConfigProvider;
        this.provider = tokenProvider;
        this.deviceIdProvider = apiDeviceIdProvider;
        this.okApiInterceptors = list;
    }

    @Override // ru.ok.android.api.core.ApiClient
    public Object execute(ApiExecutableRequest apiExecutableRequest) throws ApiInvocationException {
        SdkApiConfig apiConfig = this.apiConfigProvider.getApiConfig();
        String sessionKey = apiConfig.getSessionKey();
        ApiEndpointResolver.getInstance().overrideUri();
        try {
            if (this.sessionExpired || sessionKey == null) {
                synchronized (this.sessionLock) {
                    if (this.sessionExpired || sessionKey == null) {
                        runLogin(apiConfig, sessionKey);
                    }
                }
            }
            return OkApiInterceptorKt.executeWithInterceptors(this.apiClientEngine, apiExecutableRequest, this.apiConfigProvider.getApiConfig().getApiConfig(), this.okApiInterceptors);
        } catch (ApiInvocationException e) {
            if (apiExecutableRequest.getScopeAfter() == ApiScopeAfter.SAME && ApiErrorCasesKt.isAuthError(e)) {
                return executeWithRelogin(apiExecutableRequest);
            }
            throw e;
        } catch (ApiScopeException unused) {
            return executeWithRelogin(apiExecutableRequest);
        }
    }

    private Object executeWithRelogin(ApiExecutableRequest apiExecutableRequest) {
        SdkApiConfig apiConfig = this.apiConfigProvider.getApiConfig();
        runLogin(apiConfig, apiConfig.getSessionKey());
        return OkApiInterceptorKt.executeWithInterceptors(this.apiClientEngine, apiExecutableRequest, this.apiConfigProvider.getApiConfig().getApiConfig(), this.okApiInterceptors);
    }

    private void runLogin(SdkApiConfig sdkApiConfig, String str) {
        synchronized (this.sessionLock) {
            try {
                if (Objects.equals(str, this.apiConfigProvider.getApiConfig().getSessionKey())) {
                    ApiEndpointResolver.getInstance().overrideUri();
                    String token = this.provider.getToken();
                    ApiDeviceIdProvider apiDeviceIdProvider = this.deviceIdProvider;
                    LoginResponse loginResponse = (LoginResponse) OkApiInterceptorKt.executeWithInterceptors(this.apiClientEngine, ApiExecutableRequest.from(new AuthTokenLoginRequest(token, apiDeviceIdProvider != null ? apiDeviceIdProvider.getDeviceId() : null, null, null), LoginResponse.PARSER), sdkApiConfig.getApiConfig(), this.okApiInterceptors);
                    this.apiConfigProvider.setApiConfig(sdkApiConfig.withSession(loginResponse.sessionKey, loginResponse.secretSessionKey));
                    this.sessionExpired = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void markSessionExpired() {
        this.sessionExpired = true;
    }
}
