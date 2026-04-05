package tech.kwik.flupke.core;

import j$.time.Duration;
import java.util.function.Consumer;
import tech.kwik.flupke.httpclient.HttpRequest;

/* JADX INFO: loaded from: classes5.dex */
public interface Http3ClientConnection extends Http3Connection {
    public static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(35);

    void connect();

    void registerBidirectionalStreamHandler(Consumer consumer);

    HttpStream sendExtendedConnect(HttpRequest httpRequest, String str, String str2, Duration duration);

    void setReceiveBufferSize(long j);
}
