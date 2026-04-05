package ru.ok.android.onelog;

import android.net.Uri;
import ru.ok.android.api.common.BoxedApiValue;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonParsers;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: loaded from: classes5.dex */
final class OneLogApiRequest implements ApiExecutableRequest {
    private static final Uri URI = ApiUris.methodUri("log.externalLog");
    private final String application;
    private final String collector;
    private final BoxedApiValue items;
    private final String platform;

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

    public OneLogApiRequest(String str, String str2, String str3, BoxedApiValue boxedApiValue) {
        this.collector = str;
        this.application = str2;
        this.platform = str3;
        this.items = boxedApiValue;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return URI;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return ApiScope.OPT_SESSION;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter jsonWriter) {
        jsonWriter.name("collector");
        jsonWriter.value(this.collector);
        jsonWriter.name("data");
        jsonWriter.beginObject();
        jsonWriter.name("application");
        jsonWriter.value(this.application);
        jsonWriter.name("platform");
        jsonWriter.value(this.platform);
        jsonWriter.name("items");
        this.items.write(jsonWriter);
        jsonWriter.endObject();
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return JsonParsers.voidParser();
    }
}
