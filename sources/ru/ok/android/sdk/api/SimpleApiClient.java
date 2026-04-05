package ru.ok.android.sdk.api;

import android.net.Uri;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.core.ApiScopeException;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.sdk.api.config.SdkApiConfig;
import ru.ok.android.sdk.api.dns.dns.ApiEndpointResolver;
import ru.ok.android.sdk.api.login.AuthTokenLoginRequest;
import ru.ok.android.sdk.api.login.LoginResponse;
import ru.ok.android.sdk.api.token.ApiTokenInfoProvider;

/* JADX INFO: compiled from: SimpleApiClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SimpleApiClient implements ApiClient {
    private final ApiClientEngine apiClientEngine;
    private final ExternApiConfigProvider apiConfigProvider;
    private final ApiDeviceIdProvider deviceIdProvider;
    private final List okApiInterceptors;
    private final ApiTokenInfoProvider provider;
    private volatile boolean sessionExpired;
    private final ReentrantLock sessionLock;

    public SimpleApiClient(ApiClientEngine apiClientEngine, ExternApiConfigProvider apiConfigProvider, ApiTokenInfoProvider provider, ApiDeviceIdProvider apiDeviceIdProvider, List okApiInterceptors) {
        Intrinsics.checkNotNullParameter(apiClientEngine, "apiClientEngine");
        Intrinsics.checkNotNullParameter(apiConfigProvider, "apiConfigProvider");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(okApiInterceptors, "okApiInterceptors");
        this.apiClientEngine = apiClientEngine;
        this.apiConfigProvider = apiConfigProvider;
        this.provider = provider;
        this.deviceIdProvider = apiDeviceIdProvider;
        this.okApiInterceptors = okApiInterceptors;
        this.sessionLock = new ReentrantLock();
    }

    @Override // ru.ok.android.api.core.ApiClient
    public Object execute(ApiExecutableRequest request) throws ApiInvocationException {
        Intrinsics.checkNotNullParameter(request, "request");
        SdkApiConfig apiConfig = this.apiConfigProvider.getApiConfig();
        String sessionKey = apiConfig.getSessionKey();
        try {
            ReentrantLock reentrantLock = this.sessionLock;
            reentrantLock.lock();
            try {
                if (this.sessionExpired || sessionKey == null) {
                    runLogin(apiConfig, sessionKey);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                ApiEndpointResolver.getInstance().overrideUri();
                ApiConfig apiConfig2 = this.apiConfigProvider.getApiConfig().getApiConfig();
                Intrinsics.checkNotNullExpressionValue(apiConfig2, "getApiConfig(...)");
                return OkApiInterceptorKt.executeWithInterceptors(this.apiClientEngine, request, apiConfig2, this.okApiInterceptors);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (ApiInvocationException e) {
            if (request.getScopeAfter() == ApiScopeAfter.SAME && ApiErrorCasesKt.isAuthError(e)) {
                return executeWithRelogin(request);
            }
            throw e;
        } catch (ApiScopeException unused) {
            return executeWithRelogin(request);
        }
    }

    private final Object executeWithRelogin(ApiExecutableRequest apiExecutableRequest) {
        SdkApiConfig apiConfig = this.apiConfigProvider.getApiConfig();
        runLogin(apiConfig, apiConfig.getSessionKey());
        ApiClientEngine apiClientEngine = this.apiClientEngine;
        ApiConfig apiConfig2 = this.apiConfigProvider.getApiConfig().getApiConfig();
        Intrinsics.checkNotNullExpressionValue(apiConfig2, "getApiConfig(...)");
        return OkApiInterceptorKt.executeWithInterceptors(apiClientEngine, apiExecutableRequest, apiConfig2, this.okApiInterceptors);
    }

    private final void runLogin(SdkApiConfig sdkApiConfig, String str) {
        ReentrantLock reentrantLock = this.sessionLock;
        reentrantLock.lock();
        try {
            if (Intrinsics.areEqual(str, this.apiConfigProvider.getApiConfig().getSessionKey()) || this.sessionExpired) {
                ApiTokenInfoProvider.Info tokenInfo = this.provider.getTokenInfo();
                SdkApiConfig sdkApiConfigWithUri = sdkApiConfig.withUri("api", Uri.parse(tokenInfo.getApiEndpoint()));
                ExternApiConfigProvider externApiConfigProvider = this.apiConfigProvider;
                Intrinsics.checkNotNull(sdkApiConfigWithUri);
                externApiConfigProvider.setApiConfig(sdkApiConfigWithUri);
                ApiEndpointResolver.getInstance().overrideUri();
                runLoginWithConfiguredUrl(sdkApiConfigWithUri, tokenInfo.getToken());
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    private final void runLoginWithConfiguredUrl(SdkApiConfig sdkApiConfig, String str) {
        ReentrantLock reentrantLock = this.sessionLock;
        reentrantLock.lock();
        try {
            ApiDeviceIdProvider apiDeviceIdProvider = this.deviceIdProvider;
            AuthTokenLoginRequest authTokenLoginRequest = new AuthTokenLoginRequest(str, apiDeviceIdProvider != null ? apiDeviceIdProvider.getDeviceId() : null, null, null);
            ApiExecutableRequest.Companion companion = ApiExecutableRequest.Companion;
            JsonParser PARSER = LoginResponse.PARSER;
            Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
            ApiExecutableRequest apiExecutableRequestFrom = companion.from(authTokenLoginRequest, PARSER);
            ApiClientEngine apiClientEngine = this.apiClientEngine;
            ApiConfig apiConfig = sdkApiConfig.getApiConfig();
            Intrinsics.checkNotNullExpressionValue(apiConfig, "getApiConfig(...)");
            LoginResponse loginResponse = (LoginResponse) OkApiInterceptorKt.executeWithInterceptors(apiClientEngine, apiExecutableRequestFrom, apiConfig, this.okApiInterceptors);
            ExternApiConfigProvider externApiConfigProvider = this.apiConfigProvider;
            SdkApiConfig sdkApiConfigWithSession = sdkApiConfig.withSession(loginResponse.sessionKey, loginResponse.secretSessionKey);
            Intrinsics.checkNotNullExpressionValue(sdkApiConfigWithSession, "withSession(...)");
            externApiConfigProvider.setApiConfig(sdkApiConfigWithSession);
            this.sessionExpired = false;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void markSessionExpired() {
        this.sessionExpired = true;
    }
}
