package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class SupportedVersionsExtension extends Extension {
    private final TlsConstants.HandshakeType handshakeType;
    private short tlsVersion;

    public SupportedVersionsExtension(TlsConstants.HandshakeType handshakeType) {
        this.handshakeType = handshakeType;
        this.tlsVersion = (short) 772;
    }

    public SupportedVersionsExtension(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType) throws DecodeErrorException {
        this.handshakeType = handshakeType;
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.supported_versions, 2);
        if (handshakeType == TlsConstants.HandshakeType.client_hello) {
            int i = byteBuffer.get() & 255;
            if (i % 2 != 0 || extensionHeader != i + 1) {
                throw new DecodeErrorException("invalid versions length");
            }
            for (int i2 = 0; i2 < i; i2 += 2) {
                short s = byteBuffer.getShort();
                if (s == 772 || this.tlsVersion == 0) {
                    this.tlsVersion = s;
                }
            }
            return;
        }
        if (handshakeType != TlsConstants.HandshakeType.server_hello) {
            throw new IllegalArgumentException();
        }
        if (extensionHeader != 2) {
            throw new DecodeErrorException("Incorrect extension length");
        }
        this.tlsVersion = byteBuffer.getShort();
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        TlsConstants.HandshakeType handshakeType = this.handshakeType;
        TlsConstants.HandshakeType handshakeType2 = TlsConstants.HandshakeType.client_hello;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(handshakeType.equals(handshakeType2) ? 7 : 6);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.supported_versions.value);
        if (this.handshakeType.equals(handshakeType2)) {
            byteBufferAllocate.putShort((short) 3);
            byteBufferAllocate.put((byte) 2);
            byteBufferAllocate.put(new byte[]{3, 4});
        } else {
            byteBufferAllocate.putShort((short) 2);
            byteBufferAllocate.put(new byte[]{3, 4});
        }
        return byteBufferAllocate.array();
    }

    public short getTlsVersion() {
        return this.tlsVersion;
    }
}
