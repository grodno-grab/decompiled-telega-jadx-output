package ru.ok.android.api.message;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: MessagePlainJsonParser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MessagePlainJsonParser implements JsonParser {
    public static final MessagePlainJsonParser INSTANCE = new MessagePlainJsonParser();

    private MessagePlainJsonParser() {
    }

    @Override // ru.ok.android.api.json.JsonParser
    public String parse(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        int iPeek = reader.peek();
        String strStringValue = null;
        if (iPeek == 110) {
            reader.skipValue();
            return null;
        }
        if (iPeek == 123) {
            reader.beginObject();
            while (reader.hasNext()) {
                String strName = reader.name();
                if (strName.hashCode() == 106748362 && strName.equals("plain")) {
                    strStringValue = reader.stringValue();
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return strStringValue;
        }
        return reader.stringValue();
    }
}
