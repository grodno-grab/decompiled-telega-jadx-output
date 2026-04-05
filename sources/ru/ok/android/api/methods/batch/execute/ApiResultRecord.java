package ru.ok.android.api.methods.batch.execute;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiInvocationException;

/* JADX INFO: compiled from: ApiResultRecord.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiResultRecord {
    public static final Companion Companion = new Companion(null);
    public final Object handle;
    public final String method;
    public final ApiExecutableRequest request;
    private final Object result;

    public /* synthetic */ ApiResultRecord(ApiRequestRecord apiRequestRecord, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiRequestRecord, obj);
    }

    private ApiResultRecord(ApiRequestRecord apiRequestRecord, Object obj) {
        this.result = obj;
        this.handle = apiRequestRecord.handle;
        this.request = apiRequestRecord.request;
        this.method = apiRequestRecord.method;
    }

    public final Object getOrNull() {
        Object obj = this.result;
        if (obj instanceof Fail) {
            return null;
        }
        return obj;
    }

    public final ApiConfig extractApiConfig(ApiConfig prevApiConfig) {
        Intrinsics.checkNotNullParameter(prevApiConfig, "prevApiConfig");
        Object obj = this.result;
        return obj instanceof Fail ? prevApiConfig : this.request.getConfigExtractor().extractApiConfig(prevApiConfig, obj);
    }

    /* JADX INFO: compiled from: ApiResultRecord.kt */
    private static final class Fail {
        public final ApiInvocationException error;

        public Fail(ApiInvocationException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }
    }

    /* JADX INFO: compiled from: ApiResultRecord.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ApiResultRecord ok(ApiRequestRecord requestRecord, Object obj) {
            Intrinsics.checkNotNullParameter(requestRecord, "requestRecord");
            return new ApiResultRecord(requestRecord, obj, null);
        }

        public final ApiResultRecord fail(ApiRequestRecord requestRecord, ApiInvocationException error) {
            Intrinsics.checkNotNullParameter(requestRecord, "requestRecord");
            Intrinsics.checkNotNullParameter(error, "error");
            return new ApiResultRecord(requestRecord, new Fail(error), null);
        }
    }
}
