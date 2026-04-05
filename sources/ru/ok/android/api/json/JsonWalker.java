package ru.ok.android.api.json;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JsonWalker {
    public static void walkValue(Reader reader, Appendable appendable) throws IOException {
        JsonIterator jsonIterator = new JsonIterator(reader);
        stepValue(jsonIterator, appendable);
        if (jsonIterator.whatsNext() != 0) {
            throw JsonSyntaxException.unexpectedToken(jsonIterator.whatsNext(), jsonIterator.getPosition(), jsonIterator.getSnippet());
        }
    }

    public static void walkManyValues(Reader reader, Appendable appendable) throws IOException {
        JsonIterator jsonIterator = new JsonIterator(reader);
        stepValue(jsonIterator, appendable);
        while (jsonIterator.whatsNext() != 0) {
            jsonIterator.expectNext(44);
            jsonIterator.appendNextTo(appendable);
            stepValue(jsonIterator, appendable);
        }
    }

    static void stepValue(JsonIterator jsonIterator, Appendable appendable) throws IOException {
        int iWhatsNext = jsonIterator.whatsNext();
        if (iWhatsNext != 34 && iWhatsNext != 49) {
            if (iWhatsNext == 91) {
                stepArrayValue(jsonIterator, appendable);
                return;
            } else if (iWhatsNext != 98 && iWhatsNext != 110) {
                if (iWhatsNext == 123) {
                    stepObjectValue(jsonIterator, appendable);
                    return;
                }
                throw JsonSyntaxException.unexpectedToken(jsonIterator.whatsNext(), jsonIterator.getPosition(), jsonIterator.getSnippet());
            }
        }
        jsonIterator.appendNextTo(appendable);
    }

    private static void stepArrayValue(JsonIterator jsonIterator, Appendable appendable) throws IOException {
        jsonIterator.appendNextTo(appendable);
        boolean z = true;
        while (jsonIterator.whatsNext() != 93) {
            if (!z) {
                jsonIterator.expectNext(44);
                jsonIterator.appendNextTo(appendable);
            }
            stepValue(jsonIterator, appendable);
            z = false;
        }
        jsonIterator.appendNextTo(appendable);
    }

    private static void stepObjectValue(JsonIterator jsonIterator, Appendable appendable) throws IOException {
        jsonIterator.appendNextTo(appendable);
        boolean z = true;
        while (jsonIterator.whatsNext() != 125) {
            if (!z) {
                jsonIterator.expectNext(44);
                jsonIterator.appendNextTo(appendable);
            }
            jsonIterator.expectNext(34);
            jsonIterator.appendNextTo(appendable);
            jsonIterator.expectNext(58);
            jsonIterator.appendNextTo(appendable);
            stepValue(jsonIterator, appendable);
            z = false;
        }
        jsonIterator.appendNextTo(appendable);
    }
}
