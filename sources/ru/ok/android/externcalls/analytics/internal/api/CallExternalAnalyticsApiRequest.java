package ru.ok.android.externcalls.analytics.internal.api;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BoxedApiValue;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;

/* JADX INFO: compiled from: CallExternalAnalyticsApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallExternalAnalyticsApiRequest extends CallAnalyticsApiRequest {
    private final String application;
    private final String collector;
    private final String platform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallExternalAnalyticsApiRequest(String apiMethod, String str, String str2, String str3, BoxedApiValue items, CallAnalyticsLogger logger) {
        super(apiMethod, items, logger);
        Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.application = str;
        this.collector = str2;
        this.platform = str3;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        CallAnalyticsApiRequest.writeString$default(this, writer, "collector", this.collector, false, 8, null);
        writer.name("data");
        writer.beginObject();
        try {
            CallAnalyticsApiRequest.writeString$default(this, writer, "application", this.application, false, 8, null);
            writeString(writer, "platform", this.platform, true);
            writer.name("items");
            getItems().write(writer);
        } finally {
            writer.endObject();
        }
    }
}
