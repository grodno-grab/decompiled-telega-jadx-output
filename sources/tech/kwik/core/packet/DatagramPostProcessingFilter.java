package tech.kwik.core.packet;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class DatagramPostProcessingFilter extends BaseDatagramFilter {
    private final Runnable postProcessingFunction;

    public DatagramPostProcessingFilter(Runnable runnable, DatagramFilter datagramFilter) {
        super(datagramFilter);
        this.postProcessingFunction = runnable;
    }

    @Override // tech.kwik.core.packet.DatagramFilter
    public void processDatagram(ByteBuffer byteBuffer, PacketMetaData packetMetaData) {
        next(byteBuffer, packetMetaData);
        this.postProcessingFunction.run();
    }
}
