package ru.dahl.messenger.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.entity.Position;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PositionTypeAdapter extends TypeAdapter {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, Position.Type type) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        if (type == null) {
            out.nullValue();
        } else {
            out.value(type.getValue());
        }
    }

    @Override // com.google.gson.TypeAdapter
    public Position.Type read(JsonReader in) throws IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        String strNextString = in.nextString();
        for (Position.Type type : Position.Type.getEntries()) {
            if (Intrinsics.areEqual(type.getValue(), strNextString)) {
                return type;
            }
        }
        return null;
    }
}
