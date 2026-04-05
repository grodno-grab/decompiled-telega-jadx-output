package ru.ok.android.sdk.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.http.DnsOverHttpApiEndpointProvider;
import ru.ok.android.api.http.HttpApiClient;
import ru.ok.android.api.rx.core.RxApiClient;
import ru.ok.android.commons.http.TcpHttpClient;
import ru.ok.android.sdk.api.OkApi;
import ru.ok.android.sdk.api.dns.dns.ConfigurationUriProvider;
import ru.ok.android.sdk.api.session.ApiSessionStore;
import ru.ok.android.sdk.api.token.ApiTokenInfoProvider;

/* JADX INFO: compiled from: DefaultOkApi.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DefaultOkApi extends OkApi {
    private final ApiClient apiClient;
    private final ApiAppKeyProvider appKeyProvider;
    private final ApiDeviceIdProvider deviceIdProvider;
    private final OkApiHolder okApiHolder;
    private final RxApiClient rxApiClient;

    @Override // ru.ok.android.sdk.api.OkApi
    public ApiAppKeyProvider getAppKeyProvider() {
        return this.appKeyProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultOkApi(OkApi.Builder builder, ApiSessionStore sessionStore, ApiTokenInfoProvider tokenInfoProvider, ApiAppKeyProvider appKeyProvider, List okApiInterceptors) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(sessionStore, "sessionStore");
        Intrinsics.checkNotNullParameter(tokenInfoProvider, "tokenInfoProvider");
        Intrinsics.checkNotNullParameter(appKeyProvider, "appKeyProvider");
        Intrinsics.checkNotNullParameter(okApiInterceptors, "okApiInterceptors");
        this.appKeyProvider = appKeyProvider;
        this.deviceIdProvider = builder.getDeviceIdProvider();
        ExternApiConfigProviderImpl externApiConfigProviderImpl = new ExternApiConfigProviderImpl(sessionStore, getAppKeyProvider());
        HttpApiClient httpApiClient = new HttpApiClient(new TcpHttpClient());
        httpApiClient.setRequestDebugger(builder.getApiRequestDebugger());
        httpApiClient.setEndpointProvider(new DnsOverHttpApiEndpointProvider(new ConfigurationUriProvider(externApiConfigProviderImpl), DnsOverHttpApiEndpointProvider.CacheStrategy.TTL, DnsOverHttpApiEndpointProvider.FallbackStrategy.FOREVER));
        SimpleApiClient simpleApiClient = new SimpleApiClient(httpApiClient, externApiConfigProviderImpl, tokenInfoProvider, builder.getDeviceIdProvider(), okApiInterceptors);
        this.okApiHolder = new OkApiHolderImpl(externApiConfigProviderImpl, simpleApiClient, httpApiClient);
        this.apiClient = simpleApiClient;
        this.rxApiClient = new RxApiClient(simpleApiClient);
    }

    @Override // ru.ok.android.sdk.api.OkApi
    public ApiClient getApiClient() {
        return this.apiClient;
    }

    @Override // ru.ok.android.sdk.api.OkApi
    public RxApiClient getRxApiClient() {
        return this.rxApiClient;
    }

    @Override // ru.ok.android.sdk.api.OkApi
    public OkApiHolder getOkApiHolder() {
        return this.okApiHolder;
    }

    @Override // ru.ok.android.sdk.api.OkApi
    public OkApi.Builder newBuilder() {
        return copyFromActual(new OkApi.Builder());
    }

    @Override // ru.ok.android.sdk.api.OkApi
    public ApiDeviceIdProvider getDeviceIdProvider() {
        return this.deviceIdProvider;
    }
}
