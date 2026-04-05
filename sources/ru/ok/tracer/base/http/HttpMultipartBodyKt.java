package ru.ok.tracer.base.http;

import com.fasterxml.jackson.core.JsonFactory;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HttpMultipartBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class HttpMultipartBodyKt {
    private static final byte[] CRLF;
    private static final byte[] DASHDASH;

    static {
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "\r\n".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        CRLF = bytes;
        byte[] bytes2 = "--".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        DASHDASH = bytes2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void appendQuoted(StringBuilder sb, String str) {
        sb.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"' || cCharAt == '\\' || cCharAt == '\r') {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 == '\"' || cCharAt2 == '\\' || cCharAt2 == '\r') {
                        sb.append('\\');
                    }
                    sb.append(cCharAt2);
                }
                sb.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            }
        }
        sb.append(str);
        sb.append(JsonFactory.DEFAULT_QUOTE_CHAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeUtf8(OutputStream outputStream, String str) throws IOException {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                outputStream.write(cCharAt);
            } else if (cCharAt <= 2047) {
                outputStream.write((cCharAt >> 6) | 192);
                outputStream.write((cCharAt & '?') | 128);
            } else {
                outputStream.write((cCharAt >> '\f') | 224);
                outputStream.write(((cCharAt >> 6) & 63) | 128);
                outputStream.write((cCharAt & '?') | 128);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getUtf8Length(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            i += cCharAt <= 127 ? 1 : cCharAt <= 2047 ? 2 : 3;
        }
        return i;
    }
}
