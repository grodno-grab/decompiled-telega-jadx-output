package ru.dahl.messenger.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InstantTypeAdapter extends TypeAdapter {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, Instant instant) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        if (instant == null) {
            out.nullValue();
        } else {
            out.value(instant.toString());
        }
    }

    @Override // com.google.gson.TypeAdapter
    public Instant read(JsonReader in) throws IOException {
        Intrinsics.checkNotNullParameter(in, "in");
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        return Instant.parse(in.nextString());
    }
}
