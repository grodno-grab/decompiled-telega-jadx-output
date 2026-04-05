package tech.kwik.core.packet;

import tech.kwik.core.log.Logger;
import tech.kwik.core.log.NullLogger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BasePacketFilter implements PacketFilter {
    private final Logger log;
    private final PacketFilter next;

    public BasePacketFilter(PacketFilter packetFilter) {
        this.next = packetFilter;
        this.log = new NullLogger();
    }

    public BasePacketFilter(PacketFilter packetFilter, Logger logger) {
        this.next = packetFilter;
        this.log = logger == null ? new NullLogger() : logger;
    }

    public void next(QuicPacket quicPacket, PacketMetaData packetMetaData) {
        this.next.processPacket(quicPacket, packetMetaData);
    }

    protected void discard(QuicPacket quicPacket, String str) {
        logger().debug("Discarding packet " + quicPacket + ": " + str);
    }

    protected Logger logger() {
        return this.log;
    }
}
