package tech.kwik.core.cc;

import j$.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketInfo;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class NewRenoCongestionController extends AbstractCongestionController implements CongestionController {
    private Instant congestionRecoveryStartTime;
    protected int kLossReductionFactor;
    protected long kMaxDatagramSize;
    protected int kMinimumWindow;
    private long slowStartThreshold;

    public enum Mode {
        SlowStart,
        CongestionAvoidance
    }

    public NewRenoCongestionController(Logger logger, CongestionControlEventListener congestionControlEventListener) {
        super(logger, congestionControlEventListener);
        this.kLossReductionFactor = 2;
        this.kMinimumWindow = 2400;
        this.kMaxDatagramSize = 1200L;
        this.slowStartThreshold = Long.MAX_VALUE;
        this.congestionRecoveryStartTime = Instant.MIN;
    }

    @Override // tech.kwik.core.cc.AbstractCongestionController, tech.kwik.core.cc.CongestionController
    public synchronized void registerInFlight(QuicPacket quicPacket) {
        super.registerInFlight(quicPacket);
    }

    @Override // tech.kwik.core.cc.AbstractCongestionController, tech.kwik.core.cc.CongestionController
    public synchronized void registerAcked(List list) {
        boolean z = this.congestionWindow - this.bytesInFlight <= ((long) 3);
        long j = this.bytesInFlight;
        super.registerAcked(list);
        Stream map = list.stream().filter(new Predicate() { // from class: tech.kwik.core.cc.NewRenoCongestionController$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$registerAcked$0((PacketInfo) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.cc.NewRenoCongestionController$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PacketInfo) obj).packet();
            }
        });
        if (z) {
            long j2 = this.congestionWindow;
            map.forEach(new Consumer() { // from class: tech.kwik.core.cc.NewRenoCongestionController$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$registerAcked$2((QuicPacket) obj);
                }
            });
            if (this.congestionWindow != j2) {
                this.log.cc("Cwnd(+): " + this.congestionWindow + " (" + getMode() + "); inflight: " + j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$registerAcked$0(PacketInfo packetInfo) {
        return packetInfo.timeSent().isAfter(this.congestionRecoveryStartTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerAcked$2(QuicPacket quicPacket) {
        if (this.congestionWindow < this.slowStartThreshold) {
            this.congestionWindow += (long) quicPacket.getSize();
        } else {
            this.congestionWindow += (this.kMaxDatagramSize * ((long) quicPacket.getSize())) / this.congestionWindow;
        }
    }

    @Override // tech.kwik.core.cc.AbstractCongestionController, tech.kwik.core.cc.CongestionController
    public void registerLost(List list) {
        super.registerLost(list);
        if (!list.isEmpty()) {
            fireCongestionEvent(((PacketInfo) list.stream().max(new Comparator() { // from class: tech.kwik.core.cc.NewRenoCongestionController$$ExternalSyntheticLambda3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return NewRenoCongestionController.lambda$registerLost$3((PacketInfo) obj, (PacketInfo) obj2);
                }
            }).get()).timeSent());
        }
        this.log.getQLog().emitCongestionControlMetrics(this.congestionWindow, this.bytesInFlight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$registerLost$3(PacketInfo packetInfo, PacketInfo packetInfo2) {
        return packetInfo.packet().getPacketNumber().compareTo(packetInfo2.packet().getPacketNumber());
    }

    private void fireCongestionEvent(Instant instant) {
        if (instant.isAfter(this.congestionRecoveryStartTime)) {
            this.congestionRecoveryStartTime = Instant.now();
            this.congestionWindow /= (long) this.kLossReductionFactor;
            long j = this.congestionWindow;
            int i = this.kMinimumWindow;
            if (j < i) {
                this.congestionWindow = i;
            }
            this.log.cc("Cwnd(-): " + this.congestionWindow + "; inflight: " + this.bytesInFlight);
            this.slowStartThreshold = this.congestionWindow;
        }
    }

    public Mode getMode() {
        if (this.congestionWindow < this.slowStartThreshold) {
            return Mode.SlowStart;
        }
        return Mode.CongestionAvoidance;
    }
}
