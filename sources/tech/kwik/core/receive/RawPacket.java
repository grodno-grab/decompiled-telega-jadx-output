package tech.kwik.core.receive;

import j$.time.Instant;
import java.net.DatagramPacket;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class RawPacket {
    private final ByteBuffer data;
    private final int number;
    private final DatagramPacket receivedPacket;
    private final Instant timeReceived;

    public RawPacket(DatagramPacket datagramPacket, Instant instant, int i) {
        this.receivedPacket = datagramPacket;
        this.timeReceived = instant;
        this.number = i;
        this.data = ByteBuffer.wrap(datagramPacket.getData(), 0, datagramPacket.getLength());
    }

    public Instant getTimeReceived() {
        return this.timeReceived;
    }

    public ByteBuffer getData() {
        return this.data;
    }

    public int getLength() {
        return this.data.limit();
    }
}
