package tech.kwik.flupke;

import j$.time.Duration;
import java.net.InetAddress;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;
import tech.kwik.core.log.Logger;
import tech.kwik.flupke.httpclient.HttpClient;

/* JADX INFO: loaded from: classes5.dex */
public class Http3ClientBuilder {
    private int additionalBidirectionalStreams;
    private int additionalUnidirectionalStreams;
    private InetAddress address;
    private Duration connectTimeout;
    private boolean disableCertificateCheck;
    private X509ExtendedKeyManager keyManager;
    private Logger logger;
    private Long receiveBufferSize;
    private X509TrustManager trustManager;

    public Http3ClientBuilder connectTimeout(Duration duration) {
        this.connectTimeout = duration;
        return this;
    }

    public Http3ClientBuilder disableCertificateCheck() {
        this.disableCertificateCheck = true;
        return this;
    }

    public Http3ClientBuilder maxAdditionalOpenPeerInitiatedUnidirectionalStreams(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("max must be >= 0");
        }
        this.additionalUnidirectionalStreams = i;
        return this;
    }

    public Http3ClientBuilder maxAdditionalOpenPeerInitiatedBidirectionalStreams(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("max must be >= 0");
        }
        this.additionalBidirectionalStreams = i;
        return this;
    }

    public Http3ClientBuilder logger(Logger logger) {
        this.logger = logger;
        return this;
    }

    public HttpClient build() {
        return new Http3Client(this.connectTimeout, this.receiveBufferSize, this.disableCertificateCheck, this.additionalUnidirectionalStreams, this.additionalBidirectionalStreams, this.address, this.trustManager, this.keyManager, this.logger);
    }
}
