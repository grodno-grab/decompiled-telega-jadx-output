package tech.kwik.core.send;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import j$.time.Clock;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ConcurrentModificationException;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.frame.PathResponseFrame;
import tech.kwik.core.frame.PingFrame;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: loaded from: classes5.dex */
public class SendRequestQueue {
    private volatile boolean cleared;
    private final Clock clock;
    private final EncryptionLevel encryptionLevel;
    private Instant nextAckTime;
    private Deque requestQueue = new ConcurrentLinkedDeque();
    private Deque probeQueue = new ConcurrentLinkedDeque();
    private final Object ackLock = new Object();

    public SendRequestQueue(Clock clock, EncryptionLevel encryptionLevel) {
        this.clock = clock;
        this.encryptionLevel = encryptionLevel;
    }

    public void addRequest(QuicFrame quicFrame, Consumer consumer) {
        if (!(quicFrame instanceof PathResponseFrame) || this.requestQueue.stream().filter(new Predicate() { // from class: tech.kwik.core.send.SendRequestQueue$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SendRequestQueue.lambda$addRequest$0((SendRequest) obj);
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.send.SendRequestQueue$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SendRequestQueue.lambda$addRequest$1((SendRequest) obj);
            }
        }).count() < 256) {
            this.requestQueue.addLast(new FixedFrameSendRequest(quicFrame, consumer));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$addRequest$0(SendRequest sendRequest) {
        return sendRequest instanceof FixedFrameSendRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$addRequest$1(SendRequest sendRequest) {
        return ((FixedFrameSendRequest) sendRequest).getFrameType().equals(PathResponseFrame.class);
    }

    public void addAckRequest() {
        synchronized (this.ackLock) {
            this.nextAckTime = this.clock.instant();
        }
    }

    public void addAckRequest(int i) {
        Instant instantPlusMillis = this.clock.instant().plusMillis(i);
        synchronized (this.ackLock) {
            try {
                Instant instant = this.nextAckTime;
                if (instant == null || instantPlusMillis.isBefore(instant)) {
                    this.nextAckTime = instantPlusMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addProbeRequest(List list) {
        this.probeQueue.addLast(list);
    }

    public boolean hasProbe() {
        return !this.probeQueue.isEmpty();
    }

    public boolean hasProbeWithData() {
        List list = (List) this.probeQueue.peekFirst();
        return (list == null || list.isEmpty()) ? false : true;
    }

    public List getProbe() {
        List list = (List) this.probeQueue.pollFirst();
        return list != null ? list : TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{new PingFrame()});
    }

    public boolean mustAndWillSendAck() {
        boolean z;
        Instant instant = this.clock.instant();
        synchronized (this.ackLock) {
            try {
                Instant instant2 = this.nextAckTime;
                z = instant2 != null && (instant.isAfter(instant2) || Duration.between(instant, this.nextAckTime).toMillis() < 1);
                if (z) {
                    this.nextAckTime = null;
                }
            } finally {
            }
        }
        return z;
    }

    public Instant nextDelayedSend() {
        Instant instant;
        synchronized (this.ackLock) {
            instant = this.nextAckTime;
        }
        return instant;
    }

    public void addRequest(Function function, int i, Consumer consumer) {
        this.requestQueue.addLast(new FrameSupplierSendRequest(i, function, consumer));
    }

    public boolean hasRequests() {
        return !this.requestQueue.isEmpty();
    }

    public Optional next(int i) {
        if (i < 1) {
            return Optional.empty();
        }
        try {
            Iterator it = this.requestQueue.iterator();
            while (it.hasNext()) {
                SendRequest sendRequest = (SendRequest) it.next();
                if (sendRequest.getEstimatedSize() <= i) {
                    it.remove();
                    return Optional.of(sendRequest);
                }
            }
            return Optional.empty();
        } catch (ConcurrentModificationException e) {
            if (this.cleared) {
                return Optional.empty();
            }
            throw e;
        }
    }

    public void clear() {
        clear(true);
    }

    public void clear(boolean z) {
        this.cleared = true;
        this.requestQueue.clear();
        this.probeQueue.clear();
        if (z) {
            synchronized (this.ackLock) {
                this.nextAckTime = null;
            }
        }
    }

    public boolean isEmpty(boolean z) {
        boolean z2;
        if (z) {
            return this.requestQueue.isEmpty();
        }
        synchronized (this.ackLock) {
            try {
                z2 = this.requestQueue.isEmpty() && this.nextAckTime == null;
            } finally {
            }
        }
        return z2;
    }

    public String toString() {
        return "SendRequestQueue[" + this.encryptionLevel + "]";
    }
}
