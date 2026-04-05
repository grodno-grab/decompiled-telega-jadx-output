package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class DecryptErrorAlert extends ErrorAlert {
    public DecryptErrorAlert(String str) {
        super(str, TlsConstants.AlertDescription.decrypt_error);
    }
}
