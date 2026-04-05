package tech.kwik.core.packet;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface DatagramFilter {
    void processDatagram(ByteBuffer byteBuffer, PacketMetaData packetMetaData);
}
