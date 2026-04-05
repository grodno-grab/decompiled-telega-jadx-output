package ru.ok.android.api.methods.batch.execute;

import android.net.Uri;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.debug.ApiDebug;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.session.ApiConfigExtractor;

/* JADX INFO: compiled from: BatchApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BatchApiRequest implements ApiExecutableRequest {
    public static final Companion Companion = new Companion(null);
    private static final Uri URI = ApiUris.methodUri("batch.executeV2");
    private final int explicitPriority;
    private final String id;
    private final JsonParser okParser;
    private final ApiRequestRecord[] records;

    public /* synthetic */ BatchApiRequest(String str, ApiRequestRecord[] apiRequestRecordArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, apiRequestRecordArr, i);
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldPost() {
        return true;
    }

    private BatchApiRequest(String str, ApiRequestRecord[] apiRequestRecordArr, int i) {
        this.id = str;
        this.records = apiRequestRecordArr;
        this.explicitPriority = i;
        this.okParser = new BatchApiParser(apiRequestRecordArr);
    }

    public final String getId() {
        return this.id;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return URI;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        ApiRequestRecord[] apiRequestRecordArr = this.records;
        int length = apiRequestRecordArr.length;
        if (length == 0) {
            return ApiScope.NONE;
        }
        if (length == 1) {
            return apiRequestRecordArr[0].request.getScope();
        }
        ApiScope apiScopeRequireAtLeast = ApiScope.NONE;
        for (ApiRequestRecord apiRequestRecord : apiRequestRecordArr) {
            apiScopeRequireAtLeast = apiScopeRequireAtLeast.requireAtLeast(apiRequestRecord.request.getScope());
            if (apiRequestRecord.request.getScopeAfter() != ApiScopeAfter.SAME) {
                break;
            }
        }
        return apiScopeRequireAtLeast;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public ApiScopeAfter getScopeAfter() {
        ApiRequestRecord[] apiRequestRecordArr = this.records;
        int length = apiRequestRecordArr.length;
        if (length == 0) {
            return ApiScopeAfter.SAME;
        }
        if (length == 1) {
            return apiRequestRecordArr[0].request.getScopeAfter();
        }
        for (int i = length - 1; -1 < i; i--) {
            ApiScopeAfter scopeAfter = this.records[i].request.getScopeAfter();
            if (scopeAfter != ApiScopeAfter.SAME) {
                return scopeAfter;
            }
        }
        return ApiScopeAfter.SAME;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public int getPriority() {
        int i = this.explicitPriority;
        int iCoerceAtLeast = 1;
        if (1 <= i && i < 257) {
            return i;
        }
        for (ApiRequestRecord apiRequestRecord : this.records) {
            iCoerceAtLeast = RangesKt.coerceAtLeast(iCoerceAtLeast, apiRequestRecord.request.getPriority());
        }
        return iCoerceAtLeast;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public ApiConfigExtractor getConfigExtractor() {
        return BatchApiConfigExtractor.INSTANCE;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return this.okParser;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldGzip() {
        for (ApiRequestRecord apiRequestRecord : this.records) {
            if (apiRequestRecord.request.shouldGzip()) {
                return true;
            }
        }
        return false;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        boolean zIsDebug = ApiDebug.isDebug(writer);
        if (this.id != null) {
            writer.name("id");
            writer.value(this.id);
        }
        writer.name("methods");
        writer.beginArray();
        for (ApiRequestRecord apiRequestRecord : this.records) {
            ApiExecutableRequest apiExecutableRequest = apiRequestRecord.request;
            writer.beginObject();
            if (zIsDebug) {
                writer.comment("request %s", apiExecutableRequest);
                writer.comment("method = %s", apiRequestRecord.method);
                ApiScopeAfter scopeAfter = apiExecutableRequest.getScopeAfter();
                if (scopeAfter != ApiScopeAfter.SAME) {
                    writer.comment("scope = %s -> %s", getScope(), scopeAfter);
                }
            }
            writer.name(apiRequestRecord.method);
            writer.beginObject();
            if (apiExecutableRequest.willWriteParams()) {
                writer.name("params");
                writer.beginObject();
                apiExecutableRequest.writeParams(writer);
                writer.endObject();
            } else {
                writer.comment("no params provided");
            }
            if (apiExecutableRequest.willWriteSupplyParams()) {
                writer.name("supplyParams");
                writer.beginObject();
                apiExecutableRequest.writeSupplyParams(writer);
                writer.endObject();
            }
            if (apiRequestRecord.skipOnError) {
                writer.name("onError");
                writer.value("SKIP");
            }
            if (apiRequestRecord.condition != null) {
                writer.name("condition");
                writer.value(apiRequestRecord.condition);
            }
            writer.endObject();
            writer.endObject();
        }
        writer.endArray();
    }

    /* JADX INFO: compiled from: BatchApiRequest.kt */
    public static final class Builder {
        private int explicitPriority;
        private String id;
        private final ArrayList records;

        public Builder(String str, ArrayList records, int i) {
            Intrinsics.checkNotNullParameter(records, "records");
            this.id = str;
            this.records = records;
            this.explicitPriority = i;
        }

        public /* synthetic */ Builder(String str, ArrayList arrayList, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? new ArrayList() : arrayList, (i2 & 4) != 0 ? 0 : i);
        }

        public final Builder add(ApiExecutableRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return add(request, request, false, null);
        }

        private final Builder add(ApiRequest apiRequest, ApiExecutableRequest apiExecutableRequest, boolean z, String str) {
            this.records.add(new ApiRequestRecord(apiRequest, apiExecutableRequest, z, str));
            return this;
        }

        public final BatchApiRequest build() {
            return new BatchApiRequest(this.id, (ApiRequestRecord[]) this.records.toArray(new ApiRequestRecord[0]), this.explicitPriority, null);
        }
    }

    /* JADX INFO: compiled from: BatchApiRequest.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Builder batchBuilder() {
            return new Builder(null, null, 0, 7, null);
        }
    }
}
