package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import tech.kwik.agent15.alert.DecodeErrorException;

/* JADX INFO: loaded from: classes5.dex */
public class UnknownExtension extends Extension {
    private byte[] data;
    private int type;

    public UnknownExtension parse(ByteBuffer byteBuffer) throws DecodeErrorException {
        if (byteBuffer.remaining() < 4) {
            throw new DecodeErrorException("Extension must be at least 4 bytes long");
        }
        this.type = byteBuffer.getShort() & 65535;
        int i = byteBuffer.getShort() & 65535;
        if (byteBuffer.remaining() < i) {
            throw new DecodeErrorException("Invalid extension length");
        }
        byte[] bArr = new byte[i + 4];
        this.data = bArr;
        byteBuffer.get(bArr);
        return this;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        return new byte[0];
    }
}
