package tech.kwik.core.send;

import j$.time.Clock;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.temporal.Temporal;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;
import tech.kwik.core.ack.GlobalAckGenerator;
import tech.kwik.core.cc.CongestionControlEventListener;
import tech.kwik.core.cc.CongestionController;
import tech.kwik.core.cc.NewRenoCongestionController;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.ConnectionSecrets;
import tech.kwik.core.crypto.MissingKeysException;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.impl.IdleTimer;
import tech.kwik.core.impl.QuicConnectionImpl;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.log.Logger;
import tech.kwik.core.log.QLog;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.packet.ShortHeaderPacket;
import tech.kwik.core.recovery.RecoveryManager;
import tech.kwik.core.recovery.RttEstimator;

/* JADX INFO: loaded from: classes5.dex */
public class SenderImpl implements Sender, CongestionControlEventListener {
    private volatile int antiAmplificationLimit;
    private volatile long bytesSent;
    private final Clock clock;
    private final Object condition;
    private final CongestionController congestionController;
    private final QuicConnectionImpl connection;
    private ConnectionSecrets connectionSecrets;
    private volatile long dataSent;
    private volatile int datagramsSent;
    private final boolean[] discardedSpaces;
    private final GlobalAckGenerator globalAckGenerator;
    private final IdleTimer idleTimer;
    private volatile boolean lastDelayWasZero;
    private final Logger log;
    private volatile int maxPacketSize;
    private final GlobalPacketAssembler packetAssembler;
    private volatile long packetsSent;
    private final InetSocketAddress peerAddress;
    private final QLog qlog;
    private volatile int receiverMaxAckDelay;
    private final RecoveryManager recoveryManager;
    private final RttEstimator rttEstimater;
    private volatile boolean running;
    private final SendRequestQueue[] sendRequestQueue;
    private final Thread senderThread;
    private volatile Runnable shutdownHook;
    private boolean signalled;
    private volatile DatagramSocket socket;
    private volatile boolean stopped;
    private volatile boolean stopping;
    private AtomicInteger subsequentZeroDelays;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$send$2(QuicFrame quicFrame) {
    }

    @Override // tech.kwik.core.cc.CongestionControlEventListener
    public void bytesInFlightIncreased(long j) {
    }

    public void datagramProcessed(boolean z) {
    }

    public SenderImpl(VersionHolder versionHolder, int i, DatagramSocket datagramSocket, InetSocketAddress inetSocketAddress, QuicConnectionImpl quicConnectionImpl, String str, Integer num, Logger logger) {
        this(Clock.systemUTC(), versionHolder, i, datagramSocket, inetSocketAddress, quicConnectionImpl, str, num, logger);
    }

    public SenderImpl(final Clock clock, VersionHolder versionHolder, int i, DatagramSocket datagramSocket, InetSocketAddress inetSocketAddress, QuicConnectionImpl quicConnectionImpl, String str, Integer num, Logger logger) {
        String str2;
        SendRequestQueue[] sendRequestQueueArr = new SendRequestQueue[EncryptionLevel.values().length];
        this.sendRequestQueue = sendRequestQueueArr;
        this.discardedSpaces = new boolean[PnSpace.values().length];
        this.condition = new Object();
        this.subsequentZeroDelays = new AtomicInteger();
        this.lastDelayWasZero = false;
        this.antiAmplificationLimit = -1;
        this.clock = clock;
        this.maxPacketSize = i;
        this.socket = datagramSocket;
        this.peerAddress = inetSocketAddress;
        this.connection = quicConnectionImpl;
        this.log = logger;
        this.qlog = logger.getQLog();
        Arrays.stream(EncryptionLevel.values()).forEach(new Consumer() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$new$0(clock, (EncryptionLevel) obj);
            }
        });
        GlobalAckGenerator globalAckGenerator = new GlobalAckGenerator(this);
        this.globalAckGenerator = globalAckGenerator;
        this.packetAssembler = new GlobalPacketAssembler(versionHolder, sendRequestQueueArr, globalAckGenerator);
        NewRenoCongestionController newRenoCongestionController = new NewRenoCongestionController(logger, this);
        this.congestionController = newRenoCongestionController;
        RttEstimator rttEstimator = num == null ? new RttEstimator(logger) : new RttEstimator(logger, num.intValue());
        this.rttEstimater = rttEstimator;
        RecoveryManager recoveryManager = new RecoveryManager(quicConnectionImpl.getRole(), rttEstimator, newRenoCongestionController, this, logger);
        this.recoveryManager = recoveryManager;
        quicConnectionImpl.addHandshakeStateListener(recoveryManager);
        quicConnectionImpl.addAckFrameReceivedListener(recoveryManager);
        this.idleTimer = quicConnectionImpl.getIdleTimer();
        Runnable runnable = new Runnable() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$1();
            }
        };
        if (PeerConnectionClient$$ExternalSyntheticBackport0.m(str)) {
            str2 = "";
        } else {
            str2 = "-" + str;
        }
        Thread thread = new Thread(runnable, "sender" + str2);
        this.senderThread = thread;
        thread.setDaemon(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Clock clock, EncryptionLevel encryptionLevel) {
        this.sendRequestQueue[encryptionLevel.ordinal()] = new SendRequestQueue(clock, encryptionLevel);
    }

    public void start(ConnectionSecrets connectionSecrets) {
        this.connectionSecrets = connectionSecrets;
        this.senderThread.start();
    }

    public void send(QuicFrame quicFrame, EncryptionLevel encryptionLevel) {
        this.sendRequestQueue[encryptionLevel.ordinal()].addRequest(quicFrame, new Consumer() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SenderImpl.lambda$send$2((QuicFrame) obj);
            }
        });
    }

    @Override // tech.kwik.core.send.Sender
    public void send(QuicFrame quicFrame, EncryptionLevel encryptionLevel, Consumer consumer) {
        this.sendRequestQueue[encryptionLevel.ordinal()].addRequest(quicFrame, consumer);
    }

    @Override // tech.kwik.core.send.Sender
    public void send(Function function, int i, EncryptionLevel encryptionLevel, Consumer consumer) {
        this.sendRequestQueue[encryptionLevel.ordinal()].addRequest(function, i, consumer);
    }

    public void setInitialToken(byte[] bArr) {
        if (bArr != null) {
            this.packetAssembler.setInitialToken(bArr);
        }
    }

    @Override // tech.kwik.core.send.Sender
    public void sendAck(PnSpace pnSpace, int i) {
        this.sendRequestQueue[pnSpace.relatedEncryptionLevel().ordinal()].addAckRequest(i);
    }

    @Override // tech.kwik.core.send.Sender
    public void sendProbe(List list, EncryptionLevel encryptionLevel) {
        synchronized (this.discardedSpaces) {
            try {
                if (!this.discardedSpaces[encryptionLevel.relatedPnSpace().ordinal()]) {
                    this.sendRequestQueue[encryptionLevel.ordinal()].addProbeRequest(list);
                    wakeUpSenderLoop();
                } else {
                    this.log.warn("Attempt to send probe on discarded space (" + encryptionLevel.relatedPnSpace() + ") => ignoring");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void packetProcessed(boolean z) {
        wakeUpSenderLoop();
    }

    @Override // tech.kwik.core.send.Sender
    public void flush() {
        wakeUpSenderLoop();
    }

    public void discard(PnSpace pnSpace, String str) {
        synchronized (this.discardedSpaces) {
            try {
                if (!this.discardedSpaces[pnSpace.ordinal()]) {
                    this.packetAssembler.stop(pnSpace);
                    this.recoveryManager.stopRecovery(pnSpace);
                    this.log.recovery("Discarding pn space " + pnSpace + " because " + str);
                    this.globalAckGenerator.discard(pnSpace);
                    this.discardedSpaces[pnSpace.ordinal()] = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stop() {
        Arrays.stream(this.sendRequestQueue).forEach(new Consumer() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((SendRequestQueue) obj).clear();
            }
        });
        this.recoveryManager.stopRecovery();
        this.stopped = true;
    }

    public void shutdown(Runnable runnable) {
        this.shutdownHook = runnable;
        this.stopping = true;
        this.senderThread.interrupt();
    }

    @Override // tech.kwik.core.cc.CongestionControlEventListener
    public void bytesInFlightDecreased(long j) {
        wakeUpSenderLoop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendLoop, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1() {
        try {
            this.running = true;
            while (this.running) {
                doLoopIteration();
            }
        } catch (Throwable th) {
            if (this.running) {
                this.log.error("Sender thread aborted with exception", th);
                this.connection.abortConnection(th);
            } else {
                this.log.warn("Ignoring " + th + " because sender is shutting down.");
            }
        }
        if (this.shutdownHook != null) {
            this.shutdownHook.run();
        }
    }

    void doLoopIteration() throws IOException {
        synchronized (this.condition) {
            try {
                try {
                    if (!this.signalled) {
                        long jDetermineMaximumWaitTime = determineMaximumWaitTime();
                        if (jDetermineMaximumWaitTime > 0) {
                            this.condition.wait(jDetermineMaximumWaitTime);
                        }
                    }
                    this.signalled = false;
                } catch (InterruptedException unused) {
                    this.log.debug("Sender thread is interrupted; probably shutting down? " + this.running);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.stopping) {
            this.running = false;
        }
        sendIfAny();
    }

    void sendIfAny() throws IOException {
        List listAssemblePacket;
        do {
            listAssemblePacket = assemblePacket();
            if (!listAssemblePacket.isEmpty()) {
                send(listAssemblePacket);
            }
        } while (!listAssemblePacket.isEmpty());
    }

    private void wakeUpSenderLoop() {
        synchronized (this.condition) {
            this.signalled = true;
            this.condition.notify();
        }
    }

    long determineMaximumWaitTime() {
        Optional optionalNextDelayedSendTime = this.packetAssembler.nextDelayedSendTime();
        if (!optionalNextDelayedSendTime.isPresent()) {
            return 5000L;
        }
        long jMax = Long.max(Duration.between(this.clock.instant(), (Temporal) optionalNextDelayedSendTime.get()).toMillis(), 0L);
        if (jMax > 0) {
            this.subsequentZeroDelays.set(0);
            this.lastDelayWasZero = false;
            return jMax;
        }
        if (this.lastDelayWasZero) {
            int iIncrementAndGet = this.subsequentZeroDelays.incrementAndGet();
            if (iIncrementAndGet % 20 == 3) {
                this.log.error("possible bug: sender is looping in busy wait; got " + iIncrementAndGet + " iterations");
            }
            if (iIncrementAndGet > 10003) {
                return 8000L;
            }
        }
        this.lastDelayWasZero = true;
        return 0L;
    }

    void send(List list) throws IOException {
        byte[] bArr = new byte[this.maxPacketSize];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                QuicPacket packet = ((SendItem) it.next()).getPacket();
                try {
                    byte[] bArrGeneratePacketBytes = packet.generatePacketBytes(this.connectionSecrets.getOwnAead(packet.getEncryptionLevel()));
                    byteBufferWrap.put(bArrGeneratePacketBytes);
                    this.log.raw("packet sent, pn: " + packet.getPacketNumber(), bArrGeneratePacketBytes);
                } catch (MissingKeysException e) {
                    if (e.getMissingKeysCause() == MissingKeysException.Cause.DiscardedKeys) {
                        this.log.warn("Packet not sent because keys are discarded: " + packet);
                        it.remove();
                    } else {
                        throw new IllegalStateException(e.getMessage());
                    }
                }
            }
            if (byteBufferWrap.position() == 0) {
                return;
            }
            DatagramPacket datagramPacket = new DatagramPacket(bArr, byteBufferWrap.position(), this.peerAddress.getAddress(), this.peerAddress.getPort());
            final Instant instant = this.clock.instant();
            this.socket.send(datagramPacket);
            this.datagramsSent++;
            this.packetsSent += (long) list.size();
            this.bytesSent += (long) byteBufferWrap.position();
            list.stream().forEach(new Consumer() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$send$4(instant, (SendItem) obj);
                }
            });
            List list2 = (List) list.stream().map(new Function() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((SendItem) obj).getPacket();
                }
            }).collect(Collectors.toList());
            this.log.sent(instant, list2);
            this.dataSent += countDataBytes(list2);
            this.qlog.emitPacketSentEvent(list2, instant);
        } catch (BufferOverflowException e2) {
            this.log.error("Buffer overflow while generating datagram for " + list);
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$send$4(Instant instant, SendItem sendItem) {
        this.recoveryManager.packetSent(sendItem.getPacket(), instant, sendItem.getPacketLostCallback());
        this.idleTimer.packetSent(sendItem.getPacket(), instant);
    }

    private List assemblePacket() {
        int iRemainingCwnd = (int) this.congestionController.remainingCwnd();
        int iMin = this.maxPacketSize;
        if (this.antiAmplificationLimit >= 0) {
            if (this.bytesSent < this.antiAmplificationLimit) {
                if (((long) this.antiAmplificationLimit) - this.bytesSent < iMin) {
                    this.log.warn(String.format("Sending data may be limited by remaining anti-amplification limit of %d bytes", Long.valueOf(((long) this.antiAmplificationLimit) - this.bytesSent)));
                }
                iMin = Integer.min(iMin, (int) (((long) this.antiAmplificationLimit) - this.bytesSent));
            } else {
                this.log.warn("Cannot send; anti-amplification limit is reached");
                return Collections.emptyList();
            }
        }
        return this.packetAssembler.assemble(iRemainingCwnd, iMin, this.connection.getSourceConnectionId(), this.connection.getDestinationConnectionId());
    }

    private static long countDataBytes(List list) {
        return list.stream().filter(new Predicate() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SenderImpl.lambda$countDataBytes$6((QuicPacket) obj);
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda7
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return SenderImpl.lambda$countDataBytes$9((QuicPacket) obj);
            }
        }).sum();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$countDataBytes$6(QuicPacket quicPacket) {
        return quicPacket instanceof ShortHeaderPacket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$countDataBytes$7(QuicFrame quicFrame) {
        return quicFrame instanceof StreamFrame;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$countDataBytes$8(QuicFrame quicFrame) {
        return ((StreamFrame) quicFrame).getLength();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$countDataBytes$9(QuicPacket quicPacket) {
        return quicPacket.getFrames().stream().filter(new Predicate() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SenderImpl.lambda$countDataBytes$7((QuicFrame) obj);
            }
        }).mapToInt(new ToIntFunction() { // from class: tech.kwik.core.send.SenderImpl$$ExternalSyntheticLambda9
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return SenderImpl.lambda$countDataBytes$8((QuicFrame) obj);
            }
        }).sum();
    }

    public int getPto() {
        return this.rttEstimater.getSmoothedRtt() + (this.rttEstimater.getRttVar() * 4) + this.receiverMaxAckDelay;
    }

    public void setReceiverMaxAckDelay(int i) {
        this.receiverMaxAckDelay = i;
        this.rttEstimater.setMaxAckDelay(i);
        this.recoveryManager.setReceiverMaxAckDelay(i);
    }

    public GlobalAckGenerator getGlobalAckGenerator() {
        return this.globalAckGenerator;
    }

    public void enableAllLevels() {
        this.packetAssembler.enableAppLevel();
    }

    public void registerMaxUdpPayloadSize(int i) {
        if (i < this.maxPacketSize) {
            this.maxPacketSize = i;
        }
    }

    public void resetRecovery(PnSpace pnSpace) {
        this.recoveryManager.reset(pnSpace);
    }
}
