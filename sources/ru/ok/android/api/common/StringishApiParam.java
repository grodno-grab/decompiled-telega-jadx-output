package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: StringishApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class StringishApiParam extends RefApiParam {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringishApiParam(String name, String str) {
        super(name, str);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // ru.ok.android.api.common.RefApiParam
    protected boolean shouldSkip() {
        return getValue() == null || ((CharSequence) getValue()).length() == 0;
    }

    @Override // ru.ok.android.api.common.RefApiParam
    protected void writeValue(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.nullableValue((String) getValue());
    }
}
