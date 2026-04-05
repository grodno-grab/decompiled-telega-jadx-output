package ru.ok.android.api.methods.batch.execute;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiExecutableRequest;

/* JADX INFO: compiled from: BatchApiResult.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BatchApiResult {
    private final ApiResultRecord[] records;

    public BatchApiResult(ApiResultRecord[] records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.records = records;
    }

    public final ApiResultRecord[] getRecords$odnoklassniki_android_api_release() {
        return this.records;
    }

    public final Object get(ApiExecutableRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        for (ApiResultRecord apiResultRecord : this.records) {
            if (apiResultRecord.handle == request) {
                return apiResultRecord.getOrNull();
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
