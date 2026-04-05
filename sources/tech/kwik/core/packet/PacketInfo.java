package tech.kwik.core.packet;

import j$.time.Instant;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PacketInfo {
    final Consumer lostPacketCallback;
    final QuicPacket packet;
    final Instant timeSent;

    public PacketInfo(Instant instant, QuicPacket quicPacket, Consumer consumer) {
        this.timeSent = instant;
        this.packet = quicPacket;
        this.lostPacketCallback = consumer;
    }

    public Instant timeSent() {
        return this.timeSent;
    }

    public QuicPacket packet() {
        return this.packet;
    }

    public Consumer lostPacketCallback() {
        return this.lostPacketCallback;
    }
}
