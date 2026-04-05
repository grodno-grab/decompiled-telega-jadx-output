package tech.kwik.core.stream;

import tech.kwik.core.frame.StreamFrame;

/* JADX INFO: loaded from: classes5.dex */
public class NullStreamInputStream extends StreamInputStream {
    @Override // tech.kwik.core.stream.StreamInputStream
    void abort() {
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    void abortReading(long j) {
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    long addDataFrom(StreamFrame streamFrame) {
        return 0L;
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    long getCurrentReceiveOffset() {
        return 0L;
    }

    @Override // java.io.InputStream
    public int read() {
        return -1;
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    long terminate(long j, long j2) {
        return 0L;
    }
}
