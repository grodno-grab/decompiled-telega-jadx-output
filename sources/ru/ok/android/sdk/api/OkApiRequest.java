package ru.ok.android.sdk.api;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiExecutableRequest;

/* JADX INFO: compiled from: OkApiInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class OkApiRequest {
    private final ApiConfig config;
    private final ApiExecutableRequest request;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OkApiRequest)) {
            return false;
        }
        OkApiRequest okApiRequest = (OkApiRequest) obj;
        return Intrinsics.areEqual(this.request, okApiRequest.request) && Intrinsics.areEqual(this.config, okApiRequest.config);
    }

    public int hashCode() {
        return (this.request.hashCode() * 31) + this.config.hashCode();
    }

    public String toString() {
        return "OkApiRequest(request=" + this.request + ", config=" + this.config + ")";
    }

    public OkApiRequest(ApiExecutableRequest request, ApiConfig config) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(config, "config");
        this.request = request;
        this.config = config;
    }

    public final ApiExecutableRequest getRequest() {
        return this.request;
    }

    public final ApiConfig getConfig() {
        return this.config;
    }
}
