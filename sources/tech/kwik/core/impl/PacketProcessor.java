package tech.kwik.core.impl;

import tech.kwik.core.packet.HandshakePacket;
import tech.kwik.core.packet.InitialPacket;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.RetryPacket;
import tech.kwik.core.packet.ShortHeaderPacket;
import tech.kwik.core.packet.VersionNegotiationPacket;
import tech.kwik.core.packet.ZeroRttPacket;

/* JADX INFO: loaded from: classes5.dex */
public interface PacketProcessor {

    public enum ProcessResult {
        Continue,
        Abort
    }

    ProcessResult process(HandshakePacket handshakePacket, PacketMetaData packetMetaData);

    ProcessResult process(InitialPacket initialPacket, PacketMetaData packetMetaData);

    ProcessResult process(RetryPacket retryPacket, PacketMetaData packetMetaData);

    ProcessResult process(ShortHeaderPacket shortHeaderPacket, PacketMetaData packetMetaData);

    ProcessResult process(VersionNegotiationPacket versionNegotiationPacket, PacketMetaData packetMetaData);

    ProcessResult process(ZeroRttPacket zeroRttPacket, PacketMetaData packetMetaData);
}
