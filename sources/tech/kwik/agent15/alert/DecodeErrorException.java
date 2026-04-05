package tech.kwik.agent15.alert;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class DecodeErrorException extends ErrorAlert {
    public DecodeErrorException(String str) {
        super(str, TlsConstants.AlertDescription.decode_error);
    }
}
