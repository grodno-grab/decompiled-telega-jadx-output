package ru.ok.android.externcalls.analytics.internal.api;

import android.net.Uri;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BoxedApiValue;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;

/* JADX INFO: compiled from: CallAnalyticsApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CallAnalyticsApiRequest implements ApiExecutableRequest {
    public static final Companion Companion = new Companion(null);
    private final String apiMethod;
    private final BoxedApiValue items;
    private final CallAnalyticsLogger logger;

    @Override // ru.ok.android.api.core.ApiRequest
    public int getPriority() {
        return 2;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldGzip() {
        return true;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldPost() {
        return true;
    }

    public CallAnalyticsApiRequest(String apiMethod, BoxedApiValue items, CallAnalyticsLogger logger) {
        Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.apiMethod = apiMethod;
        this.items = items;
        this.logger = logger;
    }

    protected final BoxedApiValue getItems() {
        return this.items;
    }

    protected final CallAnalyticsLogger getLogger() {
        return this.logger;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return ApiUris.methodUri(this.apiMethod);
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return ApiScope.OPT_SESSION;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return new JsonParser() { // from class: ru.ok.android.externcalls.analytics.internal.api.CallAnalyticsApiRequest$okParser$1
            @Override // ru.ok.android.api.json.JsonParser
            public final Void parse(JsonReader jsonReader) {
                try {
                    Intrinsics.checkNotNull(jsonReader);
                } catch (IOException e) {
                    this.this$0.getLogger().e("CallAnalyticsApiRequest", "Can't parse response", e);
                }
                if (jsonReader.peek() == 0) {
                    this.this$0.getLogger().d("CallAnalyticsApiRequest", "Got empty response");
                    return null;
                }
                this.this$0.getLogger().d("CallAnalyticsApiRequest", "Got response: " + jsonReader.stringValue());
                return null;
            }
        };
    }

    public static /* synthetic */ void writeString$default(CallAnalyticsApiRequest callAnalyticsApiRequest, JsonWriter jsonWriter, String str, String str2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: writeString");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        callAnalyticsApiRequest.writeString(jsonWriter, str, str2, z);
    }

    protected final void writeString(JsonWriter writer, String name, String str, boolean z) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(name, "name");
        if (str != null) {
            if (z && str.length() == 0) {
                return;
            }
            writer.name(name);
            writer.value(str);
        }
    }

    /* JADX INFO: compiled from: CallAnalyticsApiRequest.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
