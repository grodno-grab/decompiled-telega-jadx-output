package ru.dahl.messenger.promo;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import ru.dahl.messenger.data.rest.RestClient;

/* JADX INFO: compiled from: PromoRestClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoRestClient {
    public static final PromoRestClient INSTANCE = new PromoRestClient();
    private static final ConcurrentHashMap<Long, PromoService> restServices = new ConcurrentHashMap<>();

    private PromoRestClient() {
    }

    public final PromoService getAdsRestService(long j) {
        ConcurrentHashMap<Long, PromoService> concurrentHashMap = restServices;
        Long lValueOf = Long.valueOf(j);
        PromoService promoService = concurrentHashMap.get(lValueOf);
        if (promoService == null) {
            Retrofit.Builder builder = new Retrofit.Builder();
            RestClient restClient = RestClient.INSTANCE;
            PromoService promoService2 = (PromoService) builder.baseUrl(restClient.getBASE_URL()).client(restClient.getOkHttpClient(j)).addConverterFactory(restClient.getGsonConverterFactory()).build().create(PromoService.class);
            PromoService promoServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, promoService2);
            promoService = promoServicePutIfAbsent == null ? promoService2 : promoServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(promoService, "getOrPut(...)");
        return promoService;
    }
}
