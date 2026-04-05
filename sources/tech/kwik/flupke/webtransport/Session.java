package tech.kwik.flupke.webtransport;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public interface Session {
    void close(long j, String str);

    WebTransportStream createBidirectionalStream();

    void open();

    void registerSessionTerminatedEventListener(BiConsumer biConsumer);

    void setBidirectionalStreamReceiveHandler(Consumer consumer);

    void setUnidirectionalStreamReceiveHandler(Consumer consumer);
}
