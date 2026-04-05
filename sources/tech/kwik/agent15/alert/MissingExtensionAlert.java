package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class MissingExtensionAlert extends ErrorAlert {
    public MissingExtensionAlert() {
        super("missing extension", TlsConstants.AlertDescription.missing_extension);
    }

    public MissingExtensionAlert(String str) {
        super(str, TlsConstants.AlertDescription.missing_extension);
    }
}
