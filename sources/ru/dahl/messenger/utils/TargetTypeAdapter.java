package ru.dahl.messenger.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.entity.TargetType;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TargetTypeAdapter extends TypeAdapter {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, TargetType targetType) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        if (targetType == null) {
            out.nullValue();
        } else {
            out.value(targetType.getValue());
        }
    }

    @Override // com.google.gson.TypeAdapter
    public TargetType read(JsonReader in) throws IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        String strNextString = in.nextString();
        for (TargetType targetType : TargetType.getEntries()) {
            if (Intrinsics.areEqual(targetType.getValue(), strNextString)) {
                return targetType;
            }
        }
        return null;
    }
}
