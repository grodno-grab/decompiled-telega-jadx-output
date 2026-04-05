package ru.ok.android.api.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: ApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApiParam {
    public static final Companion Companion = new Companion(null);
    private final String name;

    public boolean canRepeat() {
        return true;
    }

    public boolean isSupplied() {
        return false;
    }

    public boolean shouldPost() {
        return false;
    }

    public abstract void write(JsonWriter jsonWriter);

    public ApiParam(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: compiled from: ApiParam.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
