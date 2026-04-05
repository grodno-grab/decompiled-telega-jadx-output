package ru.ok.android.api.core;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;

/* JADX INFO: compiled from: ApiRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiRequest {
    default int getPriority() {
        return 16;
    }

    ApiScope getScope();

    Uri getUri();

    default boolean shouldGzip() {
        return false;
    }

    default boolean shouldPost() {
        return false;
    }

    default boolean willWriteParams() {
        return true;
    }

    default boolean willWriteSupplyParams() {
        return false;
    }

    void writeParams(JsonWriter jsonWriter);

    default void writeSupplyParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
    }
}
