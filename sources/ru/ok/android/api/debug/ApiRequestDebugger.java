package ru.ok.android.api.debug;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiException;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.JsonReaderJackson;

/* JADX INFO: compiled from: ApiRequestDebugger.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiRequestDebugger {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final ApiRequestDebugger NO_OP = new ApiRequestDebugger() { // from class: ru.ok.android.api.debug.ApiRequestDebugger$Companion$NO_OP$1
    };
    public static final ApiRequestDebugger BUFFER = new ApiRequestDebugger() { // from class: ru.ok.android.api.debug.ApiRequestDebugger$Companion$BUFFER$1
        @Override // ru.ok.android.api.debug.ApiRequestDebugger
        public JsonReader debugApiResponseFail(ApiClientEngine engine, ApiRequest request, JsonReader reader) {
            Intrinsics.checkNotNullParameter(engine, "engine");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(reader, "reader");
            return debugApiResponseOk(engine, request, reader);
        }

        @Override // ru.ok.android.api.debug.ApiRequestDebugger
        public JsonReader debugApiResponseOk(ApiClientEngine engine, ApiRequest request, JsonReader reader) {
            Intrinsics.checkNotNullParameter(engine, "engine");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(reader, "reader");
            String strJsonValue = reader.jsonValue();
            Intrinsics.checkNotNullExpressionValue(strJsonValue, "reader.jsonValue()");
            JsonReader jsonReaderCreate = JsonReaderJackson.create(strJsonValue);
            Intrinsics.checkNotNullExpressionValue(jsonReaderCreate, "create(json)");
            return jsonReaderCreate;
        }
    };

    default void debugApiException(ApiClientEngine engine, ApiRequest request, ApiException exception) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    default void debugApiRequest(ApiClientEngine engine, ApiRequest request, ApiConfig config) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    default JsonReader debugApiResponseFail(ApiClientEngine engine, ApiRequest request, JsonReader reader) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        return reader;
    }

    default JsonReader debugApiResponseOk(ApiClientEngine engine, ApiRequest request, JsonReader reader) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        return reader;
    }

    default void debugIoException(ApiClientEngine engine, ApiRequest request, IOException exception) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    /* JADX INFO: compiled from: ApiRequestDebugger.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
