package tech.kwik.agent15.handshake;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;
import tech.kwik.agent15.alert.IllegalParameterAlert;
import tech.kwik.agent15.extension.EarlyDataExtension;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.UnknownExtension;

/* JADX INFO: loaded from: classes5.dex */
public class NewSessionTicketMessage extends HandshakeMessage {
    private EarlyDataExtension earlyDataExtension;
    private byte[] ticket;
    private long ticketAgeAdd;
    private int ticketLifetime;
    private byte[] ticketNonce;

    public NewSessionTicketMessage parse(ByteBuffer byteBuffer) throws DecodeErrorException, IllegalParameterAlert {
        TlsConstants.HandshakeType handshakeType = TlsConstants.HandshakeType.new_session_ticket;
        int handshakeHeader = parseHandshakeHeader(byteBuffer, handshakeType, 17);
        int i = byteBuffer.getInt();
        this.ticketLifetime = i;
        if (i > 604800 || i < 0) {
            throw new IllegalParameterAlert("Invalid ticket lifetime");
        }
        this.ticketAgeAdd = ((long) byteBuffer.getInt()) & 4294967295L;
        int i2 = handshakeHeader - 8;
        byte[] byteVector = parseByteVector(byteBuffer, 1, i2, "ticket nonce");
        this.ticketNonce = byteVector;
        this.ticket = parseByteVector(byteBuffer, 2, i2 - (byteVector.length + 1), "ticket");
        for (Extension extension : HandshakeMessage.parseExtensions(byteBuffer, handshakeType)) {
            if (extension instanceof EarlyDataExtension) {
                if (this.earlyDataExtension == null) {
                    this.earlyDataExtension = (EarlyDataExtension) extension;
                } else {
                    throw new DecodeErrorException("repeated extension is not allowed");
                }
            } else {
                boolean z = extension instanceof UnknownExtension;
            }
        }
        return this;
    }

    private byte[] parseByteVector(ByteBuffer byteBuffer, int i, int i2, String str) throws DecodeErrorException {
        if (i2 < i) {
            throw new DecodeErrorException("No length specified for " + str);
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 << 8) | (byteBuffer.get() & 255);
        }
        if (i2 - i < i3) {
            throw new DecodeErrorException("Message too short for given length of " + str);
        }
        byte[] bArr = new byte[i3];
        byteBuffer.get(bArr);
        return bArr;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.new_session_ticket;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        EarlyDataExtension earlyDataExtension = this.earlyDataExtension;
        int length = earlyDataExtension != null ? earlyDataExtension.getBytes().length : 0;
        int length2 = this.ticketNonce.length + 11 + this.ticket.length + 2 + length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2 + 4);
        byteBufferAllocate.putInt(length2 | (TlsConstants.HandshakeType.new_session_ticket.value << 24));
        byteBufferAllocate.putInt(this.ticketLifetime);
        byteBufferAllocate.putInt((int) this.ticketAgeAdd);
        byteBufferAllocate.put((byte) this.ticketNonce.length);
        byteBufferAllocate.put(this.ticketNonce);
        byteBufferAllocate.putShort((short) this.ticket.length);
        byteBufferAllocate.put(this.ticket);
        byteBufferAllocate.putShort((short) length);
        EarlyDataExtension earlyDataExtension2 = this.earlyDataExtension;
        if (earlyDataExtension2 != null) {
            byteBufferAllocate.put(earlyDataExtension2.getBytes());
        }
        return byteBufferAllocate.array();
    }

    public int getTicketLifetime() {
        return this.ticketLifetime;
    }

    public long getTicketAgeAdd() {
        return this.ticketAgeAdd;
    }

    public byte[] getTicket() {
        return this.ticket;
    }

    public byte[] getTicketNonce() {
        return this.ticketNonce;
    }

    public EarlyDataExtension getEarlyDataExtension() {
        return this.earlyDataExtension;
    }
}
