package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class IllegalParameterAlert extends ErrorAlert {
    public IllegalParameterAlert(String str) {
        super(str, TlsConstants.AlertDescription.illegal_parameter);
    }
}
