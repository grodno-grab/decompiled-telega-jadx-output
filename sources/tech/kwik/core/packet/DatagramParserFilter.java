package tech.kwik.core.packet;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class DatagramParserFilter implements DatagramFilter {
    private final PacketParser packetParser;

    public DatagramParserFilter(PacketParser packetParser) {
        this.packetParser = packetParser;
    }

    @Override // tech.kwik.core.packet.DatagramFilter
    public void processDatagram(ByteBuffer byteBuffer, PacketMetaData packetMetaData) {
        this.packetParser.parseAndProcessPackets(byteBuffer, packetMetaData);
    }
}
