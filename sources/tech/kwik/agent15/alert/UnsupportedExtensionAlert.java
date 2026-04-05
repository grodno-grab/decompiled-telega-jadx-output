package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class UnsupportedExtensionAlert extends ErrorAlert {
    public UnsupportedExtensionAlert(String str) {
        super(str, TlsConstants.AlertDescription.unsupported_extension);
    }
}
