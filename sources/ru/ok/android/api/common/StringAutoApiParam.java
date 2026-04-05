package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.AutoApiParam;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: StringAutoApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StringAutoApiParam extends AutoApiParam {
    private final String value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringAutoApiParam(String name, String str) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // ru.ok.android.api.core.AutoApiParam
    public void write(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        String str = this.value;
        if (str == null || str.length() == 0) {
            return;
        }
        writer.name(getName());
        writer.value(this.value);
    }
}
