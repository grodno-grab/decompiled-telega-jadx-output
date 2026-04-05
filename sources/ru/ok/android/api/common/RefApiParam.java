package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: RefApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RefApiParam extends ApiParam {
    private final Object value;

    protected abstract boolean shouldSkip();

    protected abstract void writeValue(JsonWriter jsonWriter);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefApiParam(String name, Object obj) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.value = obj;
    }

    protected final Object getValue() {
        return this.value;
    }

    @Override // ru.ok.android.api.core.ApiParam
    public final void write(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (shouldSkip()) {
            writer.comment("skipped param %s", this);
        } else {
            writer.name(getName());
            writeValue(writer);
        }
    }

    public String toString() {
        return getName() + " = " + this.value;
    }
}
