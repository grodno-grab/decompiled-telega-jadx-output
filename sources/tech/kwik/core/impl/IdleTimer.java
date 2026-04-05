package tech.kwik.core.impl;

import j$.time.Clock;
import j$.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.IntSupplier;
import tech.kwik.core.concurrent.DaemonThreadFactory;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class IdleTimer {
    private final Clock clock;
    private final QuicConnectionImpl connection;
    private volatile boolean enabled;
    private volatile Action lastAction;
    private volatile Instant lastActionTime;
    private final Logger log;
    private volatile IntSupplier ptoSupplier;
    private volatile long timeout;
    private final ScheduledExecutorService timer;
    private final int timerResolution;
    private ScheduledFuture timerTask;

    private enum Action {
        PACKET_RECEIVED,
        PACKET_SENT
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0() {
        return 0;
    }

    public IdleTimer(QuicConnectionImpl quicConnectionImpl, Logger logger) {
        this(quicConnectionImpl, logger, 1000);
    }

    public IdleTimer(QuicConnectionImpl quicConnectionImpl, Logger logger, int i) {
        this(Clock.systemUTC(), quicConnectionImpl, logger, i);
    }

    public IdleTimer(Clock clock, QuicConnectionImpl quicConnectionImpl, Logger logger, int i) {
        this.clock = clock;
        this.connection = quicConnectionImpl;
        this.ptoSupplier = new IntSupplier() { // from class: tech.kwik.core.impl.IdleTimer$$ExternalSyntheticLambda0
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return IdleTimer.lambda$new$0();
            }
        };
        this.log = logger;
        this.timerResolution = i;
        this.timer = Executors.newScheduledThreadPool(1, new DaemonThreadFactory("idle-timer"));
        this.lastActionTime = clock.instant();
        this.lastAction = Action.PACKET_RECEIVED;
    }

    void setIdleTimeout(long j) {
        this.timeout = j;
        if (!this.enabled) {
            this.enabled = true;
        } else {
            this.timerTask.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = this.timer;
        Runnable runnable = new Runnable() { // from class: tech.kwik.core.impl.IdleTimer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setIdleTimeout$1();
            }
        };
        int i = this.timerResolution;
        this.timerTask = scheduledExecutorService.scheduleAtFixedRate(runnable, i, i, TimeUnit.MILLISECONDS);
    }

    public void setPtoSupplier(IntSupplier intSupplier) {
        this.ptoSupplier = intSupplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: checkIdle, reason: merged with bridge method [inline-methods] */
    public void lambda$setIdleTimeout$1() {
        if (this.enabled) {
            Instant instant = this.clock.instant();
            if (this.lastActionTime.plusMillis(this.timeout).isBefore(instant)) {
                long asInt = this.ptoSupplier.getAsInt();
                if (this.lastActionTime.plusMillis(3 * asInt).isBefore(instant)) {
                    this.timer.shutdown();
                    this.connection.silentlyCloseConnection(this.timeout + asInt);
                }
            }
        }
    }

    public void packetProcessed() {
        if (this.enabled) {
            this.lastActionTime = this.clock.instant();
            this.lastAction = Action.PACKET_RECEIVED;
        }
    }

    public void packetSent(QuicPacket quicPacket, Instant instant) {
        if (this.enabled && quicPacket.isAckEliciting() && this.lastAction == Action.PACKET_RECEIVED) {
            this.lastActionTime = instant;
            this.lastAction = Action.PACKET_SENT;
        }
    }

    public void shutdown() {
        if (this.enabled) {
            this.timer.shutdown();
        }
    }

    public boolean isTailLoss() {
        return this.lastAction == Action.PACKET_SENT;
    }
}
