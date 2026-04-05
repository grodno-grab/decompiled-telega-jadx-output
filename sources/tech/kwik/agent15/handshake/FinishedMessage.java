package tech.kwik.agent15.handshake;

import java.nio.ByteBuffer;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class FinishedMessage extends HandshakeMessage {
    private byte[] raw;
    private byte[] verifyData;

    public FinishedMessage(byte[] bArr) {
        this.verifyData = bArr;
        serialize();
    }

    public FinishedMessage() {
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public TlsConstants.HandshakeType getType() {
        return TlsConstants.HandshakeType.finished;
    }

    public FinishedMessage parse(ByteBuffer byteBuffer, int i) {
        Logger.debug("Got Finished message (" + i + " bytes)");
        byte[] bArr = new byte[parseHandshakeHeader(byteBuffer, TlsConstants.HandshakeType.finished, 36)];
        this.verifyData = bArr;
        byteBuffer.get(bArr);
        byte[] bArr2 = new byte[i];
        this.raw = bArr2;
        byteBuffer.get(bArr2);
        return this;
    }

    private void serialize() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.verifyData.length + 4);
        byteBufferAllocate.putInt((TlsConstants.HandshakeType.finished.value << 24) | this.verifyData.length);
        byteBufferAllocate.put(this.verifyData);
        this.raw = byteBufferAllocate.array();
    }

    @Override // tech.kwik.agent15.handshake.HandshakeMessage
    public byte[] getBytes() {
        return this.raw;
    }

    public byte[] getVerifyData() {
        return this.verifyData;
    }
}
