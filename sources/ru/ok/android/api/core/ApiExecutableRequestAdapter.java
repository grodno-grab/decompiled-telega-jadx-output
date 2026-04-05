package ru.ok.android.api.core;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: ApiExecutableRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
final class ApiExecutableRequestAdapter implements ApiExecutableRequest {
    private final ApiRequest delegate;
    private final JsonParser failParser;
    private final JsonParser okParser;

    public ApiExecutableRequestAdapter(ApiRequest delegate, JsonParser okParser, JsonParser failParser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(okParser, "okParser");
        Intrinsics.checkNotNullParameter(failParser, "failParser");
        this.delegate = delegate;
        this.okParser = okParser;
        this.failParser = failParser;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return this.okParser;
    }

    public /* synthetic */ ApiExecutableRequestAdapter(ApiRequest apiRequest, JsonParser jsonParser, JsonParser jsonParser2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiRequest, jsonParser, (i & 4) != 0 ? ApiInvocationExceptionParser.INSTANCE : jsonParser2);
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getFailParser() {
        return this.failParser;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return this.delegate.getUri();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return this.delegate.getScope();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public int getPriority() {
        return this.delegate.getPriority();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldPost() {
        return this.delegate.shouldPost();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldGzip() {
        return this.delegate.shouldGzip();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean willWriteParams() {
        return this.delegate.willWriteParams();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.delegate.writeParams(writer);
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean willWriteSupplyParams() {
        return this.delegate.willWriteSupplyParams();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeSupplyParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.delegate.writeSupplyParams(writer);
    }
}
