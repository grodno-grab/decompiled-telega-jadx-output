package tech.kwik.agent15.handshake;

import java.nio.ByteBuffer;
import java.util.List;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateRequestMessage extends HandshakeMessage {
    private byte[] certificateRequestContext;
    private List extensions;
    private byte[] raw;

    public CertificateRequestMessage parse(ByteBuffer byteBuffer) throws DecodeErrorException {
        int iPosition = byteBuffer.position();
        TlsConstants.HandshakeType handshakeType = TlsConstants.HandshakeType.certificate_request;
        int handshakeHeader = parseHandshakeHeader(byteBuffer, handshakeType, 7);
        int i = byteBuffer.get();
        byte[] bArr = new byte[i];
        this.certificateRequestContext = bArr;
        if (i > 0) {
            byteBuffer.get(bArr);
        }
        this.extensions = HandshakeMessage.parseExtensions(byteBuffer, handshakeType, null);
        if (byteBuffer.position() - (iPosition + 4) != handshakeHeader) {
            throw new DecodeErrorException("inconsistent length");
        }
        this.raw = new byte[handshakeHeader + 4];
        byteBuffer.get(this.raw);
        return this;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.certificate_request;
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.raw;
    }

    public List getExtensions() {
        return this.extensions;
    }
}
