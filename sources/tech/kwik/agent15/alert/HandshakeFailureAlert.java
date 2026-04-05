package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class HandshakeFailureAlert extends ErrorAlert {
    public HandshakeFailureAlert(String str) {
        super(str, TlsConstants.AlertDescription.handshake_failure);
    }
}
