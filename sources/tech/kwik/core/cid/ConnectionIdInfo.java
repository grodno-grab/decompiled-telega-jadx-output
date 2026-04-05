package tech.kwik.core.cid;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionIdInfo {
    private final byte[] connectionId;
    private ConnectionIdStatus connectionIdStatus;
    private final int sequenceNumber;
    private final byte[] statelessResetToken;

    ConnectionIdInfo(int i, byte[] bArr, ConnectionIdStatus connectionIdStatus) {
        this.sequenceNumber = i;
        this.connectionId = bArr;
        this.connectionIdStatus = connectionIdStatus;
        this.statelessResetToken = null;
    }

    ConnectionIdInfo(int i, byte[] bArr, ConnectionIdStatus connectionIdStatus, byte[] bArr2) {
        this.sequenceNumber = i;
        this.connectionId = bArr;
        this.connectionIdStatus = connectionIdStatus;
        this.statelessResetToken = bArr2;
    }

    public ConnectionIdInfo addStatelessResetToken(byte[] bArr) {
        return new ConnectionIdInfo(this.sequenceNumber, this.connectionId, this.connectionIdStatus, bArr);
    }

    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public byte[] getConnectionId() {
        return this.connectionId;
    }

    public ConnectionIdStatus getConnectionIdStatus() {
        return this.connectionIdStatus;
    }

    public byte[] getStatelessResetToken() {
        return this.statelessResetToken;
    }

    protected void setStatus(ConnectionIdStatus connectionIdStatus) {
        this.connectionIdStatus = connectionIdStatus;
    }
}
