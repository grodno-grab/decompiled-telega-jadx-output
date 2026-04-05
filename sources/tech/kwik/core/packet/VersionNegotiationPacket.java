package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.msgpack.core.MessagePack;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.impl.ImplementationError;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.NotYetImplementedException;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class VersionNegotiationPacket extends QuicPacket {
    private static int MIN_PACKET_LENGTH = 11;
    private static Random random = new Random();
    private int packetSize;
    private List serverSupportedVersions = new ArrayList();
    private byte[] sourceConnectionId;

    @Override // tech.kwik.core.packet.QuicPacket
    public boolean canBeAcked() {
        return false;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public EncryptionLevel getEncryptionLevel() {
        return null;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public Long getPacketNumber() {
        return null;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PnSpace getPnSpace() {
        return null;
    }

    public VersionNegotiationPacket(Version version) {
        this.quicVersion = version;
    }

    public List getServerSupportedVersions() {
        return this.serverSupportedVersions;
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public void parse(ByteBuffer byteBuffer, Aead aead, long j, Logger logger, int i) throws InvalidPacketException {
        logger.debug("Parsing VersionNegotationPacket");
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        if (iLimit < MIN_PACKET_LENGTH) {
            throw new InvalidPacketException();
        }
        byteBuffer.get();
        if (byteBuffer.getInt() != 0) {
            throw new ImplementationError();
        }
        int i2 = byteBuffer.get() & 255;
        if (iLimit < MIN_PACKET_LENGTH + i2) {
            throw new InvalidPacketException();
        }
        byte[] bArr = new byte[i2];
        this.destinationConnectionId = bArr;
        byteBuffer.get(bArr);
        int i3 = byteBuffer.get() & 255;
        if (iLimit < MIN_PACKET_LENGTH + i2 + i3) {
            throw new InvalidPacketException();
        }
        byte[] bArr2 = new byte[i3];
        this.sourceConnectionId = bArr2;
        byteBuffer.get(bArr2);
        logger.debug("Destination connection id", this.destinationConnectionId);
        logger.debug("Source connection id", this.sourceConnectionId);
        while (byteBuffer.remaining() >= 4) {
            Version version = Version.parse(byteBuffer.getInt());
            this.serverSupportedVersions.add(version);
            logger.debug("Server supports version " + version);
        }
        this.packetSize = byteBuffer.limit();
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public int estimateLength(int i) {
        throw new NotYetImplementedException();
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public byte[] generatePacketBytes(Aead aead) {
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.destinationConnectionId.length + 7 + this.sourceConnectionId.length + (this.serverSupportedVersions.size() * 4));
        byteBufferAllocate.put((byte) (((byte) random.nextInt(256)) | MessagePack.Code.NIL));
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.put((byte) this.destinationConnectionId.length);
        byteBufferAllocate.put(this.destinationConnectionId);
        byteBufferAllocate.put((byte) this.sourceConnectionId.length);
        byteBufferAllocate.put(this.sourceConnectionId);
        this.serverSupportedVersions.forEach(new Consumer() { // from class: tech.kwik.core.packet.VersionNegotiationPacket$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                VersionNegotiationPacket.lambda$generatePacketBytes$0(byteBufferAllocate, (Version) obj);
            }
        });
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$generatePacketBytes$0(ByteBuffer byteBuffer, Version version) {
        byteBuffer.put(version.getBytes());
    }

    @Override // tech.kwik.core.packet.QuicPacket
    public PacketProcessor.ProcessResult accept(PacketProcessor packetProcessor, PacketMetaData packetMetaData) {
        return packetProcessor.process(this, packetMetaData);
    }

    public String toString() {
        int i = this.packetSize;
        return "Packet V|-|V|" + (i >= 0 ? Integer.valueOf(i) : ".") + "|0  " + ((String) this.serverSupportedVersions.stream().map(new Function() { // from class: tech.kwik.core.packet.VersionNegotiationPacket$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Version) obj).toString();
            }
        }).collect(Collectors.joining(", ")));
    }
}
