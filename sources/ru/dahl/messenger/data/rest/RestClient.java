package ru.dahl.messenger.data.rest;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.dahl.messenger.data.auth.AuthInterceptor;
import ru.dahl.messenger.data.auth.TokenAuthenticator;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Json;

/* JADX INFO: compiled from: RestClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RestClient {
    public static final String API_URL = "https://api.telega.info/v1/";
    private static final String BASE_URL;
    public static final RestClient INSTANCE = new RestClient();
    public static final String TEST_API_URL = "https://api.stage.telega.info/v1/";
    private static final Lazy authOkHttpClient$delegate;
    private static final Lazy authService$delegate;
    private static final GsonConverterFactory gsonConverterFactory;
    private static final ConcurrentHashMap<Long, ModerationService> moderationServices;
    private static final ConcurrentHashMap<Long, OkHttpClient> okHttpClients;
    private static final ConcurrentHashMap<Long, RestService> restServices;
    private static final ConcurrentHashMap<Long, ReviewService> reviewServices;
    private static final ConcurrentHashMap<Long, SettingsService> settingsServices;

    private RestClient() {
    }

    public final String getBASE_URL() {
        return BASE_URL;
    }

    static {
        String str;
        if (DahlSettings.INSTANCE.isTestBaseUrl()) {
            str = TEST_API_URL;
        } else {
            str = API_URL;
        }
        BASE_URL = str;
        okHttpClients = new ConcurrentHashMap<>();
        restServices = new ConcurrentHashMap<>();
        settingsServices = new ConcurrentHashMap<>();
        moderationServices = new ConcurrentHashMap<>();
        reviewServices = new ConcurrentHashMap<>();
        GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create(Json.INSTANCE.getGson());
        Intrinsics.checkNotNullExpressionValue(gsonConverterFactoryCreate, "create(...)");
        gsonConverterFactory = gsonConverterFactoryCreate;
        authOkHttpClient$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.data.rest.RestClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RestClient.authOkHttpClient_delegate$lambda$1();
            }
        });
        authService$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.data.rest.RestClient$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RestClient.authService_delegate$lambda$4();
            }
        });
    }

    public final GsonConverterFactory getGsonConverterFactory() {
        return gsonConverterFactory;
    }

    public final OkHttpClient getOkHttpClient(long j) {
        ConcurrentHashMap<Long, OkHttpClient> concurrentHashMap = okHttpClients;
        Long lValueOf = Long.valueOf(j);
        OkHttpClient okHttpClient = concurrentHashMap.get(lValueOf);
        if (okHttpClient == null) {
            OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().authenticator(new TokenAuthenticator(j)).addInterceptor(new HeadersInterceptor()).addInterceptor(new AuthInterceptor(j)).addInterceptor(new RetryInterceptor(2));
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient okHttpClientBuild = builderAddInterceptor.connectTimeout(5L, timeUnit).readTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).retryOnConnectionFailure(true).build();
            OkHttpClient okHttpClientPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, okHttpClientBuild);
            okHttpClient = okHttpClientPutIfAbsent == null ? okHttpClientBuild : okHttpClientPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(okHttpClient, "getOrPut(...)");
        return okHttpClient;
    }

    public final OkHttpClient getAuthOkHttpClient() {
        return (OkHttpClient) authOkHttpClient$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient authOkHttpClient_delegate$lambda$1() {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new HeadersInterceptor()).addInterceptor(new RetryInterceptor(0, 1, null));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builderAddInterceptor.connectTimeout(5L, timeUnit).readTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).retryOnConnectionFailure(true).build();
    }

    public final RestService getRestService(long j) {
        ConcurrentHashMap<Long, RestService> concurrentHashMap = restServices;
        Long lValueOf = Long.valueOf(j);
        RestService restService = concurrentHashMap.get(lValueOf);
        if (restService == null) {
            RestService restService2 = (RestService) new Retrofit.Builder().baseUrl(BASE_URL).client(INSTANCE.getOkHttpClient(j)).addConverterFactory(gsonConverterFactory).build().create(RestService.class);
            RestService restServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, restService2);
            restService = restServicePutIfAbsent == null ? restService2 : restServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(restService, "getOrPut(...)");
        return restService;
    }

    public final SettingsService getSettingsService(long j) {
        ConcurrentHashMap<Long, SettingsService> concurrentHashMap = settingsServices;
        Long lValueOf = Long.valueOf(j);
        SettingsService settingsService = concurrentHashMap.get(lValueOf);
        if (settingsService == null) {
            SettingsService settingsService2 = (SettingsService) new Retrofit.Builder().baseUrl(BASE_URL).client(INSTANCE.getOkHttpClient(j)).addConverterFactory(gsonConverterFactory).build().create(SettingsService.class);
            SettingsService settingsServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, settingsService2);
            settingsService = settingsServicePutIfAbsent == null ? settingsService2 : settingsServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(settingsService, "getOrPut(...)");
        return settingsService;
    }

    public final AuthService getAuthService() {
        Object value = authService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AuthService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthService authService_delegate$lambda$4() {
        return (AuthService) new Retrofit.Builder().baseUrl(BASE_URL).client(INSTANCE.getAuthOkHttpClient()).addConverterFactory(gsonConverterFactory).build().create(AuthService.class);
    }

    public final ModerationService getModerationService(long j) {
        ConcurrentHashMap<Long, ModerationService> concurrentHashMap = moderationServices;
        Long lValueOf = Long.valueOf(j);
        ModerationService moderationService = concurrentHashMap.get(lValueOf);
        if (moderationService == null) {
            ModerationService moderationService2 = (ModerationService) new Retrofit.Builder().baseUrl(BASE_URL).client(INSTANCE.getOkHttpClient(j)).addConverterFactory(gsonConverterFactory).build().create(ModerationService.class);
            ModerationService moderationServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, moderationService2);
            moderationService = moderationServicePutIfAbsent == null ? moderationService2 : moderationServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(moderationService, "getOrPut(...)");
        return moderationService;
    }

    public final ReviewService getReviewService(long j) {
        ConcurrentHashMap<Long, ReviewService> concurrentHashMap = reviewServices;
        Long lValueOf = Long.valueOf(j);
        ReviewService reviewService = concurrentHashMap.get(lValueOf);
        if (reviewService == null) {
            ReviewService reviewService2 = (ReviewService) new Retrofit.Builder().baseUrl(BASE_URL).client(INSTANCE.getOkHttpClient(j)).addConverterFactory(gsonConverterFactory).build().create(ReviewService.class);
            ReviewService reviewServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, reviewService2);
            reviewService = reviewServicePutIfAbsent == null ? reviewService2 : reviewServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(reviewService, "getOrPut(...)");
        return reviewService;
    }
}
