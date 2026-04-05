package tech.kwik.core.packet;

import j$.time.Instant;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public class PacketMetaData {
    private final int datagramNumber;
    private final boolean moreDataInDatagram;
    private final InetSocketAddress sourceAddress;
    private final Instant timeReceived;

    public PacketMetaData(Instant instant, InetSocketAddress inetSocketAddress, int i) {
        this.timeReceived = instant;
        this.sourceAddress = inetSocketAddress;
        this.datagramNumber = i;
        this.moreDataInDatagram = false;
    }

    public PacketMetaData(PacketMetaData packetMetaData, boolean z) {
        this.timeReceived = packetMetaData.timeReceived;
        this.sourceAddress = packetMetaData.sourceAddress;
        this.datagramNumber = packetMetaData.datagramNumber;
        this.moreDataInDatagram = z;
    }

    public Instant timeReceived() {
        return this.timeReceived;
    }

    public boolean moreDataInDatagram() {
        return this.moreDataInDatagram;
    }

    public int datagramNumber() {
        return this.datagramNumber;
    }
}
