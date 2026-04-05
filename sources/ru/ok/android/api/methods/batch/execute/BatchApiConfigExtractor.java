package ru.ok.android.api.methods.batch.execute;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.session.ApiConfigExtractor;

/* JADX INFO: compiled from: BatchApiConfigExtractor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BatchApiConfigExtractor implements ApiConfigExtractor {
    public static final BatchApiConfigExtractor INSTANCE = new BatchApiConfigExtractor();

    private BatchApiConfigExtractor() {
    }

    @Override // ru.ok.android.api.session.ApiConfigExtractor
    public ApiConfig extractApiConfig(ApiConfig prevApiConfig, BatchApiResult data) {
        Intrinsics.checkNotNullParameter(prevApiConfig, "prevApiConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        for (ApiResultRecord apiResultRecord : data.getRecords$odnoklassniki_android_api_release()) {
            prevApiConfig = apiResultRecord.extractApiConfig(prevApiConfig);
        }
        return prevApiConfig;
    }
}
