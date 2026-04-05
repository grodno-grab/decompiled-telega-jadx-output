package tech.kwik.core.impl;

import tech.kwik.core.QuicConstants$TransportErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public class TransportError extends Exception {
    private final QuicConstants$TransportErrorCode transportErrorCode;

    public TransportError(QuicConstants$TransportErrorCode quicConstants$TransportErrorCode) {
        super(quicConstants$TransportErrorCode.toString());
        this.transportErrorCode = quicConstants$TransportErrorCode;
    }

    public TransportError(QuicConstants$TransportErrorCode quicConstants$TransportErrorCode, String str) {
        super(quicConstants$TransportErrorCode + ": " + str);
        this.transportErrorCode = quicConstants$TransportErrorCode;
    }

    public QuicConstants$TransportErrorCode getTransportErrorCode() {
        return this.transportErrorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "TransportError (" + this.transportErrorCode + ")";
    }
}
