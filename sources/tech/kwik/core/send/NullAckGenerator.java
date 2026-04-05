package tech.kwik.core.send;

import tech.kwik.core.ack.AckGenerator;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class NullAckGenerator extends AckGenerator {
    public NullAckGenerator() {
        super(null, null);
    }

    @Override // tech.kwik.core.ack.AckGenerator
    public synchronized boolean hasAckToSend() {
        return false;
    }

    @Override // tech.kwik.core.ack.AckGenerator
    public synchronized boolean hasNewAckToSend() {
        return false;
    }

    @Override // tech.kwik.core.ack.AckGenerator
    public synchronized void packetReceived(QuicPacket quicPacket) {
    }

    @Override // tech.kwik.core.ack.AckGenerator
    public synchronized void process(QuicFrame quicFrame) {
    }
}
