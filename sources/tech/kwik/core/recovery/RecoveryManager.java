package tech.kwik.core.recovery;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import j$.time.Clock;
import j$.time.Duration;
import j$.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import tech.kwik.core.cc.CongestionController;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.concurrent.DaemonThreadFactory;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.frame.Padding;
import tech.kwik.core.frame.PingFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.FrameReceivedListener;
import tech.kwik.core.impl.HandshakeState;
import tech.kwik.core.impl.HandshakeStateListener;
import tech.kwik.core.impl.Role;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.send.Sender;

/* JADX INFO: loaded from: classes5.dex */
public class RecoveryManager implements FrameReceivedListener, HandshakeStateListener {
    private final Clock clock;
    private final CongestionController congestionController;
    private volatile HandshakeState handshakeState;
    private volatile boolean hasBeenStopped;
    private final Logger log;
    private ScheduledFuture lossDetectionFuture;
    private final LossDetector[] lossDetectors;
    private final ProbeType probeType;
    private volatile int ptoCount;
    private int receiverMaxAckDelay;
    private final Role role;
    private final RttEstimator rttEstimater;
    private final Object scheduleLock;
    private final ScheduledExecutorService scheduler;
    private final Sender sender;
    private volatile Instant timerExpiration;

    private enum ProbeType {
        Default,
        SinglePing,
        DoublePing
    }

    public RecoveryManager(Role role, RttEstimator rttEstimator, CongestionController congestionController, Sender sender, Logger logger) {
        this(Clock.systemUTC(), role, rttEstimator, congestionController, sender, logger);
    }

    public RecoveryManager(Clock clock, Role role, RttEstimator rttEstimator, CongestionController congestionController, final Sender sender, Logger logger) {
        this.lossDetectors = new LossDetector[PnSpace.values().length];
        this.scheduleLock = new Object();
        this.handshakeState = HandshakeState.Initial;
        this.hasBeenStopped = false;
        this.clock = clock;
        this.role = role;
        this.rttEstimater = rttEstimator;
        this.congestionController = congestionController;
        for (PnSpace pnSpace : PnSpace.values()) {
            this.lossDetectors[pnSpace.ordinal()] = new LossDetector(clock, this, rttEstimator, congestionController, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    sender.flush();
                }
            }, logger.getQLog());
        }
        this.sender = sender;
        this.log = logger;
        this.scheduler = Executors.newScheduledThreadPool(1, new DaemonThreadFactory("loss-detection"));
        synchronized (this.scheduleLock) {
            this.lossDetectionFuture = new NullScheduledFuture();
        }
        this.probeType = determineProbeType();
    }

    private ProbeType determineProbeType() {
        String property = System.getProperty("tech.kwik.core.probe-type");
        if (property != null) {
            String lowerCase = property.toLowerCase();
            lowerCase.hashCode();
            if (lowerCase.equals("double")) {
                this.log.recovery("Using PaddingFrame as probe");
                return ProbeType.DoublePing;
            }
            if (lowerCase.equals("single")) {
                this.log.recovery("Using PingFrame as probe");
                return ProbeType.SinglePing;
            }
        }
        return ProbeType.Default;
    }

    void setLossDetectionTimer() {
        PnSpaceTime earliestLossTime = getEarliestLossTime(new RecoveryManager$$ExternalSyntheticLambda6());
        Instant instant = earliestLossTime != null ? earliestLossTime.lossTime : null;
        if (instant != null) {
            rescheduleLossDetectionTimeout(instant);
            return;
        }
        boolean zAckElicitingInFlight = ackElicitingInFlight();
        boolean zPeerAwaitingAddressValidation = peerAwaitingAddressValidation();
        if (zAckElicitingInFlight || zPeerAwaitingAddressValidation) {
            PnSpaceTime ptoTimeAndSpace = getPtoTimeAndSpace();
            if (ptoTimeAndSpace == null) {
                this.log.recovery("cancelling loss detection timer (no loss time set, no ack eliciting in flight, peer not awaiting address validation (1))");
                unschedule();
                return;
            }
            rescheduleLossDetectionTimeout(ptoTimeAndSpace.lossTime);
            if (this.log.logRecovery()) {
                int millis = (int) Duration.between(this.clock.instant(), ptoTimeAndSpace.lossTime).toMillis();
                Logger logger = this.log;
                PnSpace pnSpace = ptoTimeAndSpace.pnSpace;
                String str = "";
                String str2 = zPeerAwaitingAddressValidation ? "peerAwaitingAddressValidation " : "";
                if (zAckElicitingInFlight) {
                    str = "ackElicitingInFlight ";
                }
                logger.recovery("reschedule loss detection timer for PTO over " + millis + " millis, based on %s/" + pnSpace + ", because " + str2 + str + "| RTT:" + this.rttEstimater.getSmoothedRtt() + "/" + this.rttEstimater.getRttVar(), ptoTimeAndSpace.lossTime);
                return;
            }
            return;
        }
        this.log.recovery("cancelling loss detection timer (no loss time set, no ack eliciting in flight, peer not awaiting address validation (2))");
        unschedule();
    }

    private PnSpaceTime getPtoTimeAndSpace() {
        int smoothedRtt = (this.rttEstimater.getSmoothedRtt() + Integer.max(1, this.rttEstimater.getRttVar() * 4)) * ((int) Math.pow(2.0d, this.ptoCount));
        if (peerAwaitingAddressValidation()) {
            if (this.handshakeState.hasNoHandshakeKeys()) {
                this.log.recovery("getPtoTimeAndSpace: no ack eliciting in flight and no handshake keys -> probe Initial");
                return new PnSpaceTime(PnSpace.Initial, this.clock.instant().plusMillis(smoothedRtt));
            }
            this.log.recovery("getPtoTimeAndSpace: no ack eliciting in flight but handshake keys -> probe Handshake");
            return new PnSpaceTime(PnSpace.Handshake, this.clock.instant().plusMillis(smoothedRtt));
        }
        Instant instantPlusMillis = Instant.MAX;
        PnSpace pnSpace = null;
        for (PnSpace pnSpace2 : PnSpace.values()) {
            if (this.lossDetectors[pnSpace2.ordinal()].ackElicitingInFlight()) {
                PnSpace pnSpace3 = PnSpace.App;
                if (pnSpace2 == pnSpace3 && this.handshakeState.isNotConfirmed()) {
                    this.log.recovery("getPtoTimeAndSpace is skipping level App, because handshake not yet confirmed!");
                } else {
                    if (pnSpace2 == pnSpace3) {
                        smoothedRtt += this.receiverMaxAckDelay * ((int) Math.pow(2.0d, this.ptoCount));
                    }
                    Instant lastAckElicitingSent = this.lossDetectors[pnSpace2.ordinal()].getLastAckElicitingSent();
                    if (lastAckElicitingSent != null) {
                        long j = smoothedRtt;
                        if (lastAckElicitingSent.plusMillis(j).isBefore(instantPlusMillis)) {
                            instantPlusMillis = lastAckElicitingSent.plusMillis(j);
                            pnSpace = pnSpace2;
                        }
                    }
                }
            }
        }
        if (pnSpace != null) {
            return new PnSpaceTime(pnSpace, instantPlusMillis);
        }
        return null;
    }

    private boolean peerAwaitingAddressValidation() {
        return this.role == Role.Client && this.handshakeState.isNotConfirmed() && this.lossDetectors[PnSpace.Handshake.ordinal()].noAckedReceived();
    }

    private void lossDetectionTimeout() {
        Instant instant = this.timerExpiration;
        if (instant == null) {
            this.log.warn("Loss detection timeout: Timer was cancelled.");
            return;
        }
        if (this.clock.instant().isBefore(instant) && Duration.between(this.clock.instant(), instant).toMillis() > 0) {
            this.log.warn(String.format("Loss detection timeout running (at %s) is %s ms too early; rescheduling to %s", this.clock.instant(), Long.valueOf(Duration.between(this.clock.instant(), instant).toMillis()), this.timerExpiration));
            rescheduleLossDetectionTimeout(this.timerExpiration);
        } else {
            this.log.recovery("%s loss detection timeout handler running", this.clock.instant());
        }
        PnSpaceTime earliestLossTime = getEarliestLossTime(new RecoveryManager$$ExternalSyntheticLambda6());
        if ((earliestLossTime != null ? earliestLossTime.lossTime : null) != null) {
            this.lossDetectors[earliestLossTime.pnSpace.ordinal()].detectLostPackets();
            reportRecoveryMetrics(false);
            this.sender.flush();
            setLossDetectionTimer();
            return;
        }
        sendProbe();
    }

    private void reportRecoveryMetrics(boolean z) {
        long windowSize = this.congestionController.getWindowSize();
        long bytesInFlight = this.congestionController.getBytesInFlight();
        if (z) {
            this.log.getQLog().emitRecoveryMetrics(windowSize, bytesInFlight, this.rttEstimater.getSmoothedRtt(), this.rttEstimater.getRttVar(), this.rttEstimater.getLatestRtt());
        } else {
            this.log.getQLog().emitCongestionControlMetrics(windowSize, bytesInFlight);
        }
    }

    private void sendProbe() {
        if (this.log.logRecovery()) {
            PnSpaceTime earliestLossTime = getEarliestLossTime(new Function() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda9
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((LossDetector) obj).getLastAckElicitingSent();
                }
            });
            if (earliestLossTime != null) {
                this.log.recovery(String.format("Sending probe %d, because no ack since %%s. Current RTT: %d/%d.", Integer.valueOf(this.ptoCount), Integer.valueOf(this.rttEstimater.getSmoothedRtt()), Integer.valueOf(this.rttEstimater.getRttVar())), earliestLossTime.lossTime);
            } else {
                this.log.recovery(String.format("Sending probe %d. Current RTT: %d/%d.", Integer.valueOf(this.ptoCount), Integer.valueOf(this.rttEstimater.getSmoothedRtt()), Integer.valueOf(this.rttEstimater.getRttVar())));
            }
        }
        this.ptoCount++;
        int i = this.ptoCount > 1 ? 2 : 1;
        if (ackElicitingInFlight()) {
            PnSpaceTime ptoTimeAndSpace = getPtoTimeAndSpace();
            if (ptoTimeAndSpace == null) {
                this.log.recovery("Refraining from sending probe because received ack meanwhile");
                return;
            } else {
                sendOneOrTwoAckElicitingPackets(ptoTimeAndSpace.pnSpace, i);
                return;
            }
        }
        if (peerAwaitingAddressValidation()) {
            this.log.recovery("Sending probe because peer awaiting address validation");
            if (this.handshakeState.hasNoHandshakeKeys()) {
                sendOneOrTwoAckElicitingPackets(PnSpace.Initial, 1);
                return;
            } else {
                sendOneOrTwoAckElicitingPackets(PnSpace.Handshake, 1);
                return;
            }
        }
        this.log.recovery("Refraining from sending probe as no ack eliciting in flight and no peer awaiting address validation");
    }

    private void sendOneOrTwoAckElicitingPackets(final PnSpace pnSpace, int i) {
        ProbeType probeType = this.probeType;
        if (probeType == ProbeType.SinglePing) {
            this.log.recovery("Sending single PingFrame as probe");
            repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$sendOneOrTwoAckElicitingPackets$1(pnSpace);
                }
            });
        } else if (probeType == ProbeType.DoublePing) {
            this.log.recovery("Sending two PingFrames as probe");
            repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$sendOneOrTwoAckElicitingPackets$2(pnSpace);
                }
            });
        } else {
            sendProbesWithData(pnSpace, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendOneOrTwoAckElicitingPackets$1(PnSpace pnSpace) {
        this.sender.sendProbe(TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PingFrame()}), pnSpace.relatedEncryptionLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendOneOrTwoAckElicitingPackets$2(PnSpace pnSpace) {
        this.sender.sendProbe(TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PingFrame(), new PingFrame()}), pnSpace.relatedEncryptionLevel());
    }

    private void sendProbesWithData(PnSpace pnSpace, int i) {
        PnSpace pnSpace2 = PnSpace.Initial;
        if (pnSpace == pnSpace2) {
            final List framesToRetransmit = getFramesToRetransmit(pnSpace2);
            if (!framesToRetransmit.isEmpty()) {
                this.log.recovery("(Probe is an initial retransmit)");
                repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$sendProbesWithData$3(framesToRetransmit);
                    }
                });
                return;
            } else {
                this.log.recovery("(Probe is Initial ping, because there is no Initial data to retransmit)");
                repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$sendProbesWithData$4();
                    }
                });
                return;
            }
        }
        PnSpace pnSpace3 = PnSpace.Handshake;
        if (pnSpace == pnSpace3) {
            final List framesToRetransmit2 = getFramesToRetransmit(pnSpace3);
            if (!framesToRetransmit2.isEmpty()) {
                this.log.recovery("(Probe is a handshake retransmit)");
                repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$sendProbesWithData$5(framesToRetransmit2);
                    }
                });
                return;
            } else {
                this.log.recovery("(Probe is a handshake ping)");
                repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$sendProbesWithData$6();
                    }
                });
                return;
            }
        }
        final EncryptionLevel encryptionLevelRelatedEncryptionLevel = pnSpace.relatedEncryptionLevel();
        final List framesToRetransmit3 = getFramesToRetransmit(pnSpace);
        if (!framesToRetransmit3.isEmpty()) {
            this.log.recovery("(Probe is retransmit on level " + encryptionLevelRelatedEncryptionLevel + ")");
            repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$sendProbesWithData$7(framesToRetransmit3, encryptionLevelRelatedEncryptionLevel);
                }
            });
            return;
        }
        this.log.recovery("(Probe is ping on level " + encryptionLevelRelatedEncryptionLevel + ")");
        repeatSend(i, new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$sendProbesWithData$8(encryptionLevelRelatedEncryptionLevel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendProbesWithData$3(List list) {
        this.sender.sendProbe(list, EncryptionLevel.Initial);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendProbesWithData$4() {
        this.sender.sendProbe(TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PingFrame(), new Padding(2)}), EncryptionLevel.Initial);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendProbesWithData$5(List list) {
        this.sender.sendProbe(list, EncryptionLevel.Handshake);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendProbesWithData$6() {
        this.sender.sendProbe(TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PingFrame(), new Padding(2)}), EncryptionLevel.Handshake);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendProbesWithData$7(List list, EncryptionLevel encryptionLevel) {
        this.sender.sendProbe(list, encryptionLevel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendProbesWithData$8(EncryptionLevel encryptionLevel) {
        this.sender.sendProbe(TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PingFrame(), new Padding(2)}), encryptionLevel);
    }

    List getFramesToRetransmit(PnSpace pnSpace) {
        Optional optionalFindFirst = this.lossDetectors[pnSpace.ordinal()].unAcked().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda18
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((QuicPacket) obj).isAckEliciting();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda19
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RecoveryManager.lambda$getFramesToRetransmit$11((QuicPacket) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return (List) ((QuicPacket) optionalFindFirst.get()).getFrames().stream().filter(new Predicate() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda20
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return RecoveryManager.lambda$getFramesToRetransmit$12((QuicFrame) obj);
                }
            }).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getFramesToRetransmit$10(QuicFrame quicFrame) {
        return (quicFrame instanceof PingFrame) || (quicFrame instanceof Padding) || (quicFrame instanceof AckFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getFramesToRetransmit$11(QuicPacket quicPacket) {
        return !quicPacket.getFrames().stream().allMatch(new Predicate() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda21
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RecoveryManager.lambda$getFramesToRetransmit$10((QuicFrame) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getFramesToRetransmit$12(QuicFrame quicFrame) {
        return !(quicFrame instanceof AckFrame);
    }

    PnSpaceTime getEarliestLossTime(Function function) {
        PnSpaceTime pnSpaceTime = null;
        for (PnSpace pnSpace : PnSpace.values()) {
            Instant instant = (Instant) function.apply(this.lossDetectors[pnSpace.ordinal()]);
            if (instant != null) {
                if (pnSpaceTime == null) {
                    pnSpaceTime = new PnSpaceTime(pnSpace, instant);
                } else if (!pnSpaceTime.lossTime.isBefore(instant)) {
                    pnSpaceTime = new PnSpaceTime(pnSpace, instant);
                }
            }
        }
        return pnSpaceTime;
    }

    void rescheduleLossDetectionTimeout(Instant instant) {
        try {
            synchronized (this.scheduleLock) {
                this.lossDetectionFuture.cancel(false);
                this.timerExpiration = instant;
                this.lossDetectionFuture = this.scheduler.schedule(new Runnable() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.runLossDetectionTimeout();
                    }
                }, Duration.between(this.clock.instant(), instant).toMillis(), TimeUnit.MILLISECONDS);
            }
        } catch (RejectedExecutionException e) {
            if (!this.hasBeenStopped) {
                throw e;
            }
        }
    }

    void resetLossDetectionTimeout() {
        synchronized (this.scheduleLock) {
            this.lossDetectionFuture.cancel(false);
            this.timerExpiration = null;
            this.lossDetectionFuture = new NullScheduledFuture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runLossDetectionTimeout() {
        try {
            lossDetectionTimeout();
        } catch (Exception e) {
            this.log.error("Runtime exception occurred while running loss detection timeout handler", e);
        }
    }

    void unschedule() {
        this.lossDetectionFuture.cancel(true);
        this.timerExpiration = null;
    }

    public void onAckReceived(AckFrame ackFrame, PnSpace pnSpace, Instant instant) {
        if (this.hasBeenStopped) {
            return;
        }
        if (this.ptoCount > 0) {
            if (!peerAwaitingAddressValidation()) {
                this.ptoCount = 0;
            } else {
                this.log.recovery("probe count not reset on ack because handshake not yet confirmed");
            }
        }
        this.lossDetectors[pnSpace.ordinal()].onAckReceived(ackFrame, instant);
        reportRecoveryMetrics(true);
    }

    public void packetSent(QuicPacket quicPacket, Instant instant, Consumer consumer) {
        if (this.hasBeenStopped || !quicPacket.isInflightPacket()) {
            return;
        }
        this.lossDetectors[quicPacket.getPnSpace().ordinal()].packetSent(quicPacket, instant, consumer);
        reportRecoveryMetrics(false);
        setLossDetectionTimer();
    }

    private boolean ackElicitingInFlight() {
        return Stream.of((Object[]) this.lossDetectors).anyMatch(new Predicate() { // from class: tech.kwik.core.recovery.RecoveryManager$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((LossDetector) obj).ackElicitingInFlight();
            }
        });
    }

    public synchronized void setReceiverMaxAckDelay(int i) {
        this.receiverMaxAckDelay = i;
    }

    public void stopRecovery() {
        if (this.hasBeenStopped) {
            return;
        }
        this.hasBeenStopped = true;
        unschedule();
        this.scheduler.shutdown();
        for (PnSpace pnSpace : PnSpace.values()) {
            this.lossDetectors[pnSpace.ordinal()].close();
        }
    }

    public void stopRecovery(PnSpace pnSpace) {
        if (this.hasBeenStopped) {
            return;
        }
        this.lossDetectors[pnSpace.ordinal()].close();
        this.ptoCount = 0;
        setLossDetectionTimer();
    }

    public void reset(PnSpace pnSpace) {
        if (this.hasBeenStopped) {
            return;
        }
        this.lossDetectors[pnSpace.ordinal()].reset();
        resetLossDetectionTimeout();
    }

    @Override // tech.kwik.core.impl.HandshakeStateListener
    public void handshakeStateChangedEvent(HandshakeState handshakeState) {
        if (this.hasBeenStopped) {
            return;
        }
        HandshakeState handshakeState2 = this.handshakeState;
        this.handshakeState = handshakeState;
        HandshakeState handshakeState3 = HandshakeState.Confirmed;
        if (handshakeState != handshakeState3 || handshakeState2 == handshakeState3) {
            return;
        }
        this.log.recovery("State is set to " + handshakeState);
        setLossDetectionTimer();
    }

    @Override // tech.kwik.core.impl.FrameReceivedListener
    public void received(AckFrame ackFrame, PnSpace pnSpace, Instant instant) {
        onAckReceived(ackFrame, pnSpace, instant);
    }

    private static class NullScheduledFuture implements ScheduledFuture {
        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Delayed delayed) {
            return 0;
        }

        @Override // java.util.concurrent.Future
        public Void get() {
            return null;
        }

        @Override // java.util.concurrent.Future
        public Void get(long j, TimeUnit timeUnit) {
            return null;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return false;
        }

        private NullScheduledFuture() {
        }
    }

    private void repeatSend(int i, Runnable runnable) {
        for (int i2 = 0; i2 < i; i2++) {
            runnable.run();
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
            }
        }
    }

    static class PnSpaceTime {
        public Instant lossTime;
        public PnSpace pnSpace;

        public PnSpaceTime(PnSpace pnSpace, Instant instant) {
            this.pnSpace = pnSpace;
            this.lossTime = instant;
        }

        public String toString() {
            return this.lossTime.toString() + " (in " + this.pnSpace + ")";
        }
    }
}
