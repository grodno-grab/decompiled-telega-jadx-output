package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: BoxedApiName.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BoxedApiName {
    private final String canonicalName;

    public final boolean canRepeat() {
        return true;
    }

    public boolean shouldPost() {
        return false;
    }

    public BoxedApiName(String canonicalName) {
        Intrinsics.checkNotNullParameter(canonicalName, "canonicalName");
        this.canonicalName = canonicalName;
    }

    public final String getCanonicalName$odnoklassniki_android_api_release() {
        return this.canonicalName;
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof BoxedApiName) && Intrinsics.areEqual(this.canonicalName, ((BoxedApiName) obj).canonicalName));
    }

    public int hashCode() {
        return this.canonicalName.hashCode();
    }

    public String toString() {
        return this.canonicalName;
    }

    public final void write(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.name(this.canonicalName);
    }
}
