package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class BadCertificateAlert extends ErrorAlert {
    public BadCertificateAlert(String str) {
        super(str, TlsConstants.AlertDescription.bad_certificate);
    }
}
