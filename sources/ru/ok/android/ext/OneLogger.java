package ru.ok.android.ext;

import com.fasterxml.jackson.core.JsonFactory;
import javax.inject.Provider;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.http.HttpApiClient;
import ru.ok.android.api.methods.auth.anonymLogin.AnonymLoginApiRequestV1;
import ru.ok.android.api.methods.authV2.anonymLogin.AnonymLoginApiResult;
import ru.ok.android.api.session.ApiConfigStore;
import ru.ok.android.api.session.ApiSessionCallback;
import ru.ok.android.commons.http.HttpClient;
import ru.ok.android.commons.http.TcpHttpClient;
import ru.ok.android.onelog.OneLogImpl;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OneLogger {
    private static volatile Provider API_CLIENT_PROVIDER;

    public static void ensureInitialized() {
        if (API_CLIENT_PROVIDER != null) {
            return;
        }
        throw new IllegalStateException(OneLogger.class.getName() + " is not initialized, please call init() method on this class\nYou can find this class in \"ru.ok.android:onelogger:0.1.1" + JsonFactory.DEFAULT_QUOTE_CHAR);
    }

    public static synchronized void init(Provider provider) {
        init(provider, 15261);
    }

    public static synchronized void init(Provider provider, int i) {
        checkDoubleInit();
        API_CLIENT_PROVIDER = provider;
        OneLogImpl oneLogImpl = OneLogImpl.getInstance();
        oneLogImpl.attachApiClient(API_CLIENT_PROVIDER);
        oneLogImpl.setUploadJobId(i);
    }

    public static Provider mkDefaultApiClient(String str, String str2) {
        HttpApiClient httpApiClientMkDefaultApiClientEngine = mkDefaultApiClientEngine(mkDefaultHttpClient());
        return mkApiClient(httpApiClientMkDefaultApiClientEngine, mkDefaultConfigStore(str), mkDefaultApiSessionCallback(httpApiClientMkDefaultApiClientEngine, str2));
    }

    public static Provider mkApiClient(final ApiClientEngine apiClientEngine, final ApiConfigStore apiConfigStore, final ApiSessionCallback apiSessionCallback) {
        return new DCheckProvider() { // from class: ru.ok.android.ext.OneLogger.1
            @Override // ru.ok.android.ext.DCheckProvider
            public ApiClient create() {
                return ApiClient.create(apiClientEngine, apiConfigStore, apiSessionCallback);
            }
        };
    }

    public static HttpClient mkDefaultHttpClient() {
        return new TcpHttpClient();
    }

    public static HttpApiClient mkDefaultApiClientEngine(HttpClient httpClient) {
        return new HttpApiClient(httpClient);
    }

    public static ApiConfigStore mkDefaultConfigStore(String str) {
        return ApiConfigStore.create(ApiConfig.EMPTY.withApplication(str));
    }

    public static ApiSessionCallback mkDefaultApiSessionCallback(final ApiClientEngine apiClientEngine, final String str) {
        if (str == null) {
            str = "test";
        }
        return new ApiSessionCallback() { // from class: ru.ok.android.ext.OneLogger.2
            @Override // ru.ok.android.api.session.ApiSessionCallback
            public ApiConfig provideAnonymousSession(ApiConfig apiConfig, ApiInvocationException apiInvocationException) {
                AnonymLoginApiResult anonymLoginApiResult = (AnonymLoginApiResult) apiClientEngine.execute(new AnonymLoginApiRequestV1(str, null, null, null), apiConfig);
                return apiConfig.withoutUser().withSession(anonymLoginApiResult.getSessionKey(), anonymLoginApiResult.getSessionSecret());
            }
        };
    }

    private static void checkDoubleInit() {
        if (API_CLIENT_PROVIDER == null) {
            return;
        }
        throw new IllegalStateException(OneLogger.class.getName() + " is already initialized");
    }
}
