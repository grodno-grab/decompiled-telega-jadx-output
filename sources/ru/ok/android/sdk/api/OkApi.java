package ru.ok.android.sdk.api;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.debug.ApiRequestDebugger;
import ru.ok.android.api.rx.core.RxApiClient;
import ru.ok.android.sdk.api.OkApi;
import ru.ok.android.sdk.api.deprecated.DeprecatedDefaultOkApi;
import ru.ok.android.sdk.api.session.ApiSessionStore;
import ru.ok.android.sdk.api.token.ApiTokenInfoProvider;

/* JADX INFO: compiled from: OkApi.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class OkApi {
    private final ApiAppKeyProvider appKeyProvider;
    private final Builder builder;
    private final ApiDeviceIdProvider deviceIdProvider;

    public abstract ApiClient getApiClient();

    public abstract OkApiHolder getOkApiHolder();

    public abstract RxApiClient getRxApiClient();

    public abstract Builder newBuilder();

    public OkApi(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
    }

    public ApiDeviceIdProvider getDeviceIdProvider() {
        return this.deviceIdProvider;
    }

    public ApiAppKeyProvider getAppKeyProvider() {
        return this.appKeyProvider;
    }

    protected final Builder copyFromActual(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return builder.setConfigurationStore(this.builder.getConfigurationStore()).setApiRequestDebugger(this.builder.getApiRequestDebugger()).setTokenProvider(this.builder.getTokenProvider()).setDeviceIdProvider(this.builder.getDeviceIdProvider()).setSessionStore(this.builder.getSessionStore()).setTokenInfoProvider(this.builder.getTokenInfoProvider()).setAppKeyProvider(this.builder.getAppKeyProvider()).setOkApiInterceptors(this.builder.getOkApiInterceptors());
    }

    /* JADX INFO: compiled from: OkApi.kt */
    public static class Builder {
        private ApiAppKeyProvider appKeyProvider;
        private ConfigurationStore configurationStore;
        private ApiDeviceIdProvider deviceIdProvider;
        private ApiSessionStore sessionStore;
        private ApiTokenInfoProvider tokenInfoProvider;
        private TokenProvider tokenProvider = new TokenProvider() { // from class: ru.ok.android.sdk.api.OkApi$Builder$$ExternalSyntheticLambda0
            @Override // ru.ok.android.sdk.api.TokenProvider
            public final String getToken() {
                return OkApi.Builder.tokenProvider$lambda$0();
            }
        };
        private ApiRequestDebugger apiRequestDebugger = ApiRequestDebugger.NO_OP;
        private List okApiInterceptors = CollectionsKt.emptyList();

        /* JADX INFO: Access modifiers changed from: private */
        public static final String tokenProvider$lambda$0() {
            return null;
        }

        public final ConfigurationStore getConfigurationStore() {
            return this.configurationStore;
        }

        public final TokenProvider getTokenProvider() {
            return this.tokenProvider;
        }

        public final ApiDeviceIdProvider getDeviceIdProvider() {
            return this.deviceIdProvider;
        }

        public final ApiRequestDebugger getApiRequestDebugger() {
            return this.apiRequestDebugger;
        }

        public final ApiAppKeyProvider getAppKeyProvider() {
            return this.appKeyProvider;
        }

        public final ApiTokenInfoProvider getTokenInfoProvider() {
            return this.tokenInfoProvider;
        }

        public final ApiSessionStore getSessionStore() {
            return this.sessionStore;
        }

        public final List getOkApiInterceptors() {
            return this.okApiInterceptors;
        }

        public final Builder setConfigurationStore(ConfigurationStore configurationStore) {
            this.configurationStore = configurationStore;
            return this;
        }

        public final Builder withWrappedConfigurationStorage(Function1 transform) {
            Intrinsics.checkNotNullParameter(transform, "transform");
            this.configurationStore = (ConfigurationStore) transform.invoke(this.configurationStore);
            return this;
        }

        public final Builder withWrappedSessionStore(Function1 transform) {
            Intrinsics.checkNotNullParameter(transform, "transform");
            this.sessionStore = (ApiSessionStore) transform.invoke(this.sessionStore);
            return this;
        }

        public final Builder setTokenProvider(TokenProvider tokenProvider) {
            this.tokenProvider = tokenProvider;
            return this;
        }

        public final Builder setDeviceIdProvider(ApiDeviceIdProvider apiDeviceIdProvider) {
            this.deviceIdProvider = apiDeviceIdProvider;
            return this;
        }

        public final Builder setApiRequestDebugger(ApiRequestDebugger apiRequestDebugger) {
            Intrinsics.checkNotNullParameter(apiRequestDebugger, "apiRequestDebugger");
            this.apiRequestDebugger = apiRequestDebugger;
            return this;
        }

        public final Builder setAppKeyProvider(ApiAppKeyProvider apiAppKeyProvider) {
            this.appKeyProvider = apiAppKeyProvider;
            return this;
        }

        public final Builder setTokenInfoProvider(ApiTokenInfoProvider apiTokenInfoProvider) {
            this.tokenInfoProvider = apiTokenInfoProvider;
            return this;
        }

        public final Builder setSessionStore(ApiSessionStore apiSessionStore) {
            this.sessionStore = apiSessionStore;
            return this;
        }

        public final Builder addOkApiInterceptor(OkApiInterceptor okApiInterceptor) {
            Intrinsics.checkNotNullParameter(okApiInterceptor, "okApiInterceptor");
            this.okApiInterceptors = CollectionsKt.plus(this.okApiInterceptors, okApiInterceptor);
            return this;
        }

        public final Builder setOkApiInterceptors(List okApiInterceptors) {
            Intrinsics.checkNotNullParameter(okApiInterceptors, "okApiInterceptors");
            this.okApiInterceptors = okApiInterceptors;
            return this;
        }

        public OkApi build() {
            ConfigurationStore configurationStore = this.configurationStore;
            TokenProvider tokenProvider = this.tokenProvider;
            ApiSessionStore apiSessionStore = this.sessionStore;
            ApiTokenInfoProvider apiTokenInfoProvider = this.tokenInfoProvider;
            ApiAppKeyProvider apiAppKeyProvider = this.appKeyProvider;
            if (apiSessionStore != null && apiTokenInfoProvider != null && apiAppKeyProvider != null) {
                return new DefaultOkApi(this, apiSessionStore, apiTokenInfoProvider, apiAppKeyProvider, this.okApiInterceptors);
            }
            if (configurationStore != null && tokenProvider != null) {
                return new DeprecatedDefaultOkApi(this, configurationStore, tokenProvider, this.okApiInterceptors);
            }
            throw new IllegalArgumentException("You must either provide configurationStore and tokenProvider, either sessionStore, tokenInfoProvider and appKeyProvider");
        }
    }
}
