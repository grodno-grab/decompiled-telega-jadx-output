package ru.ok.android.externcalls.sdk.api.request;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.methods.batch.execute.BatchApiRequest;
import ru.ok.android.api.methods.batch.execute.BatchApiResult;

/* JADX INFO: compiled from: BatchRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BatchRequestKt {
    public static final ApiExecutableRequest toBatchRequest(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        BatchApiRequest.Builder builderBatchBuilder = BatchApiRequest.Companion.batchBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderBatchBuilder.add((ApiExecutableRequest) it.next());
        }
        return builderBatchBuilder.build();
    }

    public static final List parseBatchResponse(BatchApiResult batchApiResult, List requests) {
        Intrinsics.checkNotNullParameter(batchApiResult, "<this>");
        Intrinsics.checkNotNullParameter(requests, "requests");
        List list = requests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(batchApiResult.get((ApiExecutableRequest) it.next()));
        }
        return arrayList;
    }
}
