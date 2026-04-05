package ru.ok.android.api.common;

import java.util.ArrayList;
import java.util.Comparator;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: ApiParamList.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiParamList {
    private boolean shouldPost;
    private boolean willWrite;
    private boolean willWriteSupplied;
    private final ArrayList params = new ArrayList();
    private boolean canRepeat = true;

    public final ApiParamList add(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        return add(new StringApiParam(name, str));
    }

    public final ApiParamList add(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        return add(new BooleanApiParam(name, z));
    }

    public final ApiParamList add(ApiParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.params.add(param);
        this.canRepeat &= param.canRepeat();
        this.shouldPost |= param.shouldPost();
        this.willWrite |= !param.isSupplied();
        this.willWriteSupplied = param.isSupplied() | this.willWriteSupplied;
        return this;
    }

    public final boolean shouldPost$odnoklassniki_android_api_release() {
        return this.shouldPost;
    }

    public final boolean willWrite$odnoklassniki_android_api_release() {
        return this.willWrite;
    }

    public final void write$odnoklassniki_android_api_release(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.willWrite) {
            ArrayList<ApiParam> arrayList = this.params;
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new Comparator() { // from class: ru.ok.android.api.common.ApiParamList$write$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ComparisonsKt.compareValues(((ApiParam) obj).getName(), ((ApiParam) obj2).getName());
                    }
                });
            }
            for (ApiParam apiParam : arrayList) {
                if (!apiParam.isSupplied()) {
                    apiParam.write(writer);
                }
            }
        }
    }

    public final boolean willWriteSupplied$odnoklassniki_android_api_release() {
        return this.willWriteSupplied;
    }

    public final void writeSupplied$odnoklassniki_android_api_release(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.willWriteSupplied) {
            for (ApiParam apiParam : this.params) {
                if (apiParam.isSupplied()) {
                    apiParam.write(writer);
                }
            }
        }
    }
}
