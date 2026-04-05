package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class UnexpectedMessageAlert extends ErrorAlert {
    public UnexpectedMessageAlert(String str) {
        super(str, TlsConstants.AlertDescription.unexpected_message);
    }
}
