package tech.kwik.core;

import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionTerminatedEvent {
    private final Long applicationErrorCode;
    private final CloseReason closeReason;
    private final boolean closedByPeer;
    private final QuicConnection connection;
    private final Long transportErrorCode;

    public enum CloseReason {
        IdleTimeout,
        ImmediateClose,
        StatelessReset,
        ConnectionLost
    }

    public ConnectionTerminatedEvent(QuicConnection quicConnection, CloseReason closeReason, boolean z, Long l, Long l2) {
        this.connection = quicConnection;
        this.closeReason = closeReason;
        this.closedByPeer = z;
        this.transportErrorCode = (l == null || l.longValue() == ((long) QuicConstants$TransportErrorCode.NO_ERROR.value)) ? null : l;
        this.applicationErrorCode = l2;
    }

    public ConnectionTerminatedEvent(QuicConnection quicConnection, CloseReason closeReason, boolean z) {
        this.connection = quicConnection;
        this.closeReason = closeReason;
        this.closedByPeer = z;
        this.transportErrorCode = null;
        this.applicationErrorCode = null;
    }

    public CloseReason closeReason() {
        return this.closeReason;
    }

    public boolean closedByPeer() {
        return this.closedByPeer;
    }

    public boolean hasError() {
        return hasTransportError() || hasApplicationError();
    }

    public boolean hasTransportError() {
        return this.transportErrorCode != null;
    }

    public boolean hasApplicationError() {
        return this.applicationErrorCode != null;
    }

    public String errorDescription() {
        if (!hasTransportError()) {
            if (hasApplicationError()) {
                return "Application error: " + this.applicationErrorCode;
            }
            return "No error";
        }
        if (this.transportErrorCode.longValue() >= 256 && this.transportErrorCode.longValue() <= 511) {
            return "Transport error: CRYPTO_ERROR (" + alertFromValue((int) (this.transportErrorCode.longValue() - 256)) + ")";
        }
        return "Transport error: " + QuicConstants$TransportErrorCode.fromValue(this.transportErrorCode);
    }

    public static TlsConstants.AlertDescription alertFromValue(int i) {
        for (TlsConstants.AlertDescription alertDescription : TlsConstants.AlertDescription.values()) {
            if (alertDescription.value == i) {
                return alertDescription;
            }
        }
        return null;
    }
}
