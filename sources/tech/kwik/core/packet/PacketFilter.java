package tech.kwik.core.packet;

/* JADX INFO: loaded from: classes5.dex */
public interface PacketFilter {
    void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData);
}
