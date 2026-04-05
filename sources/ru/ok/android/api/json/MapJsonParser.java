package ru.ok.android.api.json;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MapJsonParser extends ObjectJsonParser {
    protected void checkResult(HashMap map) {
    }

    protected abstract Object convertName(String str);

    protected abstract Object parseValue(Object obj, JsonReader jsonReader);

    @Override // ru.ok.android.api.json.ObjectJsonParser
    protected final LinkedHashMap createAccumulator() {
        return new LinkedHashMap();
    }

    protected final void accumulateValue(LinkedHashMap linkedHashMap, String str, JsonReader jsonReader) {
        Object objConvertName = convertName(str);
        linkedHashMap.put(objConvertName, parseValue(objConvertName, jsonReader));
    }

    protected final Map convertResult(LinkedHashMap linkedHashMap) {
        checkResult(linkedHashMap);
        return linkedHashMap;
    }

    public static abstract class WithStringKeys extends MapJsonParser {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.MapJsonParser
        public final String convertName(String str) {
            return str;
        }

        @Override // ru.ok.android.api.json.ObjectJsonParser
        protected /* bridge */ /* synthetic */ void accumulateValue(Object obj, String str, JsonReader jsonReader) {
            super.accumulateValue((LinkedHashMap) obj, str, jsonReader);
        }

        @Override // ru.ok.android.api.json.ObjectJsonParser
        protected /* bridge */ /* synthetic */ Object convertResult(Object obj) {
            return super.convertResult((LinkedHashMap) obj);
        }

        @Override // ru.ok.android.api.json.ObjectJsonParser
        protected /* bridge */ /* synthetic */ Object createAccumulator() {
            return super.createAccumulator();
        }
    }
}
