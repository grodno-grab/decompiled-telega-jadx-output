package ru.ok.android.api.core;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.methods.batch.execute.BatchApiRequest;

/* JADX INFO: compiled from: ApiRequests.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApiRequests {
    public static final String extractLogTag(ApiRequest apiRequest) {
        Intrinsics.checkNotNullParameter(apiRequest, "<this>");
        if (apiRequest instanceof BatchApiRequest) {
            String id = ((BatchApiRequest) apiRequest).getId();
            if (id != null) {
                return "batch.executeV2-" + id;
            }
            return "batch.executeV2";
        }
        return extractShortLogTag(apiRequest);
    }

    public static final String extractShortLogTag(ApiRequest apiRequest) {
        Intrinsics.checkNotNullParameter(apiRequest, "<this>");
        Uri uri = apiRequest.getUri();
        if (Intrinsics.areEqual(uri.getScheme(), "ok") && Intrinsics.areEqual(uri.getAuthority(), "api")) {
            return ApiUris.parseMethod(uri);
        }
        String path = uri.getPath();
        return path == null ? "" : path;
    }
}
