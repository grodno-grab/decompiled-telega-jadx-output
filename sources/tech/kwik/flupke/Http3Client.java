package tech.kwik.flupke;

import j$.time.Duration;
import java.net.InetAddress;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;
import tech.kwik.core.DatagramSocketFactory;
import tech.kwik.core.concurrent.DaemonThreadFactory;
import tech.kwik.core.log.Logger;
import tech.kwik.flupke.core.Http3ClientConnection;
import tech.kwik.flupke.httpclient.HttpClient;
import tech.kwik.flupke.httpclient.HttpRequest;
import tech.kwik.flupke.impl.Http3ConnectionFactory;
import tech.kwik.flupke.impl.InterfaceBoundDatagramSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class Http3Client extends HttpClient implements Http3ConnectionSettings {
    private final Duration connectTimeout;
    private final DatagramSocketFactory datagramSocketFactory;
    private final boolean disableCertificateCheck;
    private final X509ExtendedKeyManager keyManager;
    private final Logger logger;
    private final int maxAdditionalPeerInitiatedBidirectionalStreams;
    private final int maxAdditionalPeerInitiatedUnidirectionalStreams;
    private final Long receiveBufferSize;
    private final X509TrustManager trustManager;
    protected Http3ConnectionFactory http3ConnectionFactory = new Http3ConnectionFactory(this);
    private final ExecutorService executorService = Executors.newCachedThreadPool(new DaemonThreadFactory("http3"));

    Http3Client(Duration duration, Long l, boolean z, int i, int i2, InetAddress inetAddress, X509TrustManager x509TrustManager, X509ExtendedKeyManager x509ExtendedKeyManager, Logger logger) {
        this.connectTimeout = duration;
        this.receiveBufferSize = l;
        this.disableCertificateCheck = z;
        this.maxAdditionalPeerInitiatedUnidirectionalStreams = i;
        this.maxAdditionalPeerInitiatedBidirectionalStreams = i2;
        this.trustManager = x509TrustManager;
        this.keyManager = x509ExtendedKeyManager;
        this.logger = logger;
        this.datagramSocketFactory = new InterfaceBoundDatagramSocketFactory(inetAddress);
    }

    public static Http3ClientBuilder newBuilder() {
        return new Http3ClientBuilder();
    }

    public Optional receiveBufferSize() {
        return Optional.ofNullable(this.receiveBufferSize);
    }

    public Optional connectTimeout() {
        return Optional.ofNullable(this.connectTimeout);
    }

    @Override // tech.kwik.flupke.Http3ConnectionSettings
    public boolean disableCertificateCheck() {
        return this.disableCertificateCheck;
    }

    @Override // tech.kwik.flupke.Http3ConnectionSettings
    public int maxAdditionalPeerInitiatedUnidirectionalStreams() {
        return this.maxAdditionalPeerInitiatedUnidirectionalStreams;
    }

    @Override // tech.kwik.flupke.Http3ConnectionSettings
    public int maxAdditionalPeerInitiatedBidirectionalStreams() {
        return this.maxAdditionalPeerInitiatedBidirectionalStreams;
    }

    @Override // tech.kwik.flupke.Http3ConnectionSettings
    public X509TrustManager trustManager() {
        return this.trustManager;
    }

    @Override // tech.kwik.flupke.Http3ConnectionSettings
    public X509ExtendedKeyManager keyManager() {
        return this.keyManager;
    }

    public DatagramSocketFactory getDatagramSocketFactory() {
        return this.datagramSocketFactory;
    }

    public Logger getLogger() {
        return this.logger;
    }

    public Http3ClientConnection createConnection(HttpRequest httpRequest) {
        return this.http3ConnectionFactory.getConnection(httpRequest, true, true);
    }
}
