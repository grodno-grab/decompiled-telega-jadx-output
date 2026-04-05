package ru.dahl.messenger.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.entity.PromoButton;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ButtonTypeAdapter extends TypeAdapter {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, PromoButton.Type type) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        if (type == null) {
            out.nullValue();
        } else {
            out.value(type.getValue());
        }
    }

    @Override // com.google.gson.TypeAdapter
    public PromoButton.Type read(JsonReader in) throws IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return PromoButton.Type.NONE;
        }
        String strNextString = in.nextString();
        for (PromoButton.Type type : PromoButton.Type.getEntries()) {
            if (Intrinsics.areEqual(type.getValue(), strNextString)) {
                return type;
            }
        }
        return PromoButton.Type.NONE;
    }
}
