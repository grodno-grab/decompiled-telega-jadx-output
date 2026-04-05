package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateUnknownAlert extends ErrorAlert {
    public CertificateUnknownAlert(String str) {
        super(str, TlsConstants.AlertDescription.certificate_unknown);
    }
}
