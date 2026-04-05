package tech.kwik.flupke;

import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public interface Http3ConnectionSettings {
    boolean disableCertificateCheck();

    X509ExtendedKeyManager keyManager();

    int maxAdditionalPeerInitiatedBidirectionalStreams();

    int maxAdditionalPeerInitiatedUnidirectionalStreams();

    X509TrustManager trustManager();
}
