package tech.kwik.agent15.engine;

import java.util.List;
import java.util.function.Function;
import javax.net.ssl.X509TrustManager;
import tech.kwik.agent15.NewSessionTicket;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.extension.Extension;

/* JADX INFO: loaded from: classes5.dex */
public interface TlsClientEngine extends TlsEngine {
    void add(Extension extension);

    void addSupportedCiphers(List list);

    TlsConstants.CipherSuite getSelectedCipher();

    void setClientCertificateCallback(Function function);

    void setHostnameVerifier(HostnameVerifier hostnameVerifier);

    void setNewSessionTicket(NewSessionTicket newSessionTicket);

    void setServerName(String str);

    void setTrustManager(X509TrustManager x509TrustManager);

    void startHandshake(TlsConstants.NamedGroup namedGroup, List list);
}
