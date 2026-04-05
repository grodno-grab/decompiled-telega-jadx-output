package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: IntegralApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class IntegralApiParam extends ApiParam {
    private final long value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegralApiParam(String name, long j) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.value = j;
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
