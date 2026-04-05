package tech.kwik.core.ack;

import j$.time.Instant;
import java.util.Arrays;
import java.util.function.Consumer;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.impl.FrameReceivedListener;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.send.NullAckGenerator;
import tech.kwik.core.send.Sender;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalAckGenerator implements FrameReceivedListener {
    private AckGenerator[] ackGenerators = new AckGenerator[PnSpace.values().length];

    public GlobalAckGenerator(final Sender sender) {
        Arrays.stream(PnSpace.values()).forEach(new Consumer() { // from class: tech.kwik.core.ack.GlobalAckGenerator$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$new$0(sender, (PnSpace) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Sender sender, PnSpace pnSpace) {
        this.ackGenerators[pnSpace.ordinal()] = new AckGenerator(pnSpace, sender);
    }

    public void packetReceived(QuicPacket quicPacket) {
        if (quicPacket.canBeAcked()) {
            this.ackGenerators[quicPacket.getPnSpace().ordinal()].packetReceived(quicPacket);
        }
    }

    @Override // tech.kwik.core.impl.FrameReceivedListener
    public void received(AckFrame ackFrame, PnSpace pnSpace, Instant instant) {
        this.ackGenerators[pnSpace.ordinal()].process(ackFrame);
    }

    public AckGenerator getAckGenerator(PnSpace pnSpace) {
        return this.ackGenerators[pnSpace.ordinal()];
    }

    public void discard(PnSpace pnSpace) {
        this.ackGenerators[pnSpace.ordinal()] = new NullAckGenerator();
    }
}
