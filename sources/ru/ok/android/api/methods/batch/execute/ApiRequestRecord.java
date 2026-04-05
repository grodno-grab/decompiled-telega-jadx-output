package ru.ok.android.api.methods.batch.execute;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiUris;

/* JADX INFO: compiled from: ApiRequestRecord.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiRequestRecord {
    public final String condition;
    public final Object handle;
    public final String method;
    public final ApiExecutableRequest request;
    public final boolean skipOnError;

    public ApiRequestRecord(Object handle, ApiExecutableRequest request, boolean z, String str) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(request, "request");
        this.handle = handle;
        this.request = request;
        this.skipOnError = z;
        this.condition = str;
        this.method = ApiUris.parseMethod(request.getUri());
    }
}
