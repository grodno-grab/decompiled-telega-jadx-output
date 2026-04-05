package ru.ok.android.api.json;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractJsonReaderContext implements JsonReader {
    private final JsonReaderContext context;

    protected AbstractJsonReaderContext(JsonReaderContext jsonReaderContext) {
        this.context = jsonReaderContext;
    }
}
