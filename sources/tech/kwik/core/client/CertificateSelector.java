package tech.kwik.core.client;

import java.security.Principal;
import java.util.List;
import javax.net.ssl.X509ExtendedKeyManager;
import tech.kwik.agent15.engine.CertificateWithPrivateKey;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateSelector {
    private X509ExtendedKeyManager keyManager;
    private final Logger log;

    public CertificateSelector(X509ExtendedKeyManager x509ExtendedKeyManager, Logger logger) {
        this.keyManager = x509ExtendedKeyManager;
        this.log = logger;
    }

    public CertificateWithPrivateKey selectCertificate(List list, boolean z) {
        CertificateWithPrivateKey certificateWithPrivateKey;
        String strChooseEngineClientAlias = this.keyManager.chooseEngineClientAlias(new String[]{"RSA", "EC"}, (Principal[]) list.toArray(new Principal[0]), null);
        if (strChooseEngineClientAlias != null) {
            certificateWithPrivateKey = new CertificateWithPrivateKey(this.keyManager.getCertificateChain(strChooseEngineClientAlias)[0], this.keyManager.getPrivateKey(strChooseEngineClientAlias));
        } else {
            this.log.warn("No client certificate found in key store signed by one of the requested authorities: " + list);
            certificateWithPrivateKey = null;
        }
        if (certificateWithPrivateKey != null || !z) {
            return certificateWithPrivateKey;
        }
        String[] clientAliases = this.keyManager.getClientAliases("RSA", null);
        if (clientAliases == null || clientAliases.length == 0) {
            clientAliases = this.keyManager.getClientAliases("EC", null);
        }
        if (clientAliases != null && clientAliases.length > 0) {
            String str = clientAliases[0];
            return new CertificateWithPrivateKey(this.keyManager.getCertificateChain(str)[0], this.keyManager.getPrivateKey(str));
        }
        this.log.error("No client certificate found in key store");
        return certificateWithPrivateKey;
    }
}
