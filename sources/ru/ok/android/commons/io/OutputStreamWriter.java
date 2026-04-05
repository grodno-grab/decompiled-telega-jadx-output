package ru.ok.android.commons.io;

import java.io.OutputStream;
import java.io.Writer;
import ru.ok.android.commons.nio.charset.CharsetEncoder;
import ru.ok.android.commons.nio.charset.Utf8Encoder;

/* JADX INFO: loaded from: classes5.dex */
public final class OutputStreamWriter extends BasicWriter {
    private final byte[] buf;
    private final CharsetEncoder encoder;
    private final OutputStream out;

    public OutputStreamWriter(OutputStream outputStream) {
        this(outputStream, new Utf8Encoder(), 128);
    }

    public OutputStreamWriter(OutputStream outputStream, CharsetEncoder charsetEncoder, int i) {
        super(i);
        this.out = outputStream;
        this.encoder = charsetEncoder;
        this.buf = new byte[Math.max(i, charsetEncoder.maxBytesPerChar())];
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        synchronized (((Writer) this).lock) {
            int i3 = i + i2;
            int i4 = i;
            int i5 = i2;
            while (i4 < i3) {
                try {
                    CharsetEncoder charsetEncoder = this.encoder;
                    byte[] bArr = this.buf;
                    long jEncode = charsetEncoder.encode(cArr, i4, i5, bArr, 0, bArr.length);
                    this.out.write(this.buf, 0, (int) jEncode);
                    i4 = (int) (jEncode >> 32);
                    i5 = i3 - i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        synchronized (((Writer) this).lock) {
            this.out.flush();
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (((Writer) this).lock) {
            CharsetEncoder charsetEncoder = this.encoder;
            byte[] bArr = this.buf;
            this.out.write(this.buf, 0, charsetEncoder.encodeEnd(bArr, 0, bArr.length));
            this.out.close();
        }
    }
}
