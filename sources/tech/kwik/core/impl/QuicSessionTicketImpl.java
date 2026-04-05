package tech.kwik.core.impl;

import tech.kwik.agent15.NewSessionTicket;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.core.QuicSessionTicket;

/* JADX INFO: loaded from: classes5.dex */
public class QuicSessionTicketImpl implements QuicSessionTicket {
    private int activeConnectionIdLimit;
    private boolean disableActiveMigration;
    private long initialMaxData;
    private long initialMaxStreamDataBidiLocal;
    private long initialMaxStreamDataBidiRemote;
    private long initialMaxStreamDataUni;
    private long initialMaxStreamsBidi;
    private long initialMaxStreamsUni;
    private long maxIdleTimeout;
    private int maxPacketSize;
    private NewSessionTicket tlsTicket;

    QuicSessionTicketImpl(NewSessionTicket newSessionTicket, TransportParameters transportParameters) {
        this.tlsTicket = newSessionTicket;
        this.maxIdleTimeout = transportParameters.getMaxIdleTimeout();
        this.maxPacketSize = transportParameters.getMaxUdpPayloadSize();
        this.initialMaxData = transportParameters.getInitialMaxData();
        this.initialMaxStreamDataBidiLocal = transportParameters.getInitialMaxStreamDataBidiLocal();
        this.initialMaxStreamDataBidiRemote = transportParameters.getInitialMaxStreamDataBidiRemote();
        this.initialMaxStreamDataUni = transportParameters.getInitialMaxStreamDataUni();
        this.initialMaxStreamsBidi = transportParameters.getInitialMaxStreamsBidi();
        this.initialMaxStreamsUni = transportParameters.getInitialMaxStreamsUni();
        this.disableActiveMigration = transportParameters.getDisableMigration();
        this.activeConnectionIdLimit = transportParameters.getActiveConnectionIdLimit();
    }

    @Override // tech.kwik.core.QuicSessionTicket
    public NewSessionTicket getTlsSessionTicket() {
        return this.tlsTicket;
    }

    @Override // tech.kwik.core.QuicSessionTicket
    public void copyTo(TransportParameters transportParameters) {
        transportParameters.setMaxIdleTimeout(this.maxIdleTimeout);
        transportParameters.setMaxUdpPayloadSize(this.maxPacketSize);
        transportParameters.setInitialMaxData(this.initialMaxData);
        transportParameters.setInitialMaxStreamDataBidiLocal(this.initialMaxStreamDataBidiLocal);
        transportParameters.setInitialMaxStreamDataBidiRemote(this.initialMaxStreamDataBidiRemote);
        transportParameters.setInitialMaxStreamDataUni(this.initialMaxStreamDataUni);
        transportParameters.setInitialMaxStreamsBidi(this.initialMaxStreamsBidi);
        transportParameters.setInitialMaxStreamsUni(this.initialMaxStreamsUni);
        transportParameters.setDisableMigration(this.disableActiveMigration);
        transportParameters.setActiveConnectionIdLimit(this.activeConnectionIdLimit);
    }

    @Override // tech.kwik.core.QuicSessionTicket
    public long getInitialMaxData() {
        return this.initialMaxData;
    }

    @Override // tech.kwik.core.QuicSessionTicket
    public TlsConstants.CipherSuite getCipher() {
        return this.tlsTicket.getCipher();
    }
}
