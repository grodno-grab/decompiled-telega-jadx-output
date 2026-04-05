package tech.kwik.core.cc;

import java.util.List;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketInfo;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractCongestionController implements CongestionController {
    protected volatile long bytesInFlight;
    protected volatile long congestionWindow = 12000;
    protected final CongestionControlEventListener eventListener;
    protected final Logger log;

    public AbstractCongestionController(Logger logger, CongestionControlEventListener congestionControlEventListener) {
        this.log = logger;
        this.eventListener = congestionControlEventListener;
    }

    @Override // tech.kwik.core.cc.CongestionController
    public synchronized void registerInFlight(QuicPacket quicPacket) {
        if (!quicPacket.isAckOnly()) {
            this.bytesInFlight += (long) quicPacket.getSize();
            this.eventListener.bytesInFlightIncreased(this.bytesInFlight);
            this.log.debug("Bytes in flight increased to " + this.bytesInFlight);
            if (this.bytesInFlight > this.congestionWindow) {
                this.log.cc("Bytes in flight exceeds congestion window: " + this.bytesInFlight + " > " + this.congestionWindow);
            }
        }
    }

    @Override // tech.kwik.core.cc.CongestionController
    public synchronized void registerAcked(List list) {
        int iSum = list.stream().map(new Function() { // from class: tech.kwik.core.cc.AbstractCongestionController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PacketInfo) obj).packet();
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.core.cc.AbstractCongestionController$$ExternalSyntheticLambda3
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((QuicPacket) obj).getSize();
            }
        }).sum();
        if (iSum > 0) {
            this.bytesInFlight -= (long) iSum;
            this.eventListener.bytesInFlightDecreased(this.bytesInFlight);
            checkBytesInFlight();
            this.log.debug("Bytes in flight decreased to " + this.bytesInFlight + " (" + list.size() + " packets acked)");
        }
    }

    @Override // tech.kwik.core.cc.CongestionController
    public synchronized void registerLost(List list) {
        long jSum = list.stream().map(new Function() { // from class: tech.kwik.core.cc.AbstractCongestionController$$ExternalSyntheticLambda4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PacketInfo) obj).packet();
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.core.cc.AbstractCongestionController$$ExternalSyntheticLambda5
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((QuicPacket) obj).getSize();
            }
        }).sum();
        this.bytesInFlight -= jSum;
        this.eventListener.bytesInFlightDecreased(this.bytesInFlight);
        if (jSum > 0) {
            checkBytesInFlight();
            this.log.debug("Bytes in flight decreased to " + this.bytesInFlight + " (" + list.size() + " packets lost)");
        }
    }

    @Override // tech.kwik.core.cc.CongestionController
    public synchronized void discard(List list) {
        long jSum = list.stream().map(new Function() { // from class: tech.kwik.core.cc.AbstractCongestionController$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PacketInfo) obj).packet();
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.core.cc.AbstractCongestionController$$ExternalSyntheticLambda1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((QuicPacket) obj).getSize();
            }
        }).sum();
        this.bytesInFlight -= jSum;
        this.eventListener.bytesInFlightDecreased(this.bytesInFlight);
        if (jSum > 0) {
            checkBytesInFlight();
            this.log.debug("Bytes in flight decreased with " + jSum + " to " + this.bytesInFlight + " (" + list.size() + " packets RESET)");
        }
    }

    @Override // tech.kwik.core.cc.CongestionController
    public long getBytesInFlight() {
        return this.bytesInFlight;
    }

    @Override // tech.kwik.core.cc.CongestionController
    public long getWindowSize() {
        return this.congestionWindow;
    }

    @Override // tech.kwik.core.cc.CongestionController
    public long remainingCwnd() {
        return this.congestionWindow - this.bytesInFlight;
    }

    private void checkBytesInFlight() {
        if (this.bytesInFlight < 0) {
            this.log.error("Inconsistency error in congestion controller; attempt to set bytes in-flight below 0");
            this.bytesInFlight = 0L;
            this.eventListener.bytesInFlightDecreased(this.bytesInFlight);
        }
    }
}
