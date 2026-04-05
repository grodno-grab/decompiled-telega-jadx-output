package tech.kwik.core.send;

/* JADX INFO: loaded from: classes5.dex */
public class PacketNumberGenerator {
    private long packetNumber;

    public long nextPacketNumber() {
        long j = this.packetNumber;
        this.packetNumber = 1 + j;
        return j;
    }

    public void restorePacketNumber() {
        this.packetNumber--;
    }
}
