package tech.kwik.core.recovery;

import j$.time.Clock;
import j$.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import tech.kwik.core.cc.CongestionController;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.log.QLog;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class LossDetector {
    private final Clock clock;
    private final CongestionController congestionController;
    private volatile boolean isClosed;
    private volatile Instant lastAckElicitingSent;
    private volatile Instant lossTime;
    private volatile long lost;
    private final Runnable postProcessLostCallback;
    private final QLog qLog;
    private final RecoveryManager recoveryManager;
    private final RttEstimator rttEstimater;
    private final float kTimeThreshold = 1.125f;
    private final int kPacketThreshold = 3;
    private volatile long largestAcked = -1;
    private final AtomicInteger ackElicitingInFlight = new AtomicInteger();
    private final Map packetSentLog = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onAckReceived$2(PacketStatus packetStatus) {
        return packetStatus != null;
    }

    public LossDetector(Clock clock, RecoveryManager recoveryManager, RttEstimator rttEstimator, CongestionController congestionController, Runnable runnable, QLog qLog) {
        this.clock = clock;
        this.recoveryManager = recoveryManager;
        this.rttEstimater = rttEstimator;
        this.congestionController = congestionController;
        this.postProcessLostCallback = runnable;
        this.qLog = qLog;
    }

    public synchronized void packetSent(QuicPacket quicPacket, Instant instant, Consumer consumer) {
        try {
            if (this.isClosed) {
                return;
            }
            if (quicPacket.isInflightPacket()) {
                this.congestionController.registerInFlight(quicPacket);
            }
            if (quicPacket.isAckEliciting()) {
                this.ackElicitingInFlight.getAndAdd(1);
                this.lastAckElicitingSent = instant;
            }
            this.packetSentLog.put(quicPacket.getPacketNumber(), new PacketStatus(instant, quicPacket, consumer));
        } catch (Throwable th) {
            throw th;
        }
    }

    public void onAckReceived(AckFrame ackFrame, Instant instant) {
        if (this.isClosed) {
            return;
        }
        this.largestAcked = Long.max(this.largestAcked, ackFrame.getLargestAcknowledged());
        List list = (List) ackFrame.getAckedPacketNumbers().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$onAckReceived$0((Long) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f$0.lambda$onAckReceived$1((Long) obj);
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$onAckReceived$2((PacketStatus) obj);
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).setAcked();
            }
        }).collect(Collectors.toList());
        this.ackElicitingInFlight.getAndAdd(((int) list.stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$onAckReceived$4((PacketStatus) obj);
            }
        }).count()) * (-1));
        this.congestionController.registerAcked(filterInFlight(list));
        detectLostPackets();
        this.recoveryManager.setLossDetectionTimer();
        this.rttEstimater.ackReceived(ackFrame, instant, list);
        list.stream().forEach(new Consumer() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$onAckReceived$5((PacketStatus) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onAckReceived$0(Long l) {
        return this.packetSentLog.containsKey(l) && !((PacketStatus) this.packetSentLog.get(l)).acked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ PacketStatus lambda$onAckReceived$1(Long l) {
        return (PacketStatus) this.packetSentLog.get(l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onAckReceived$4(PacketStatus packetStatus) {
        return packetStatus.packet().isAckEliciting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAckReceived$5(PacketStatus packetStatus) {
        this.packetSentLog.remove(packetStatus.packet().getPacketNumber());
    }

    public synchronized void close() {
        this.congestionController.discard((List) this.packetSentLog.values().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).inFlight();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).setLost();
            }
        }).collect(Collectors.toList()));
        this.ackElicitingInFlight.set(0);
        this.packetSentLog.clear();
        this.lossTime = null;
        this.lastAckElicitingSent = null;
        this.isClosed = true;
    }

    public synchronized void reset() {
        this.congestionController.discard((List) this.packetSentLog.values().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).inFlight();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).setLost();
            }
        }).collect(Collectors.toList()));
        this.packetSentLog.clear();
        this.ackElicitingInFlight.set(0);
        this.lossTime = null;
        this.lastAckElicitingSent = null;
        this.largestAcked = -1L;
        this.lost = 0L;
    }

    void detectLostPackets() {
        if (this.isClosed) {
            return;
        }
        long jMax = (int) (Integer.max(this.rttEstimater.getSmoothedRtt(), this.rttEstimater.getLatestRtt()) * 1.125f);
        final Instant instantMinusMillis = Instant.now(this.clock).minusMillis(jMax);
        List list = (List) this.packetSentLog.values().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).inFlight();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$detectLostPackets$11(instantMinusMillis, (PacketStatus) obj);
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$detectLostPackets$12((PacketStatus) obj);
            }
        }).collect(Collectors.toList());
        if (!list.isEmpty()) {
            declareLost(list);
        }
        Optional optionalMin = this.packetSentLog.values().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).inFlight();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda14
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$detectLostPackets$14((PacketStatus) obj);
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda15
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$detectLostPackets$15((PacketStatus) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda16
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PacketStatus) obj).timeSent();
            }
        }).min(new Comparator() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda17
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Instant) obj).compareTo((Instant) obj2);
            }
        });
        if (optionalMin.isPresent() && ((Instant) optionalMin.get()).isAfter(instantMinusMillis)) {
            this.lossTime = ((Instant) optionalMin.get()).plusMillis(jMax);
        } else {
            this.lossTime = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$detectLostPackets$11(Instant instant, PacketStatus packetStatus) {
        return pnTooOld(packetStatus) || sentTimeTooLongAgo(packetStatus, instant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$detectLostPackets$12(PacketStatus packetStatus) {
        return !packetStatus.packet().isAckOnly();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$detectLostPackets$14(PacketStatus packetStatus) {
        return packetStatus.packet().getPacketNumber().longValue() <= this.largestAcked;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$detectLostPackets$15(PacketStatus packetStatus) {
        return !packetStatus.packet().isAckOnly();
    }

    Instant getLossTime() {
        return this.lossTime;
    }

    Instant getLastAckElicitingSent() {
        return this.lastAckElicitingSent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean ackElicitingInFlight() {
        return this.ackElicitingInFlight.get() != 0;
    }

    List unAcked() {
        return (List) this.packetSentLog.values().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda23
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).inFlight();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda24
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$unAcked$18((PacketStatus) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda25
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((PacketStatus) obj).packet();
            }
        }).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$unAcked$18(PacketStatus packetStatus) {
        return !packetStatus.packet().isAckOnly();
    }

    private boolean pnTooOld(PacketStatus packetStatus) {
        return packetStatus.packet().getPacketNumber().longValue() <= this.largestAcked - 3;
    }

    private boolean sentTimeTooLongAgo(PacketStatus packetStatus, Instant instant) {
        return packetStatus.packet().getPacketNumber().longValue() <= this.largestAcked && packetStatus.timeSent().isBefore(instant);
    }

    private void declareLost(List list) {
        List list2 = (List) list.stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda19
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((PacketStatus) obj).setLost();
            }
        }).collect(Collectors.toList());
        this.ackElicitingInFlight.getAndAdd(((int) list2.stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda20
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$declareLost$23((PacketStatus) obj);
            }
        }).count()) * (-1));
        list2.stream().forEach(new Consumer() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda21
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$declareLost$24((PacketStatus) obj);
            }
        });
        this.postProcessLostCallback.run();
        this.congestionController.registerLost(filterInFlight(list2));
        list2.stream().forEach(new Consumer() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda22
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$declareLost$25((PacketStatus) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$declareLost$23(PacketStatus packetStatus) {
        return packetStatus.packet().isAckEliciting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$declareLost$24(PacketStatus packetStatus) {
        packetStatus.lostPacketCallback().accept(packetStatus.packet());
        this.lost++;
        this.qLog.emitPacketLostEvent(packetStatus.packet(), Instant.now());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$declareLost$25(PacketStatus packetStatus) {
        this.packetSentLog.remove(packetStatus.packet().getPacketNumber());
    }

    private List filterInFlight(List list) {
        return (List) list.stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.LossDetector$$ExternalSyntheticLambda18
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LossDetector.lambda$filterInFlight$26((PacketStatus) obj);
            }
        }).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filterInFlight$26(PacketStatus packetStatus) {
        return packetStatus.packet().isInflightPacket();
    }

    public boolean noAckedReceived() {
        return this.largestAcked < 0;
    }
}
