package ru.ok.android.api.json;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ObjectJsonParser implements JsonParser {
    protected abstract void accumulateValue(Object obj, String str, JsonReader jsonReader);

    protected abstract Object convertResult(Object obj);

    protected abstract Object createAccumulator();

    @Override // ru.ok.android.api.json.JsonParser
    public final Object parse(JsonReader jsonReader) {
        Object objCreateAccumulator = createAccumulator();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            accumulateValue(objCreateAccumulator, jsonReader.name(), jsonReader);
        }
        jsonReader.endObject();
        return convertResult(objCreateAccumulator);
    }
}
