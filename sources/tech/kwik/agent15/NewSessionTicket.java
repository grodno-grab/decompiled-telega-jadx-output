package tech.kwik.agent15;

import java.util.Date;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.handshake.NewSessionTicketMessage;

/* JADX INFO: loaded from: classes5.dex */
public class NewSessionTicket {
    protected TlsConstants.CipherSuite cipher;
    protected long earlyDataMaxSize;
    protected boolean hasEarlyDataExtension;
    protected byte[] psk;
    protected byte[] ticket;
    protected long ticketAgeAdd;
    protected Date ticketCreationDate = new Date();
    protected int ticketLifeTime;

    public NewSessionTicket(byte[] bArr, NewSessionTicketMessage newSessionTicketMessage, TlsConstants.CipherSuite cipherSuite) {
        this.psk = bArr;
        this.ticketAgeAdd = newSessionTicketMessage.getTicketAgeAdd();
        this.ticket = newSessionTicketMessage.getTicket();
        this.ticketLifeTime = newSessionTicketMessage.getTicketLifetime();
        this.cipher = cipherSuite;
        boolean z = newSessionTicketMessage.getEarlyDataExtension() != null;
        this.hasEarlyDataExtension = z;
        if (z) {
            this.earlyDataMaxSize = newSessionTicketMessage.getEarlyDataExtension().getMaxEarlyDataSize();
        }
    }

    int validFor() {
        return Integer.max(0, ((int) ((this.ticketCreationDate.getTime() + ((long) (this.ticketLifeTime * 1000))) - new Date().getTime())) / 1000);
    }

    public byte[] getPSK() {
        return this.psk;
    }

    public Date getTicketCreationDate() {
        return this.ticketCreationDate;
    }

    public long getTicketAgeAdd() {
        return this.ticketAgeAdd;
    }

    public byte[] getSessionTicketIdentity() {
        return this.ticket;
    }

    public TlsConstants.CipherSuite getCipher() {
        return this.cipher;
    }

    public boolean hasEarlyDataExtension() {
        return this.hasEarlyDataExtension;
    }

    public long getEarlyDataMaxSize() {
        return this.earlyDataMaxSize;
    }

    public String toString() {
        String str;
        Date date = this.ticketCreationDate;
        int i = this.ticketLifeTime;
        if (validFor() > 0) {
            str = " (still valid for " + validFor() + " seconds)";
        } else {
            str = " (not valid anymore)";
        }
        return "Ticket, creation date = " + date + ", ticket lifetime = " + i + str;
    }
}
