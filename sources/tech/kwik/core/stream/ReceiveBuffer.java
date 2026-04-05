package tech.kwik.core.stream;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface ReceiveBuffer {
    boolean add(StreamElement streamElement);

    boolean allDataReceived();

    long bytesAvailable();

    void discardAllData();

    int read(ByteBuffer byteBuffer);

    long readOffset();
}
