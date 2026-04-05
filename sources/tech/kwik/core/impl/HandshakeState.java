package tech.kwik.core.impl;

/* JADX INFO: loaded from: classes5.dex */
public enum HandshakeState {
    Initial,
    HasHandshakeKeys,
    HasAppKeys,
    Completed,
    Confirmed;

    public boolean hasNoHandshakeKeys() {
        return ordinal() < HasHandshakeKeys.ordinal();
    }

    public boolean transitionAllowed(HandshakeState handshakeState) {
        return ordinal() < handshakeState.ordinal();
    }

    public boolean isNotConfirmed() {
        return ordinal() < Confirmed.ordinal();
    }
}
