package ru.ok.android.api.debug;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: DebugApiWriter.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApiDebug {
    public static final boolean isDebug(JsonWriter jsonWriter) {
        Intrinsics.checkNotNullParameter(jsonWriter, "<this>");
        return false;
    }

    public static final void omitValue(JsonWriter jsonWriter) {
        Intrinsics.checkNotNullParameter(jsonWriter, "<this>");
        throw new UnsupportedOperationException("Cannot omitValue");
    }
}
