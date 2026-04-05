package ru.ok.android.api.json;

/* JADX INFO: loaded from: classes5.dex */
final class ChildJsonReader extends AbstractJsonReaderContext {
    private final JsonReader delegate;

    ChildJsonReader(JsonReader jsonReader) {
        super(new SimpleJsonReaderContext(jsonReader));
        this.delegate = jsonReader;
    }

    @Override // ru.ok.android.api.json.JsonReader
    public boolean hasNext() {
        return this.delegate.hasNext();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public int peek() {
        return this.delegate.peek();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public void beginArray() {
        this.delegate.beginArray();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public void endArray() {
        this.delegate.endArray();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public void beginObject() {
        this.delegate.beginObject();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public void endObject() {
        this.delegate.endObject();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public String name() {
        return this.delegate.name();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public String stringValue() {
        return this.delegate.stringValue();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public String nullableStringValue() {
        return this.delegate.nullableStringValue();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public boolean booleanValue() {
        return this.delegate.booleanValue();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public int intValue() {
        return this.delegate.intValue();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public long longValue() {
        return this.delegate.longValue();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public void skipValue() {
        this.delegate.skipValue();
    }

    @Override // ru.ok.android.api.json.JsonReader
    public String jsonValue() {
        return this.delegate.jsonValue();
    }

    @Override // ru.ok.android.api.json.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }
}
