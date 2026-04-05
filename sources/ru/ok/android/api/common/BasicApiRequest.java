package ru.ok.android.api.common;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonParsers;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: BasicApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BasicApiRequest implements ApiExecutableRequest {
    public static final Companion Companion = new Companion(null);
    private final JsonParser okParser;
    private final ApiParamList params;
    private final int priority;
    private final ApiScope scope;
    private final Uri uri;

    public /* synthetic */ BasicApiRequest(Uri uri, ApiScope apiScope, int i, ApiParamList apiParamList, JsonParser jsonParser, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, apiScope, i, apiParamList, jsonParser);
    }

    public static final Builder methodBuilder(String str) {
        return Companion.methodBuilder(str);
    }

    private BasicApiRequest(Uri uri, ApiScope apiScope, int i, ApiParamList apiParamList, JsonParser jsonParser) {
        this.uri = uri;
        this.scope = apiScope;
        this.priority = i;
        this.params = apiParamList;
        this.okParser = jsonParser;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return this.uri;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return this.scope;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public int getPriority() {
        return this.priority;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return this.okParser;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldPost() {
        return this.params.shouldPost$odnoklassniki_android_api_release();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean willWriteParams() {
        return this.params.willWrite$odnoklassniki_android_api_release();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.params.write$odnoklassniki_android_api_release(writer);
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean willWriteSupplyParams() {
        return this.params.willWriteSupplied$odnoklassniki_android_api_release();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeSupplyParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.params.writeSupplied$odnoklassniki_android_api_release(writer);
    }

    /* JADX INFO: compiled from: BasicApiRequest.kt */
    public static final class Builder {
        private final ApiParamList params;
        private int priority;
        private ApiScope scope;
        private final Uri uri;

        public Builder(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.scope = ApiScope.SESSION;
            this.priority = 16;
            this.params = new ApiParamList();
        }

        public final Builder scope(ApiScope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.scope = scope;
            return this;
        }

        public final Builder param(ApiParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.params.add(param);
            return this;
        }

        public final Builder param(String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            return param(new StringApiParam(name, str));
        }

        public final Builder param(String name, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            return param(new BooleanApiParam(name, z));
        }

        public final Builder param(String name, int i) {
            Intrinsics.checkNotNullParameter(name, "name");
            return param(new IntegralApiParam(name, i));
        }

        public final Builder param(String name, long j) {
            Intrinsics.checkNotNullParameter(name, "name");
            return param(new IntegralApiParam(name, j));
        }

        public final Builder param(String name, BoxedApiValue box) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(box, "box");
            return param(box.intoParam(name));
        }

        public final BasicApiRequest build() {
            JsonParser jsonParserVoidParser = JsonParsers.voidParser();
            Intrinsics.checkNotNullExpressionValue(jsonParserVoidParser, "voidParser()");
            return build(jsonParserVoidParser);
        }

        public final BasicApiRequest build(JsonParser parser) {
            Intrinsics.checkNotNullParameter(parser, "parser");
            return new BasicApiRequest(this.uri, this.scope, this.priority, this.params, parser, null);
        }
    }

    /* JADX INFO: compiled from: BasicApiRequest.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Builder methodBuilder(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            return requestBuilder(ApiUris.methodUri(method));
        }

        public final Builder requestBuilder(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new Builder(uri);
        }
    }
}
