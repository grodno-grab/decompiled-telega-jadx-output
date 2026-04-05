package ru.dahl.messenger.proxy;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import ru.dahl.messenger.data.rest.RestClient;

/* JADX INFO: compiled from: ProxyRestClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProxyRestClient {
    public static final ProxyRestClient INSTANCE = new ProxyRestClient();
    private static final ConcurrentHashMap<Long, ProxyRestService> restServices = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Long, ProxyStatsRestService> statsRestServices = new ConcurrentHashMap<>();

    private ProxyRestClient() {
    }

    public final ProxyRestService getRestService(long j) {
        ConcurrentHashMap<Long, ProxyRestService> concurrentHashMap = restServices;
        Long lValueOf = Long.valueOf(j);
        ProxyRestService proxyRestService = concurrentHashMap.get(lValueOf);
        if (proxyRestService == null) {
            Retrofit.Builder builder = new Retrofit.Builder();
            RestClient restClient = RestClient.INSTANCE;
            ProxyRestService proxyRestService2 = (ProxyRestService) builder.baseUrl(restClient.getBASE_URL()).client(restClient.getOkHttpClient(j)).addConverterFactory(restClient.getGsonConverterFactory()).build().create(ProxyRestService.class);
            ProxyRestService proxyRestServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, proxyRestService2);
            proxyRestService = proxyRestServicePutIfAbsent == null ? proxyRestService2 : proxyRestServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(proxyRestService, "getOrPut(...)");
        return proxyRestService;
    }

    public final ProxyStatsRestService getStatsRestService(long j) {
        ConcurrentHashMap<Long, ProxyStatsRestService> concurrentHashMap = statsRestServices;
        Long lValueOf = Long.valueOf(j);
        ProxyStatsRestService proxyStatsRestService = concurrentHashMap.get(lValueOf);
        if (proxyStatsRestService == null) {
            Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl("https://stats.dahlmessenger.com/v1/");
            RestClient restClient = RestClient.INSTANCE;
            ProxyStatsRestService proxyStatsRestService2 = (ProxyStatsRestService) builderBaseUrl.client(restClient.getOkHttpClient(j)).addConverterFactory(restClient.getGsonConverterFactory()).build().create(ProxyStatsRestService.class);
            ProxyStatsRestService proxyStatsRestServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, proxyStatsRestService2);
            proxyStatsRestService = proxyStatsRestServicePutIfAbsent == null ? proxyStatsRestService2 : proxyStatsRestServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(proxyStatsRestService, "getOrPut(...)");
        return proxyStatsRestService;
    }
}
