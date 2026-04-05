package ru.ok.android.api.json;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ArrayJsonParser implements JsonParser {
    protected abstract void accumulateValue(Object obj, int i, JsonReader jsonReader);

    protected abstract Object convertResult(Object obj);

    protected abstract Object createAccumulator();

    @Override // ru.ok.android.api.json.JsonParser
    public final Object parse(JsonReader jsonReader) {
        Object objCreateAccumulator = createAccumulator();
        jsonReader.beginArray();
        int i = 0;
        while (jsonReader.hasNext()) {
            accumulateValue(objCreateAccumulator, i, jsonReader);
            i++;
        }
        jsonReader.endArray();
        return convertResult(objCreateAccumulator);
    }
}
