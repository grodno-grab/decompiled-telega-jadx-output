package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.Version;

/* JADX INFO: loaded from: classes5.dex */
public class HandshakePacket extends LongHeaderPacket {
    private static int V1_type = 2;
    private static int V2_type = 3;

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected int estimateAdditionalFieldsLength() {
        return 0;
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected void generateAdditionalFields(ByteBuffer byteBuffer) {
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected void parseAdditionalFields(ByteBuffer byteBuffer) {
    }

    public static boolean isHandshake(int i, Version version) {
        return version.isV2() ? i == V2_type : i == V1_type;
    }

    public HandshakePacket(Version version) {
        super(version);
    }

    public HandshakePacket(Version version, byte[] bArr, byte[] bArr2, QuicFrame quicFrame) {
        super(version, bArr, bArr2, quicFrame);
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected byte getPacketType() {
        int i;
        if (this.quicVersion.isV2()) {
            i = V2_type;
        } else {
            i = V1_type;
        }
        return (byte) i;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public EncryptionLevel getEncryptionLevel() {
        return EncryptionLevel.Handshake;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PnSpace getPnSpace() {
        return PnSpace.Handshake;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData) {
        return packetProcessor.process(this, packetMetaData);
    }
}
