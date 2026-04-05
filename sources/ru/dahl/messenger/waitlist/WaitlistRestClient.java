package ru.dahl.messenger.waitlist;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import ru.dahl.messenger.data.rest.RestClient;

/* JADX INFO: loaded from: classes5.dex */
public final class WaitlistRestClient {
    private static final String BASE_URL = "https://gate.telega.info/v1/";
    public static final WaitlistRestClient INSTANCE = new WaitlistRestClient();
    private static final Lazy restService$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.waitlist.WaitlistRestClient$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WaitlistRestClient.restService_delegate$lambda$0();
        }
    });

    private WaitlistRestClient() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WaitlistRestService restService_delegate$lambda$0() {
        Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl(BASE_URL);
        RestClient restClient = RestClient.INSTANCE;
        return (WaitlistRestService) builderBaseUrl.client(restClient.getAuthOkHttpClient()).addConverterFactory(restClient.getGsonConverterFactory()).build().create(WaitlistRestService.class);
    }

    public final WaitlistRestService getRestService() {
        Object value = restService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WaitlistRestService) value;
    }
}
