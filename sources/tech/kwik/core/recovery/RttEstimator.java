package tech.kwik.core.recovery;

import j$.time.Duration;
import j$.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import org.telegram.tgnet.ConnectionsManager;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class RttEstimator {
    private volatile int initialRtt;
    private volatile int latestRtt;
    private final Logger log;
    private volatile int maxAckDelay;
    private volatile int minRtt;
    private volatile int rttVar;
    private volatile int smoothedRtt;

    public RttEstimator(Logger logger) {
        this.minRtt = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.smoothedRtt = -1;
        this.rttVar = -1;
        this.log = logger;
        this.initialRtt = 500;
        this.maxAckDelay = 25;
    }

    public RttEstimator(Logger logger, int i) {
        this.minRtt = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.smoothedRtt = -1;
        this.rttVar = -1;
        this.log = logger;
        this.initialRtt = i;
    }

    public void addSample(Instant instant, Instant instant2, int i) {
        if (instant.isBefore(instant2)) {
            this.log.error("Receiving negative rtt estimate: sent=" + instant2 + ", received=" + instant);
            return;
        }
        if (i > this.maxAckDelay) {
            i = this.maxAckDelay;
        }
        int i2 = this.smoothedRtt;
        int millis = (int) Duration.between(instant2, instant).toMillis();
        if (millis < this.minRtt) {
            this.minRtt = millis;
        }
        if (millis >= this.minRtt + i) {
            millis -= i;
        }
        this.latestRtt = millis;
        if (this.smoothedRtt == -1) {
            this.smoothedRtt = millis;
            this.rttVar = millis / 2;
        } else {
            this.rttVar = (((this.rttVar * 3) + Math.abs(this.smoothedRtt - millis)) + 2) / 4;
            this.smoothedRtt = (((this.smoothedRtt * 7) + millis) + 4) / 8;
        }
        this.log.debug("RTT: " + i2 + " + " + millis + " -> " + this.smoothedRtt);
    }

    public int getSmoothedRtt() {
        if (this.smoothedRtt == -1) {
            return this.initialRtt;
        }
        return this.smoothedRtt;
    }

    public int getRttVar() {
        if (this.rttVar == -1) {
            return this.initialRtt / 4;
        }
        return this.rttVar;
    }

    public void ackReceived(final AckFrame ackFrame, Instant instant, List list) {
        Optional optionalFindFirst = list.stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.RttEstimator$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RttEstimator.lambda$ackReceived$0(ackFrame, (PacketStatus) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent() && list.stream().anyMatch(new Predicate() { // from class: tech.kwik.core.recovery.RttEstimator$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RttEstimator.lambda$ackReceived$1((PacketStatus) obj);
            }
        })) {
            addSample(instant, ((PacketStatus) optionalFindFirst.get()).timeSent(), ackFrame.getAckDelay());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$ackReceived$0(AckFrame ackFrame, PacketStatus packetStatus) {
        return packetStatus.packet().getPacketNumber().longValue() == ackFrame.getLargestAcknowledged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$ackReceived$1(PacketStatus packetStatus) {
        return packetStatus.packet().isAckEliciting();
    }

    public int getLatestRtt() {
        return this.latestRtt;
    }

    public void setMaxAckDelay(int i) {
        this.maxAckDelay = i;
    }
}
