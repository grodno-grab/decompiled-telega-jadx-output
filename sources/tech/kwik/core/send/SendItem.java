package tech.kwik.core.send;

import java.util.function.Consumer;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class SendItem {
    protected static final Consumer EMPTY_CALLBACK = new Consumer() { // from class: tech.kwik.core.send.SendItem$$ExternalSyntheticLambda0
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            SendItem.lambda$static$0((QuicPacket) obj);
        }
    };
    private final QuicPacket packet;
    private final Consumer packetLostCallback;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(QuicPacket quicPacket) {
    }

    public SendItem(QuicPacket quicPacket) {
        this.packet = quicPacket;
        this.packetLostCallback = EMPTY_CALLBACK;
    }

    public SendItem(QuicPacket quicPacket, Consumer consumer) {
        if (quicPacket == null || consumer == null) {
            throw new IllegalArgumentException();
        }
        this.packet = quicPacket;
        this.packetLostCallback = consumer;
    }

    public QuicPacket getPacket() {
        return this.packet;
    }

    public Consumer getPacketLostCallback() {
        return this.packetLostCallback;
    }

    public String toString() {
        return this.packet.toString();
    }
}
