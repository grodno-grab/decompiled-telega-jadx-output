package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: AutoApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AutoApiParam {
    private final String name;

    public boolean isSuitable(String authority) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        return true;
    }

    public abstract void write(JsonWriter jsonWriter);

    public AutoApiParam(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public final String getName() {
        return this.name;
    }
}
