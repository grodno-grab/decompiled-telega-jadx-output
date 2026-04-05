package ru.ok.android.api.rx.core;

import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.Callable;
import ru.ok.android.api.core.ApiClient;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.json.JsonParser;

/* JADX INFO: loaded from: classes5.dex */
public final class RxApiClient {
    private final ApiClient delegate;
    private final Scheduler scheduler = Schedulers.io();

    public RxApiClient(ApiClient apiClient) {
        this.delegate = apiClient;
    }

    public Single execute(ApiRequest apiRequest, JsonParser jsonParser) {
        return execute(ApiExecutableRequest.from(apiRequest, jsonParser));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$execute$0(ApiExecutableRequest apiExecutableRequest) {
        return this.delegate.execute(apiExecutableRequest);
    }

    public Single execute(final ApiExecutableRequest apiExecutableRequest) {
        return Single.fromCallable(new Callable() { // from class: ru.ok.android.api.rx.core.RxApiClient$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.lambda$execute$0(apiExecutableRequest);
            }
        }).subscribeOn(this.scheduler);
    }
}
