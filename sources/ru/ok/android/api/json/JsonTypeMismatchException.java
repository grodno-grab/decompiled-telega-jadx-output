package ru.ok.android.api.json;

/* JADX INFO: loaded from: classes5.dex */
public final class JsonTypeMismatchException extends JsonParseException {
    JsonTypeMismatchException(String str) {
        super(str);
    }

    JsonTypeMismatchException(int i, int i2) {
        super("Expected " + JsonTokens.toString(i) + " was " + JsonTokens.toString(i2));
    }
}
