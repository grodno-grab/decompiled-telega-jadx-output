package tech.kwik.core.ack;

import j$.time.Clock;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.Range;
import tech.kwik.core.impl.Version;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.send.Sender;

/* JADX INFO: loaded from: classes5.dex */
public class AckGenerator {
    private Map ackSentWithPacket;
    private int acksNotSend;
    private final Clock clock;
    private boolean newPacketsToAcknowledge;
    private Instant newPacketsToAcknowlegdeSince;
    private final PnSpace pnSpace;
    private final Version quicVersion;
    private List rangesToAcknowledge;
    private final Sender sender;

    public AckGenerator(PnSpace pnSpace, Sender sender) {
        this(Clock.systemUTC(), pnSpace, sender);
    }

    public AckGenerator(Clock clock, PnSpace pnSpace, Sender sender) {
        this.quicVersion = Version.getDefault();
        this.rangesToAcknowledge = new ArrayList();
        this.ackSentWithPacket = new HashMap();
        this.acksNotSend = 0;
        this.clock = clock;
        this.pnSpace = pnSpace;
        this.sender = sender;
    }

    public synchronized boolean hasAckToSend() {
        return !this.rangesToAcknowledge.isEmpty();
    }

    public synchronized boolean hasNewAckToSend() {
        return this.newPacketsToAcknowledge;
    }

    public synchronized void packetReceived(QuicPacket quicPacket) {
        try {
            if (quicPacket.canBeAcked()) {
                Range.extendRangeList(this.rangesToAcknowledge, quicPacket.getPacketNumber().longValue());
                if (quicPacket.isAckEliciting()) {
                    this.newPacketsToAcknowledge = true;
                    if (this.newPacketsToAcknowlegdeSince == null) {
                        this.newPacketsToAcknowlegdeSince = this.clock.instant();
                    }
                    PnSpace pnSpace = this.pnSpace;
                    if (pnSpace != PnSpace.App) {
                        this.sender.sendAck(pnSpace, 0);
                    } else {
                        int i = this.acksNotSend + 1;
                        this.acksNotSend = i;
                        if (i >= 2) {
                            this.sender.sendAck(pnSpace, 0);
                            this.acksNotSend = 0;
                        } else {
                            this.sender.sendAck(pnSpace, 20);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void process(QuicFrame quicFrame) {
        final Optional optionalFindFirst = ((AckFrame) quicFrame).getAckedPacketNumbers().filter(new Predicate() { // from class: tech.kwik.core.ack.AckGenerator$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$process$0((Long) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            removeAcknowlegdedRanges(this.rangesToAcknowledge, (AckFrame) this.ackSentWithPacket.get(optionalFindFirst.get()));
            this.ackSentWithPacket.keySet().removeIf(new Predicate() { // from class: tech.kwik.core.ack.AckGenerator$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return AckGenerator.lambda$process$1(optionalFindFirst, (Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$process$0(Long l) {
        return this.ackSentWithPacket.containsKey(l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$process$1(Optional optional, Long l) {
        return l.longValue() <= ((Long) optional.get()).longValue();
    }

    void removeAcknowlegdedRanges(List list, AckFrame ackFrame) {
        if (list.isEmpty()) {
            return;
        }
        ListIterator listIterator = list.listIterator();
        ListIterator listIterator2 = ackFrame.getAcknowledgedRanges().listIterator();
        Range range = (Range) listIterator.next();
        while (listIterator2.hasNext()) {
            Range range2 = (Range) listIterator2.next();
            while (range.greaterThan(range2)) {
                if (!listIterator.hasNext()) {
                    return;
                } else {
                    range = (Range) listIterator.next();
                }
            }
            if (!range.lessThan(range2)) {
                if (range2.contains(range)) {
                    listIterator.remove();
                } else if (!range.properlyContains(range2)) {
                    listIterator.set(range.subtract(range2));
                }
            }
        }
    }

    public synchronized Optional generateAck() {
        int millis;
        try {
            Instant instant = this.newPacketsToAcknowlegdeSince;
            int i = 0;
            if (instant != null && this.pnSpace == PnSpace.App && (millis = (int) Duration.between(instant, this.clock.instant()).toMillis()) >= 0) {
                i = millis;
            }
            if (!this.rangesToAcknowledge.isEmpty()) {
                return Optional.of(new AckFrame(this.quicVersion, this.rangesToAcknowledge, i));
            }
            return Optional.empty();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void registerAckSendWithPacket(AckFrame ackFrame, long j) {
        this.ackSentWithPacket.put(Long.valueOf(j), ackFrame);
        this.newPacketsToAcknowledge = false;
        this.newPacketsToAcknowlegdeSince = null;
        this.acksNotSend = 0;
    }
}
