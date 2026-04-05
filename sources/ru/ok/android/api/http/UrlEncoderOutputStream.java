package ru.ok.android.api.http;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.commons.convert.Hex;

/* JADX INFO: compiled from: UrlEncoderOutputStream.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UrlEncoderOutputStream extends OutputStream {
    public static final Companion Companion = new Companion(null);
    private final OutputStream out;

    public UrlEncoderOutputStream(OutputStream out) {
        Intrinsics.checkNotNullParameter(out, "out");
        this.out = out;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (Companion.unreserved(i)) {
            this.out.write(i);
        } else {
            writeReserved(this.out, i);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i, int i2) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        OutputStream outputStream = this.out;
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            byte b = buffer[i];
            if (!Companion.unreserved(b)) {
                if (i > i4) {
                    outputStream.write(buffer, i4, i - i4);
                }
                writeReserved(outputStream, b);
                i4 = i + 1;
            }
            i++;
        }
        if (i4 < i3) {
            outputStream.write(buffer, i4, i3 - i4);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    private final void writeReserved(OutputStream outputStream, int i) throws IOException {
        outputStream.write(37);
        Hex.writeHexByteUpperCase(outputStream, i);
    }

    /* JADX INFO: compiled from: UrlEncoderOutputStream.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean unreserved(int i) {
            char c = (char) i;
            return ('a' <= c && c < '{') || ('A' <= c && c < '[') || (('0' <= c && c < ':') || c == '-' || c == '_' || c == '.' || c == '~');
        }

        private Companion() {
        }
    }
}
