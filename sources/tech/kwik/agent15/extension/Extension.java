package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Extension {
    public abstract byte[] getBytes();

    protected int parseExtensionHeader(ByteBuffer byteBuffer, TlsConstants.ExtensionType extensionType, int i) {
        return parseExtensionHeader(byteBuffer, extensionType.value, i);
    }

    protected int parseExtensionHeader(ByteBuffer byteBuffer, int i, int i2) throws DecodeErrorException {
        if (byteBuffer.limit() - byteBuffer.position() < 4) {
            throw new DecodeErrorException("extension underflow");
        }
        if ((byteBuffer.getShort() & 65535) != i) {
            throw new IllegalStateException();
        }
        int i3 = byteBuffer.getShort() & 65535;
        if (i3 < i2) {
            throw new DecodeErrorException(getClass().getSimpleName() + " can't be less than " + i2 + " bytes");
        }
        if (byteBuffer.limit() - byteBuffer.position() >= i3) {
            return i3;
        }
        throw new DecodeErrorException("extension underflow");
    }
}
