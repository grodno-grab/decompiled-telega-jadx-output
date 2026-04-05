package ru.ok.android.api.json;

import java.io.IOException;
import java.io.Writer;
import ru.ok.android.commons.convert.Hex;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JsonQuoter {
    private static boolean unreserved(int i) {
        return (i == 92 || i == 34 || i <= 31) ? false : true;
    }

    public static void writeQuoted(Writer writer, String str) throws IOException {
        writer.write(34);
        writeEscaped(writer, str, 0, str.length());
        writer.write(34);
    }

    private static void writeEscaped(Writer writer, String str, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            char cCharAt = str.charAt(i);
            if (!unreserved(cCharAt)) {
                if (i > i4) {
                    writer.write(str, i4, i - i4);
                }
                writeReserved(writer, cCharAt);
                i4 = i + 1;
            }
            i++;
        }
        if (i3 > i4) {
            writer.write(str, i4, i3 - i4);
        }
    }

    private static void writeReserved(Writer writer, int i) throws IOException {
        writer.write(92);
        if (i == 12) {
            writer.write(102);
        }
        if (i == 13) {
            writer.write(114);
            return;
        }
        if (i == 34 || i == 47 || i == 92) {
            writer.write(i);
            return;
        }
        switch (i) {
            case 8:
                writer.write(98);
                break;
            case 9:
                writer.write(116);
                break;
            case 10:
                writer.write(110);
                break;
            default:
                writer.write(117);
                Hex.writeHexChar(writer, i);
                break;
        }
    }
}
