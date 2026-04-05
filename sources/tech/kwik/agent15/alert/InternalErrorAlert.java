package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class InternalErrorAlert extends ErrorAlert {
    public InternalErrorAlert(String str) {
        super(str, TlsConstants.AlertDescription.internal_error);
    }
}
