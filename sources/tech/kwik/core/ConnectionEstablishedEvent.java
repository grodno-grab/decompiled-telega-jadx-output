package tech.kwik.core;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionEstablishedEvent {
    private final QuicConnection connection;

    public ConnectionEstablishedEvent(QuicConnection quicConnection) {
        this.connection = quicConnection;
    }
}
