package tech.kwik.core.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class NullStreamOutputStream extends StreamOutputStream {
    @Override // tech.kwik.core.stream.StreamOutputStream
    void abort() {
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    void reset(long j) {
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    protected void resetOutputStream() {
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    protected void stopFlowControl() {
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        throw new IOException("Stream is not writable");
    }
}
