package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.TlsProtocolException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ErrorAlert extends TlsProtocolException {
    private final TlsConstants.AlertDescription alert;

    public ErrorAlert(String str, TlsConstants.AlertDescription alertDescription) {
        super(str);
        this.alert = alertDescription;
    }

    public TlsConstants.AlertDescription alertDescription() {
        return this.alert;
    }
}
