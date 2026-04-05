package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import ru.ok.android.api.session.ApiConfigStore;
import ru.ok.android.api.session.ApiSessionCallback;
import ru.ok.android.api.session.ApiSessionChangedException;
import ru.ok.android.api.session.SimpleApiConfigStore;

/* JADX INFO: compiled from: ApiClientAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiClientAdapter implements ApiClient {
    private final ApiSessionCallback callback;
    private final ApiConfigStore configStore;
    private final ApiClientEngine engine;

    public ApiClientAdapter(ApiClientEngine engine, ApiConfigStore configStore, ApiSessionCallback callback) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.engine = engine;
        this.configStore = configStore;
        this.callback = callback;
    }

    @Override // ru.ok.android.api.core.ApiClient
    public Object execute(ApiExecutableRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return request.getScopeAfter() != ApiScopeAfter.SAME ? executeExclusive(request, this.configStore) : executeConcurrent(request, this.configStore);
    }

    private final Object executeExclusive(final ApiExecutableRequest apiExecutableRequest, ApiConfigStore apiConfigStore) throws ApiInvocationException {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = null;
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        apiConfigStore.updateApiConfig(new ApiConfigStore.Updater() { // from class: ru.ok.android.api.core.ApiClientAdapter$$ExternalSyntheticLambda1
            @Override // ru.ok.android.api.session.ApiConfigStore.Updater
            public final ApiConfig invoke(ApiConfig apiConfig) {
                return ApiClientAdapter.executeExclusive$lambda$0(ref$ObjectRef, this, apiExecutableRequest, ref$ObjectRef2, apiConfig);
            }
        });
        ApiInvocationException apiInvocationException = (ApiInvocationException) ref$ObjectRef2.element;
        if (apiInvocationException == null) {
            return ref$ObjectRef.element;
        }
        throw apiInvocationException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiConfig executeExclusive$lambda$0(Ref$ObjectRef result, ApiClientAdapter this$0, ApiExecutableRequest request, Ref$ObjectRef failure, ApiConfig prevConfig) {
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(failure, "$failure");
        Intrinsics.checkNotNullParameter(prevConfig, "prevConfig");
        SimpleApiConfigStore simpleApiConfigStore = new SimpleApiConfigStore(prevConfig);
        try {
            result.element = this$0.executeConcurrent(request, simpleApiConfigStore);
        } catch (ApiInvocationException e) {
            failure.element = e;
        }
        return simpleApiConfigStore.getApiConfig();
    }

    private final Object executeConcurrent(ApiExecutableRequest apiExecutableRequest, ApiConfigStore apiConfigStore) throws ApiInvocationException {
        ApiConfig apiConfigConfigureConcurrent$default = configureConcurrent$default(this, apiExecutableRequest.getScope(), apiConfigStore, null, null, 12, null);
        try {
            return executeSingle(apiExecutableRequest, apiConfigStore, apiConfigConfigureConcurrent$default);
        } catch (ApiInvocationException e) {
            if (e instanceof ApiSessionChangedException) {
                ApiSessionChangedException apiSessionChangedException = (ApiSessionChangedException) e;
                return executeSingle(apiExecutableRequest, apiConfigStore, reconfigureConcurrent(apiConfigStore, apiConfigConfigureConcurrent$default.getSessionKey(), apiSessionChangedException.getSessionKey(), apiSessionChangedException.getSessionSecret()));
            }
            if (e.getErrorCode() == 103 || e.getErrorCode() == 102 || (e.getErrorCode() == 401 && apiConfigConfigureConcurrent$default.getUserId() != null)) {
                return executeSingle(apiExecutableRequest, apiConfigStore, configureConcurrent(apiExecutableRequest.getScope(), apiConfigStore, apiConfigConfigureConcurrent$default.getSessionKey(), e));
            }
            throw e;
        }
    }

    private final Object executeSingle(ApiExecutableRequest apiExecutableRequest, ApiConfigStore apiConfigStore, ApiConfig apiConfig) {
        Object objExecute = this.engine.execute(apiExecutableRequest, apiConfig);
        if (apiExecutableRequest.getScopeAfter() != ApiScopeAfter.SAME) {
            apiConfigStore.setApiConfig(apiExecutableRequest.getConfigExtractor().extractApiConfig(apiConfig, objExecute));
        }
        return objExecute;
    }

    static /* synthetic */ ApiConfig configureConcurrent$default(ApiClientAdapter apiClientAdapter, ApiScope apiScope, ApiConfigStore apiConfigStore, String str, ApiInvocationException apiInvocationException, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            apiInvocationException = null;
        }
        return apiClientAdapter.configureConcurrent(apiScope, apiConfigStore, str, apiInvocationException);
    }

    private final ApiConfig configureConcurrent(ApiScope apiScope, ApiConfigStore apiConfigStore, String str, ApiInvocationException apiInvocationException) throws ApiScopeException {
        ApiConfig apiConfig = apiConfigStore.getApiConfig();
        if (apiScope != ApiScope.SESSION) {
            return apiScope == ApiScope.OPT_SESSION ? (apiConfig.getSessionKey() == null || Intrinsics.areEqual(apiConfig.getSessionKey(), str)) ? configureExclusive(apiScope, apiConfigStore, str, apiInvocationException) : apiConfig : apiConfig;
        }
        if (apiConfig.getUserId() != null) {
            return (apiConfig.getSessionKey() == null || Intrinsics.areEqual(apiConfig.getSessionKey(), str)) ? configureExclusive(apiScope, apiConfigStore, str, apiInvocationException) : apiConfig;
        }
        throw new ApiScopeException("No user for session", apiInvocationException);
    }

    private final ApiConfig configureExclusive(final ApiScope apiScope, ApiConfigStore apiConfigStore, final String str, final ApiInvocationException apiInvocationException) throws Throwable {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        apiConfigStore.updateApiConfig(new ApiConfigStore.Updater() { // from class: ru.ok.android.api.core.ApiClientAdapter$$ExternalSyntheticLambda2
            @Override // ru.ok.android.api.session.ApiConfigStore.Updater
            public final ApiConfig invoke(ApiConfig apiConfig) {
                return ApiClientAdapter.configureExclusive$lambda$1(str, apiScope, this, apiInvocationException, ref$ObjectRef2, ref$ObjectRef, apiConfig);
            }
        });
        Throwable th = (Throwable) ref$ObjectRef2.element;
        if (th != null) {
            throw th;
        }
        Object obj = ref$ObjectRef.element;
        Intrinsics.checkNotNull(obj);
        return (ApiConfig) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiConfig configureExclusive$lambda$1(String str, ApiScope scope, ApiClientAdapter this$0, ApiInvocationException apiInvocationException, Ref$ObjectRef failure, Ref$ObjectRef resultConfig, ApiConfig prevConfig) {
        ApiConfig apiConfigProvideSession;
        Intrinsics.checkNotNullParameter(scope, "$scope");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(failure, "$failure");
        Intrinsics.checkNotNullParameter(resultConfig, "$resultConfig");
        Intrinsics.checkNotNullParameter(prevConfig, "prevConfig");
        ApiConfig apiConfigWithoutSession = !Intrinsics.areEqual(prevConfig.getSessionKey(), str) ? prevConfig : prevConfig.withoutSession();
        try {
            ApiScope apiScope = ApiScope.SESSION;
            if (scope == apiScope) {
                if (apiConfigWithoutSession.getUserId() != null) {
                    apiConfigProvideSession = apiConfigWithoutSession.getSessionKey() != null ? apiConfigWithoutSession : this$0.callback.provideSession(prevConfig, apiInvocationException);
                } else {
                    throw new ApiScopeException("No user for session", apiInvocationException);
                }
            } else if (scope == ApiScope.OPT_SESSION && apiConfigWithoutSession.getSessionKey() == null) {
                apiConfigProvideSession = apiConfigWithoutSession.getAuthToken() != null ? this$0.callback.provideSession(apiConfigWithoutSession, apiInvocationException) : this$0.callback.provideAnonymousSession(apiConfigWithoutSession, apiInvocationException);
            }
            if (scope == apiScope && apiConfigProvideSession.getSessionKey() == null) {
                failure.element = new ApiScopeException("Couldn't provide session", apiInvocationException);
            } else if (scope == ApiScope.OPT_SESSION && apiConfigProvideSession.getSessionKey() == null) {
                failure.element = new ApiScopeException("Couldn't provide anonymous session", apiInvocationException);
            } else {
                resultConfig.element = apiConfigProvideSession;
            }
            return apiConfigProvideSession;
        } catch (Throwable th) {
            failure.element = th;
            return apiConfigWithoutSession;
        }
    }

    private final ApiConfig reconfigureConcurrent(ApiConfigStore apiConfigStore, final String str, final String str2, final String str3) {
        return apiConfigStore.updateApiConfig(new ApiConfigStore.Updater() { // from class: ru.ok.android.api.core.ApiClientAdapter$$ExternalSyntheticLambda0
            @Override // ru.ok.android.api.session.ApiConfigStore.Updater
            public final ApiConfig invoke(ApiConfig apiConfig) {
                return ApiClientAdapter.reconfigureConcurrent$lambda$2(str, str2, str3, apiConfig);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiConfig reconfigureConcurrent$lambda$2(String str, String toSessionKey, String toSessionSecret, ApiConfig prevConfig) {
        Intrinsics.checkNotNullParameter(toSessionKey, "$toSessionKey");
        Intrinsics.checkNotNullParameter(toSessionSecret, "$toSessionSecret");
        Intrinsics.checkNotNullParameter(prevConfig, "prevConfig");
        return !Intrinsics.areEqual(prevConfig.getSessionKey(), str) ? prevConfig : prevConfig.getUserId() != null ? prevConfig.withUser(prevConfig.getUserId(), toSessionKey).withSession(toSessionKey, toSessionSecret) : prevConfig.withSession(toSessionKey, toSessionSecret);
    }
}
