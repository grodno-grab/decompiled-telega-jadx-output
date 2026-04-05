package ru.dahl.messenger.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.entity.ViewMode;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewModeTypeAdapter extends TypeAdapter {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, ViewMode value) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(value, "value");
        out.value(value.getValue());
    }

    @Override // com.google.gson.TypeAdapter
    public ViewMode read(JsonReader in) throws IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return ViewMode.DEFAULT;
        }
        String strNextString = in.nextString();
        for (ViewMode viewMode : ViewMode.getEntries()) {
            if (Intrinsics.areEqual(viewMode.getValue(), strNextString)) {
                return viewMode;
            }
        }
        return ViewMode.DEFAULT;
    }
}
