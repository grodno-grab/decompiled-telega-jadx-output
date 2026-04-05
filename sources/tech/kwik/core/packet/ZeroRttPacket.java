package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.function.Function;
import java.util.stream.Collectors;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.Version;

/* JADX INFO: loaded from: classes5.dex */
public class ZeroRttPacket extends LongHeaderPacket {
    private static int V1_type = 1;
    private static int V2_type = 2;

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

    public static boolean isZeroRTT(int i, Version version) {
        return version.isV2() ? i == V2_type : i == V1_type;
    }

    public ZeroRttPacket(Version version) {
        super(version);
    }

    public ZeroRttPacket(Version version, byte[] bArr, byte[] bArr2, QuicFrame quicFrame) {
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
        return EncryptionLevel.ZeroRTT;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PnSpace getPnSpace() {
        return PnSpace.App;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData) {
        return packetProcessor.process(this, packetMetaData);
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    public String toString() {
        char cCharAt = getEncryptionLevel().name().charAt(0);
        long j = this.packetNumber;
        String strValueOf = j >= 0 ? Long.valueOf(j) : ".";
        int i = this.packetSize;
        return "Packet " + cCharAt + "|" + strValueOf + "|Z|" + (i >= 0 ? Integer.valueOf(i) : ".") + "|" + this.frames.size() + "  " + ((String) this.frames.stream().map(new Function() { // from class: tech.kwik.core.packet.ZeroRttPacket$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((QuicFrame) obj).toString();
            }
        }).collect(Collectors.joining(" ")));
    }
}
