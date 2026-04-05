package ru.ok.android.api.http;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageDigestOutputStream.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MessageDigestOutputStream extends OutputStream {
    private final MessageDigest digest;
    private final OutputStream out;

    public MessageDigestOutputStream(OutputStream out, MessageDigest digest) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(digest, "digest");
        this.out = out;
        this.digest = digest;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.out.write(i);
        this.digest.update((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i, int i2) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.out.write(buffer, i, i2);
        this.digest.update(buffer, i, i2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }
}
