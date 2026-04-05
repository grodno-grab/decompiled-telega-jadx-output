package tech.kwik.core;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public interface QuicStream {
    void abortReading(long j);

    InputStream getInputStream();

    OutputStream getOutputStream();

    int getStreamId();

    boolean isClientInitiatedBidirectional();

    boolean isServerInitiatedBidirectional();

    boolean isUnidirectional();

    void resetStream(long j);

    default boolean isBidirectional() {
        return !isUnidirectional();
    }
}
