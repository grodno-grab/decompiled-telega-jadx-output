package ru.ok.android.api.json;

import java.util.ArrayList;
import java.util.Arrays;
import ru.ok.android.api.json.MapJsonParser;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JsonParsers {
    private static final JsonParser SKIP_PARSER = new JsonParser() { // from class: ru.ok.android.api.json.JsonParsers.1
        @Override // ru.ok.android.api.json.JsonParser
        public Void parse(JsonReader jsonReader) {
            jsonReader.skipValue();
            return null;
        }
    };
    private static final JsonParser VOID_PARSER = new JsonParser() { // from class: ru.ok.android.api.json.JsonParsers.2
        @Override // ru.ok.android.api.json.JsonParser
        public Void parse(JsonReader jsonReader) {
            if (jsonReader.peek() == 0) {
                return null;
            }
            return (Void) JsonParsers.SKIP_PARSER.parse(jsonReader);
        }
    };
    private static final JsonParser LONG_ARRAY_PARSER = new JsonParser() { // from class: ru.ok.android.api.json.JsonParsers.3
        @Override // ru.ok.android.api.json.JsonParser
        public long[] parse(JsonReader jsonReader) throws JsonParseException {
            long[] jArrCopyOf = new long[10];
            jsonReader.beginArray();
            int i = 0;
            while (jsonReader.hasNext()) {
                if (i >= jArrCopyOf.length) {
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, jArrCopyOf.length * 2);
                }
                try {
                    jArrCopyOf[i] = jsonReader.longValue();
                    i++;
                } catch (NumberFormatException e) {
                    throw new JsonParseException(e);
                }
            }
            jsonReader.endArray();
            return i < jArrCopyOf.length ? Arrays.copyOf(jArrCopyOf, i) : jArrCopyOf;
        }
    };
    private static final JsonParser STRING_ARRAY_PARSER = new ArrayJsonParser() { // from class: ru.ok.android.api.json.JsonParsers.4
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.ArrayJsonParser
        public ArrayList createAccumulator() {
            return new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.ArrayJsonParser
        public void accumulateValue(ArrayList arrayList, int i, JsonReader jsonReader) {
            arrayList.add(jsonReader.stringValue());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.ArrayJsonParser
        public String[] convertResult(ArrayList arrayList) {
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
    };
    private static final JsonParser STRING_LIST_PARSER = new ListJsonParser() { // from class: ru.ok.android.api.json.JsonParsers.5
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.ListJsonParser
        public String parseValue(int i, JsonReader jsonReader) {
            return jsonReader.stringValue();
        }
    };
    private static final JsonParser STRING_MAP_PARSER = new MapJsonParser.WithStringKeys() { // from class: ru.ok.android.api.json.JsonParsers.6
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.MapJsonParser
        public String parseValue(String str, JsonReader jsonReader) {
            return jsonReader.stringValue();
        }
    };
    private static final JsonParser STRING_BOOLEAN_MAP_PARSER = new MapJsonParser.WithStringKeys() { // from class: ru.ok.android.api.json.JsonParsers.7
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.MapJsonParser
        public Boolean parseValue(String str, JsonReader jsonReader) {
            return Boolean.valueOf(jsonReader.booleanValue());
        }
    };
    private static final JsonParser INT_MAP_PARSER = new MapJsonParser.WithStringKeys() { // from class: ru.ok.android.api.json.JsonParsers.8
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // ru.ok.android.api.json.MapJsonParser
        public Integer parseValue(String str, JsonReader jsonReader) {
            return Integer.valueOf(jsonReader.intValue());
        }
    };

    public static JsonParser voidParser() {
        return VOID_PARSER;
    }

    public static JsonParser stringMapParser() {
        return STRING_MAP_PARSER;
    }
}
