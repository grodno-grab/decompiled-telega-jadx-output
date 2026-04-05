package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: StringishApiValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class StringishApiValue extends RefApiValue {
    public StringishApiValue(String str) {
        super(str);
    }

    @Override // ru.ok.android.api.common.BoxedApiValue
    public boolean shouldSkipParam() {
        return getValue() == null || ((CharSequence) getValue()).length() == 0;
    }

    @Override // ru.ok.android.api.common.BoxedApiValue
    public void write(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.nullableValue((String) getValue());
    }
}
