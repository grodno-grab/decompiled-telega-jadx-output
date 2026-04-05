package ru.ok.android.api.json;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class JsonSyntaxException extends IOException {
    JsonSyntaxException(String str) {
        super(str);
    }

    public JsonSyntaxException(Throwable th) {
        super(th);
    }

    static JsonSyntaxException unexpectedToken(int i, long j, String str) {
        if (i == 0) {
            return new JsonSyntaxException(String.format(Locale.US, "Unexpected eof at pos %d after `%s`", Long.valueOf(j), str));
        }
        return new JsonSyntaxException(String.format(Locale.US, "Unexpected %s at pos %d near `%s`", JsonTokens.toString(i), Long.valueOf(j), str));
    }

    static JsonSyntaxException unexpectedChar(int i, long j, String str) {
        if (i < 0) {
            return new JsonSyntaxException(String.format(Locale.US, "Unexpected EOF at pos %d after `%s`", Long.valueOf(j), str));
        }
        if (i < 31) {
            return new JsonSyntaxException(String.format(Locale.US, "Unexpected char (U+%04x) at pos %d near `%s`", Integer.valueOf(i), Long.valueOf(j), str));
        }
        return new JsonSyntaxException(String.format(Locale.US, "Unexpected char '%s' (U+%04x) at pos %d near `%s`", Character.valueOf((char) i), Integer.valueOf(i), Long.valueOf(j), str));
    }
}
