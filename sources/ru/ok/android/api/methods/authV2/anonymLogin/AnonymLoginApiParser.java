package ru.ok.android.api.methods.authV2.anonymLogin;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: AnonymLoginApiParser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AnonymLoginApiParser implements JsonParser {
    public static final AnonymLoginApiParser INSTANCE = new AnonymLoginApiParser();

    private AnonymLoginApiParser() {
    }

    @Override // ru.ok.android.api.json.JsonParser
    public AnonymLoginApiResult parse(JsonReader reader) throws JsonParseException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        String strStringValue = null;
        String strStringValue2 = null;
        while (reader.hasNext()) {
            String strName = reader.name();
            int iHashCode = strName.hashCode();
            if (iHashCode != -22145738) {
                if (iHashCode == 438353305 && strName.equals("session_secret_key")) {
                    strStringValue2 = reader.stringValue();
                } else {
                    reader.skipValue();
                }
            } else if (strName.equals("session_key")) {
                strStringValue = reader.stringValue();
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        if (strStringValue == null) {
            throw new JsonParseException("No sessionKey");
        }
        if (strStringValue2 == null) {
            throw new JsonParseException("No sessionSecretKey");
        }
        return new AnonymLoginApiResult(strStringValue, strStringValue2);
    }
}
