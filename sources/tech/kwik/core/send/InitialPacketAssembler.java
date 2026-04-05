package tech.kwik.core.send;

import java.util.Optional;
import tech.kwik.core.ack.AckGenerator;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.packet.InitialPacket;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class InitialPacketAssembler extends PacketAssembler {
    protected byte[] initialToken;

    public InitialPacketAssembler(VersionHolder versionHolder, SendRequestQueue sendRequestQueue, AckGenerator ackGenerator) {
        super(versionHolder, EncryptionLevel.Initial, sendRequestQueue, ackGenerator);
    }

    @Override // tech.kwik.core.send.PacketAssembler
    Optional assemble(int i, int i2, byte[] bArr, byte[] bArr2) {
        if (i2 < 1200) {
            return Optional.empty();
        }
        return super.assemble(i, i2, bArr, bArr2);
    }

    @Override // tech.kwik.core.send.PacketAssembler
    protected QuicPacket createPacket(byte[] bArr, byte[] bArr2) {
        InitialPacket initialPacket = new InitialPacket(this.quicVersion.getVersion(), bArr, bArr2, this.initialToken, null);
        initialPacket.setPacketNumber(nextPacketNumber());
        return initialPacket;
    }

    public void setInitialToken(byte[] bArr) {
        this.initialToken = bArr;
    }
}
