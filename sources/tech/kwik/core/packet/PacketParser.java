package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.function.BiFunction;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.crypto.ConnectionSecrets;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.Version;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PacketParser {
    protected final int cidLength;
    protected ConnectionSecrets connectionSecrets;
    private BiFunction handleUnprotectPacketFailureFunction;
    protected long[] largestPacketNumber;
    protected Logger log;
    protected PacketFilter processorChain;
    protected VersionHolder quicVersion;
    private final Role role;

    protected abstract Aead getAead(QuicPacket quicPacket, ByteBuffer byteBuffer);

    public PacketParser(ConnectionSecrets connectionSecrets, VersionHolder versionHolder, int i, PacketFilter packetFilter, BiFunction biFunction, Role role, Logger logger) {
        this.connectionSecrets = connectionSecrets;
        this.quicVersion = versionHolder;
        this.cidLength = i;
        this.processorChain = packetFilter;
        if (biFunction != null) {
            this.handleUnprotectPacketFailureFunction = biFunction;
        } else {
            this.handleUnprotectPacketFailureFunction = new BiFunction() { // from class: tech.kwik.core.packet.PacketParser$$ExternalSyntheticLambda0
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return PacketParser.lambda$new$0((ByteBuffer) obj, (Exception) obj2);
                }
            };
        }
        this.role = role;
        this.log = logger;
        this.largestPacketNumber = new long[PnSpace.values().length];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$new$0(ByteBuffer byteBuffer, Exception exc) {
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parseAndProcessPackets(java.nio.ByteBuffer r8, tech.kwik.core.packet.PacketMetaData r9) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.kwik.core.packet.PacketParser.parseAndProcessPackets(java.nio.ByteBuffer, tech.kwik.core.packet.PacketMetaData):void");
    }

    public QuicPacket parsePacket(ByteBuffer byteBuffer) throws InvalidPacketException {
        QuicPacket shortHeaderPacket;
        if (byteBuffer.remaining() < 2) {
            throw new InvalidPacketException("packet too short to be valid QUIC packet");
        }
        byte b = byteBuffer.get();
        if ((b & 64) != 64) {
            throw new InvalidPacketException();
        }
        if ((b & 128) == 128) {
            shortHeaderPacket = createLongHeaderPacket(b, byteBuffer);
        } else {
            shortHeaderPacket = new ShortHeaderPacket(this.quicVersion.getVersion());
        }
        if (shortHeaderPacket.getEncryptionLevel() != null) {
            shortHeaderPacket.parse(byteBuffer, getAead(shortHeaderPacket, byteBuffer), shortHeaderPacket.getPnSpace() != null ? this.largestPacketNumber[shortHeaderPacket.getPnSpace().ordinal()] : 0L, this.log, this.cidLength);
        } else {
            shortHeaderPacket.parse(byteBuffer, null, 0L, this.log, 0);
        }
        if (shortHeaderPacket.getPacketNumber() != null && shortHeaderPacket.getPacketNumber().longValue() > this.largestPacketNumber[shortHeaderPacket.getPnSpace().ordinal()]) {
            this.largestPacketNumber[shortHeaderPacket.getPnSpace().ordinal()] = shortHeaderPacket.getPacketNumber().longValue();
        }
        return shortHeaderPacket;
    }

    private QuicPacket createLongHeaderPacket(byte b, ByteBuffer byteBuffer) throws InvalidPacketException {
        if (byteBuffer.remaining() + 1 < 7) {
            throw new InvalidPacketException("packet too short to be valid QUIC long header packet");
        }
        int i = (b & 48) >> 4;
        Version version = new Version(byteBuffer.getInt());
        Version version2 = this.quicVersion.getVersion();
        if (version.isZero()) {
            return new VersionNegotiationPacket(version2);
        }
        if (InitialPacket.isInitialType(i, version)) {
            return new InitialPacket(version);
        }
        if (RetryPacket.isRetry(i, version)) {
            return new RetryPacket(version2);
        }
        if (HandshakePacket.isHandshake(i, version)) {
            return new HandshakePacket(version2);
        }
        if (ZeroRttPacket.isZeroRTT(i, version)) {
            if (this.role == Role.Client) {
                throw new InvalidPacketException();
            }
            return new ZeroRttPacket(version);
        }
        throw new RuntimeException();
    }
}
