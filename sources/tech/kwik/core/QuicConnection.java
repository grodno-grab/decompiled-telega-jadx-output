package tech.kwik.core;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public interface QuicConnection {

    public enum QuicVersion {
        V1,
        V2
    }

    void close(long j, String str);

    QuicStream createStream(boolean z);

    void setDefaultBidirectionalStreamReceiveBufferSize(long j);

    void setPeerInitiatedStreamCallback(Consumer consumer);
}
