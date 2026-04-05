package tech.kwik.core;

import j$.time.Duration;
import java.net.URI;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;
import tech.kwik.core.QuicConnection;
import tech.kwik.core.impl.QuicClientConnectionImpl;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public interface QuicClientConnection extends QuicConnection {

    public interface Builder {
        Builder applicationProtocol(String str);

        QuicClientConnection build();

        Builder clientKeyManager(X509ExtendedKeyManager x509ExtendedKeyManager);

        Builder connectTimeout(Duration duration);

        Builder customTrustManager(X509TrustManager x509TrustManager);

        Builder logger(Logger logger);

        Builder maxOpenPeerInitiatedBidirectionalStreams(int i);

        Builder maxOpenPeerInitiatedUnidirectionalStreams(int i);

        Builder noServerCertificateCheck();

        Builder socketFactory(DatagramSocketFactory datagramSocketFactory);

        Builder uri(URI uri);

        Builder version(QuicConnection.QuicVersion quicVersion);
    }

    void connect();

    boolean isConnected();

    static Builder newBuilder() {
        return QuicClientConnectionImpl.newBuilder();
    }
}
