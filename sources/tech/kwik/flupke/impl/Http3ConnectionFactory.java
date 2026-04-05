package tech.kwik.flupke.impl;

import j$.time.Duration;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import tech.kwik.flupke.Http3Client;
import tech.kwik.flupke.core.Http3ClientConnection;
import tech.kwik.flupke.httpclient.HttpRequest;
import tech.kwik.flupke.impl.Http3ConnectionFactory;

/* JADX INFO: loaded from: classes5.dex */
public class Http3ConnectionFactory {
    private final Map connections = new ConcurrentHashMap();
    private final Http3Client http3Client;

    public Http3ConnectionFactory(Http3Client http3Client) {
        this.http3Client = http3Client;
    }

    public Http3ClientConnection getConnection(HttpRequest httpRequest, boolean z, boolean z2) throws IOException {
        Http3ClientConnection http3ClientConnectionCreateConnection;
        if (z2 && !z) {
            throw new IllegalArgumentException("replaceExisting can only be true if createNew is true");
        }
        int port = httpRequest.uri().getPort();
        if (port <= 0) {
            port = 443;
        }
        UdpAddress udpAddress = new UdpAddress(httpRequest.uri().getHost(), port);
        try {
            if (z) {
                http3ClientConnectionCreateConnection = createConnection(udpAddress);
                if (z2) {
                    this.connections.put(udpAddress, http3ClientConnectionCreateConnection);
                }
            } else {
                http3ClientConnectionCreateConnection = (Http3ClientConnection) this.connections.computeIfAbsent(udpAddress, new Function() { // from class: tech.kwik.flupke.impl.Http3ConnectionFactory$$ExternalSyntheticLambda0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return this.f$0.createConnection((Http3ConnectionFactory.UdpAddress) obj);
                    }
                });
            }
            return http3ClientConnectionCreateConnection;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Http3ClientConnection createConnection(UdpAddress udpAddress) {
        try {
            Duration duration = (Duration) this.http3Client.connectTimeout().orElse(Http3ClientConnection.DEFAULT_CONNECT_TIMEOUT);
            String str = udpAddress.host;
            int i = udpAddress.port;
            Http3Client http3Client = this.http3Client;
            Http3ClientConnectionImpl http3ClientConnectionImpl = new Http3ClientConnectionImpl(str, i, duration, http3Client, http3Client.getDatagramSocketFactory(), this.http3Client.getLogger());
            if (this.http3Client.receiveBufferSize().isPresent()) {
                http3ClientConnectionImpl.setReceiveBufferSize(((Long) this.http3Client.receiveBufferSize().get()).longValue());
            }
            return http3ClientConnectionImpl;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static class UdpAddress {
        String host;
        int port;

        public UdpAddress(String str, int i) {
            this.host = str;
            this.port = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            UdpAddress udpAddress = (UdpAddress) obj;
            return this.port == udpAddress.port && Objects.equals(this.host, udpAddress.host);
        }

        public int hashCode() {
            return Objects.hash(this.host, Integer.valueOf(this.port));
        }
    }
}
