package tech.kwik.agent15.handshake;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class CertificateVerifyMessage extends HandshakeMessage {
    private byte[] raw;
    private byte[] signature;
    private TlsConstants.SignatureScheme signatureScheme;

    public CertificateVerifyMessage(TlsConstants.SignatureScheme signatureScheme, byte[] bArr) {
        this.signatureScheme = signatureScheme;
        this.signature = bArr;
        serialize();
    }

    public CertificateVerifyMessage() {
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.certificate_verify;
    }

    public CertificateVerifyMessage parse(ByteBuffer byteBuffer, int i) throws DecodeErrorException {
        int iPosition = byteBuffer.position();
        int handshakeHeader = parseHandshakeHeader(byteBuffer, TlsConstants.HandshakeType.certificate_verify, 9);
        try {
            this.signatureScheme = (TlsConstants.SignatureScheme) TlsConstants.decodeSignatureScheme(byteBuffer.getShort()).orElse(null);
            byte[] bArr = new byte[byteBuffer.getShort() & 65535];
            this.signature = bArr;
            byteBuffer.get(bArr);
            if (byteBuffer.position() - iPosition != handshakeHeader + 4) {
                throw new DecodeErrorException("Incorrect message length");
            }
            this.raw = new byte[i];
            byteBuffer.get(this.raw);
            return this;
        } catch (BufferUnderflowException unused) {
            throw new DecodeErrorException("message underflow");
        }
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.raw;
    }

    private void serialize() {
        int length = this.signature.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
        byteBufferAllocate.putInt((TlsConstants.HandshakeType.certificate_verify.value << 24) | (length + 4));
        byteBufferAllocate.putShort(this.signatureScheme.value);
        byteBufferAllocate.putShort((short) length);
        byteBufferAllocate.put(this.signature);
        this.raw = byteBufferAllocate.array();
    }

    public TlsConstants.SignatureScheme getSignatureScheme() {
        return this.signatureScheme;
    }

    public byte[] getSignature() {
        return this.signature;
    }
}
