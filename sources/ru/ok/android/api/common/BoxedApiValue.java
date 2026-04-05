package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: BoxedApiValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BoxedApiValue {
    public boolean canRepeat() {
        return true;
    }

    public boolean isSupplied() {
        return false;
    }

    public boolean shouldPost() {
        return false;
    }

    public boolean shouldSkipParam() {
        return false;
    }

    public abstract void write(JsonWriter jsonWriter);

    public ApiParam intoParam(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return intoParam(new StringApiName(name));
    }

    public final ApiParam intoParam(BoxedApiName nameBox) {
        Intrinsics.checkNotNullParameter(nameBox, "nameBox");
        return new BoxedApiParam(nameBox, this);
    }
}
