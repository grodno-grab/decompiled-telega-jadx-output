package ru.ok.android.externcalls.analytics.internal.api;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BoxedApiValue;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;

/* JADX INFO: compiled from: CallNativeAnalyticsApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallNativeAnalyticsApiRequest extends CallAnalyticsApiRequest {
    private final String appVersion;
    private final String platform;
    private final String sdkType;
    private final String sdkVersion;
    private final int version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallNativeAnalyticsApiRequest(String apiMethod, String platform, String appVersion, String str, String str2, int i, BoxedApiValue items, CallAnalyticsLogger logger) {
        super(apiMethod, items, logger);
        Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.platform = platform;
        this.appVersion = appVersion;
        this.sdkType = str;
        this.sdkVersion = str2;
        this.version = i;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.name("data");
        writer.beginObject();
        try {
            writeString(writer, "platform", this.platform, true);
            CallAnalyticsApiRequest.writeString$default(this, writer, "app_version", this.appVersion, false, 8, null);
            CallAnalyticsApiRequest.writeString$default(this, writer, "sdk_type", this.sdkType, false, 8, null);
            CallAnalyticsApiRequest.writeString$default(this, writer, "sdk_version", this.sdkVersion, false, 8, null);
            writer.name("version");
            writer.value(this.version);
            writer.name("items");
            getItems().write(writer);
        } finally {
            writer.endObject();
        }
    }
}
