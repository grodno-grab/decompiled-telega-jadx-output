package tech.kwik.core.packet;

import java.nio.ByteBuffer;
import tech.kwik.core.log.Logger;
import tech.kwik.core.log.NullLogger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseDatagramFilter implements DatagramFilter {
    private final Logger log = new NullLogger();
    private final DatagramFilter next;

    public BaseDatagramFilter(DatagramFilter datagramFilter) {
        this.next = datagramFilter;
    }

    public void next(ByteBuffer byteBuffer, PacketMetaData packetMetaData) {
        this.next.processDatagram(byteBuffer, packetMetaData);
    }
}
