package tech.kwik.flupke.core;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpStream {
    void abortReading(long j);

    InputStream getInputStream();

    OutputStream getOutputStream();

    long getStreamId();

    boolean isBidirectional();

    void resetStream(long j);

    default boolean isUnidirectional() {
        return !isBidirectional();
    }
}
