package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class EarlyDataExtension extends Extension {
    private Long maxEarlyDataSize;

    public EarlyDataExtension() {
    }

    public EarlyDataExtension(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType) throws DecodeErrorException {
        int extensionHeader = parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.early_data.value, 0);
        if (handshakeType != TlsConstants.HandshakeType.new_session_ticket) {
            if (extensionHeader != 0) {
                throw new DecodeErrorException("invalid extension data length");
            }
        } else {
            if (extensionHeader == 4) {
                this.maxEarlyDataSize = Long.valueOf(((long) byteBuffer.getInt()) & 4294967295L);
                return;
            }
            throw new DecodeErrorException("invalid extension data length");
        }
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        int i = this.maxEarlyDataSize == null ? 0 : 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i + 4);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.early_data.value);
        byteBufferAllocate.putShort((short) i);
        Long l = this.maxEarlyDataSize;
        if (l != null) {
            byteBufferAllocate.putInt((int) l.longValue());
        }
        return byteBufferAllocate.array();
    }

    public long getMaxEarlyDataSize() {
        return this.maxEarlyDataSize.longValue();
    }

    public String toString() {
        String str;
        Long l = this.maxEarlyDataSize;
        if (l == null) {
            str = "(empty)";
        } else {
            str = "[" + l + "]";
        }
        return "EarlyDataExtension " + str;
    }
}
