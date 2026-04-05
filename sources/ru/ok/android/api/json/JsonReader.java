package ru.ok.android.api.json;

import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public interface JsonReader extends JsonReaderContext, Closeable {
    void beginArray();

    void beginObject();

    boolean booleanValue();

    void close();

    void endArray();

    void endObject();

    boolean hasNext();

    int intValue();

    String jsonValue();

    long longValue();

    String name();

    String nullableStringValue();

    int peek();

    void skipValue();

    String stringValue();

    default JsonReader createChildReader() {
        return new ChildJsonReader(this);
    }
}
