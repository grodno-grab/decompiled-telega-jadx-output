package tech.kwik.core.stream;

import java.io.InputStream;
import tech.kwik.core.frame.StreamFrame;

/* JADX INFO: loaded from: classes5.dex */
public abstract class StreamInputStream extends InputStream {
    abstract void abort();

    abstract void abortReading(long j);

    abstract long addDataFrom(StreamFrame streamFrame);

    abstract long getCurrentReceiveOffset();

    abstract long terminate(long j, long j2);
}
