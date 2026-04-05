package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import java.util.function.BiFunction;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.crypto.Aead;
import tech.kwik.core.crypto.ConnectionSecrets;
import tech.kwik.core.impl.InvalidPacketException;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.log.Logger;
import tech.kwik.core.log.NullLogger;

/* JADX INFO: loaded from: classes5.dex */
public class ClientRolePacketParser extends PacketParser {
    private volatile byte[] originalDestinationConnectionId;

    public ClientRolePacketParser(ConnectionSecrets connectionSecrets, VersionHolder versionHolder, int i, byte[] bArr, PacketFilter packetFilter, BiFunction biFunction, Logger logger) {
        super(connectionSecrets, versionHolder, i, packetFilter, biFunction, Role.Client, logger);
        this.originalDestinationConnectionId = bArr;
    }

    @Override // tech.kwik.core.packet.PacketParser
    protected Aead getAead(QuicPacket quicPacket, ByteBuffer byteBuffer) throws InvalidPacketException {
        if (quicPacket.getVersion().equals(this.quicVersion.getVersion())) {
            return this.connectionSecrets.getPeerAead(quicPacket.getEncryptionLevel());
        }
        if (quicPacket.getEncryptionLevel() == EncryptionLevel.App || quicPacket.getEncryptionLevel() == EncryptionLevel.Handshake) {
            this.log.warn("Dropping packet not using negotiated version");
            throw new InvalidPacketException("invalid version");
        }
        if (quicPacket.getEncryptionLevel() == EncryptionLevel.Initial) {
            this.log.info(String.format("Receiving packet with version %s, while connection version is %s", quicPacket.getVersion(), this.quicVersion));
            ConnectionSecrets connectionSecrets = new ConnectionSecrets(new VersionHolder(quicPacket.getVersion()), Role.Client, null, new NullLogger());
            connectionSecrets.computeInitialKeys(this.originalDestinationConnectionId);
            return connectionSecrets.getPeerAead(quicPacket.getEncryptionLevel());
        }
        this.log.warn("Dropping packet not using negotiated version");
        throw new InvalidPacketException("invalid version");
    }

    public void setOriginalDestinationConnectionId(byte[] bArr) {
        this.originalDestinationConnectionId = bArr;
    }
}
