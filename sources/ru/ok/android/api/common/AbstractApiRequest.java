package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: AbstractApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractApiRequest implements ApiRequest {
    private volatile ApiParamList cachedParams;

    protected abstract void populateParams(ApiParamList apiParamList);

    private final synchronized ApiParamList getParams() {
        ApiParamList apiParamList = this.cachedParams;
        if (apiParamList != null) {
            return apiParamList;
        }
        ApiParamList apiParamList2 = new ApiParamList();
        populateParams(apiParamList2);
        this.cachedParams = apiParamList2;
        return apiParamList2;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public boolean shouldPost() {
        return getParams().shouldPost$odnoklassniki_android_api_release();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public final boolean willWriteParams() {
        return getParams().willWrite$odnoklassniki_android_api_release();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public final void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        getParams().write$odnoklassniki_android_api_release(writer);
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public final boolean willWriteSupplyParams() {
        return getParams().willWriteSupplied$odnoklassniki_android_api_release();
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public final void writeSupplyParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        getParams().writeSupplied$odnoklassniki_android_api_release(writer);
    }
}
