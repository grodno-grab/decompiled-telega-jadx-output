package ru.dahl.messenger.dc;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import ru.dahl.messenger.data.rest.RestClient;

/* JADX INFO: compiled from: DCRestClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DCRestClient {
    public static final DCRestClient INSTANCE = new DCRestClient();
    private static final Lazy restService$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.dc.DCRestClient$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DCRestClient.restService_delegate$lambda$0();
        }
    });

    private DCRestClient() {
    }

    public final DCRestService getRestService() {
        Object value = restService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DCRestService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DCRestService restService_delegate$lambda$0() {
        Retrofit.Builder builder = new Retrofit.Builder();
        RestClient restClient = RestClient.INSTANCE;
        return (DCRestService) builder.baseUrl(restClient.getBASE_URL()).client(restClient.getAuthOkHttpClient()).addConverterFactory(restClient.getGsonConverterFactory()).build().create(DCRestService.class);
    }
}
