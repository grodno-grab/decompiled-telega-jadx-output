package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.function.Function;
import java.util.stream.Collectors;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.Version;
import tech.kwik.core.util.Bytes;

/* JADX INFO: loaded from: classes5.dex */
public class InitialPacket extends LongHeaderPacket {
    private static int V1_type = 0;
    private static int V2_type = 1;
    private byte[] token;

    public static boolean isInitialType(int i, Version version) {
        return version.isV2() ? i == V2_type : i == V1_type;
    }

    public InitialPacket(Version version, byte[] bArr, byte[] bArr2, byte[] bArr3, QuicFrame quicFrame) {
        super(version, bArr, bArr2, quicFrame);
        this.token = bArr3;
    }

    public InitialPacket(Version version) {
        super(version);
        this.token = null;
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

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected void generateAdditionalFields(ByteBuffer byteBuffer) {
        byte[] bArr = this.token;
        if (bArr != null) {
            VariableLengthInteger.encode(bArr.length, byteBuffer);
            byteBuffer.put(this.token);
        } else {
            byteBuffer.put((byte) 0);
        }
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected int estimateAdditionalFieldsLength() {
        byte[] bArr = this.token;
        if (bArr == null) {
            return 1;
        }
        return 1 + bArr.length;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public EncryptionLevel getEncryptionLevel() {
        return EncryptionLevel.Initial;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PnSpace getPnSpace() {
        return PnSpace.Initial;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData) {
        return packetProcessor.process(this, packetMetaData);
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    protected void parseAdditionalFields(ByteBuffer byteBuffer) throws InvalidPacketException {
        try {
            long j = VariableLengthInteger.parseLong(byteBuffer);
            if (j > 0) {
                if (j <= byteBuffer.remaining()) {
                    byte[] bArr = new byte[(int) j];
                    this.token = bArr;
                    byteBuffer.get(bArr);
                    return;
                }
                throw new InvalidPacketException();
            }
        } catch (InvalidIntegerEncodingException unused) {
            throw new InvalidPacketException();
        }
    }

    public byte[] getToken() {
        return this.token;
    }

    @Override // tech.kwik.core.packet.LongHeaderPacket
    public String toString() {
        String str = this.isProbe ? "P" : "";
        char cCharAt = getEncryptionLevel().name().charAt(0);
        long j = this.packetNumber;
        String strValueOf = j >= 0 ? Long.valueOf(j) : ".";
        int i = this.packetSize;
        Object objValueOf = i >= 0 ? Integer.valueOf(i) : ".";
        int size = this.frames.size();
        byte[] bArr = this.token;
        return "Packet " + str + cCharAt + "|" + strValueOf + "|L|" + objValueOf + "|" + size + "  Token=" + (bArr != null ? Bytes.bytesToHex(bArr) : "[]") + " " + ((String) this.frames.stream().map(new Function() { // from class: tech.kwik.core.packet.InitialPacket$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((QuicFrame) obj).toString();
            }
        }).collect(Collectors.joining(" ")));
    }
}
