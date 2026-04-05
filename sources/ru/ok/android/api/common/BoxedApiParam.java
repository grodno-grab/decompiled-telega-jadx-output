package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: BoxedApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BoxedApiParam extends ApiParam {
    private final BoxedApiName nameBox;
    private final BoxedApiValue valueBox;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxedApiParam(BoxedApiName nameBox, BoxedApiValue valueBox) {
        super(nameBox.getCanonicalName$odnoklassniki_android_api_release());
        Intrinsics.checkNotNullParameter(nameBox, "nameBox");
        Intrinsics.checkNotNullParameter(valueBox, "valueBox");
        this.nameBox = nameBox;
        this.valueBox = valueBox;
    }

    @Override // ru.ok.android.api.core.ApiParam
    public boolean isSupplied() {
        return this.valueBox.isSupplied();
    }

    @Override // ru.ok.android.api.core.ApiParam
    public void write(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.valueBox.shouldSkipParam()) {
            writer.comment("skipped param %s", this);
        } else {
            this.nameBox.write(writer);
            this.valueBox.write(writer);
        }
    }

    @Override // ru.ok.android.api.core.ApiParam
    public boolean canRepeat() {
        return this.nameBox.canRepeat() && this.valueBox.canRepeat();
    }

    @Override // ru.ok.android.api.core.ApiParam
    public boolean shouldPost() {
        return this.nameBox.shouldPost() || this.valueBox.shouldPost();
    }

    public String toString() {
        return getName() + " = " + this.valueBox;
    }
}
