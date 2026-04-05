package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: BooleanApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BooleanApiParam extends ApiParam {
    private final boolean value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BooleanApiParam(String name, boolean z) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.value = z;
    }

    @Override // ru.ok.android.api.core.ApiParam
    public void write(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.name(getName());
        writer.value(this.value);
    }

    public String toString() {
        return getName() + " = " + this.value;
    }
}
