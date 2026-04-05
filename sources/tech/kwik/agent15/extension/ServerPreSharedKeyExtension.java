package tech.kwik.agent15.extension;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class ServerPreSharedKeyExtension extends PreSharedKeyExtension {
    private int selectedIdentity;

    public ServerPreSharedKeyExtension parse(ByteBuffer byteBuffer) {
        parseExtensionHeader(byteBuffer, TlsConstants.ExtensionType.pre_shared_key, 2);
        this.selectedIdentity = byteBuffer.getShort();
        return this;
    }

    @Override // tech.kwik.agent15.extension.Extension
    public byte[] getBytes() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.putShort(TlsConstants.ExtensionType.pre_shared_key.value);
        byteBufferAllocate.putShort((short) 2);
        byteBufferAllocate.putShort((short) this.selectedIdentity);
        return byteBufferAllocate.array();
    }

    public int getSelectedIdentity() {
        return this.selectedIdentity;
    }
}
