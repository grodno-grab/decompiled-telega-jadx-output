package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.session.ApiConfigExtractor;

/* JADX INFO: compiled from: ApiExecutableRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiExecutableRequest extends ApiRequest {
    public static final Companion Companion = Companion.$$INSTANCE;

    static ApiExecutableRequest from(ApiRequest apiRequest, JsonParser jsonParser) {
        return Companion.from(apiRequest, jsonParser);
    }

    JsonParser getOkParser();

    default JsonParser getFailParser() {
        return ApiInvocationExceptionParser.INSTANCE;
    }

    default ApiScopeAfter getScopeAfter() {
        return ApiScopeAfter.SAME;
    }

    default ApiConfigExtractor getConfigExtractor() {
        return ApiConfigExtractor.NO_OP;
    }

    /* JADX INFO: compiled from: ApiExecutableRequest.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final ApiExecutableRequest from(ApiRequest delegate, JsonParser okParser) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(okParser, "okParser");
            return new ApiExecutableRequestAdapter(delegate, okParser, null, 4, null);
        }
    }
}
