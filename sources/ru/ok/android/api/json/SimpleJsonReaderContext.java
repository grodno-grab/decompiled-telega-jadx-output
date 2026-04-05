package ru.ok.android.api.json;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class SimpleJsonReaderContext implements JsonReaderContext {
    private final JsonReaderContext parent;
    private final HashMap refs;

    public SimpleJsonReaderContext() {
        this(null);
    }

    public SimpleJsonReaderContext(JsonReaderContext jsonReaderContext) {
        this.refs = new HashMap();
        this.parent = jsonReaderContext;
    }
}
