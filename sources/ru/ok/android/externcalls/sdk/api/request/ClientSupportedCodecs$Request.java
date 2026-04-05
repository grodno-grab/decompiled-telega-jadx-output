package ru.ok.android.externcalls.sdk.api.request;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.json.org.OrgJsonReaders;
import ru.ok.android.api.json.org.OrgJsonWriters;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.OkApiInterruptedIOHandler;

/* JADX INFO: compiled from: ClientSupportedCodecs.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ClientSupportedCodecs$Request implements ApiRequestLoggable, OkApiInterruptedIOHandler, ApiExecutableRequest {
    private final JSONObject json;

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return new JsonParser() { // from class: ru.ok.android.externcalls.sdk.api.request.ClientSupportedCodecs$Request$$ExternalSyntheticLambda0
            @Override // ru.ok.android.api.json.JsonParser
            public final Object parse(JsonReader jsonReader) {
                return ClientSupportedCodecs$Request._get_okParser_$lambda$0(jsonReader);
            }
        };
    }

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

    public ClientSupportedCodecs$Request(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return ApiUris.methodUri("vchat.clientSupportedCodecs");
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return ApiScope.OPT_SESSION;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.name("data");
        OrgJsonWriters.orgJsonValue(writer, this.json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClientSupportedCodecs$Response _get_okParser_$lambda$0(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        JSONObject jSONObjectOrgJsonObjectValue = OrgJsonReaders.orgJsonObjectValue(reader);
        Intrinsics.checkNotNullExpressionValue(jSONObjectOrgJsonObjectValue, "orgJsonObjectValue(...)");
        return new ClientSupportedCodecs$Response(jSONObjectOrgJsonObjectValue.optBoolean(Tracker.CallsAnalyticsConstants.STATUS_SUCCESS, false));
    }

    @Override // ru.ok.android.sdk.api.OkApiInterruptedIOHandler
    public Object handleInterruptedIO() {
        return new ClientSupportedCodecs$Response(false);
    }
}
