package tech.kwik.flupke.core;

import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public interface CapsuleProtocolStream {
    void close();

    long getStreamId();

    Capsule receive();

    void registerCapsuleParser(long j, Function function);

    void sendAndClose(Capsule capsule);
}
