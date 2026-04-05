package tech.kwik.core.stream;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import org.telegram.tgnet.ConnectionsManager;
import tech.kwik.core.ConnectionConfig;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.QuicStream;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.frame.MaxDataFrame;
import tech.kwik.core.frame.MaxStreamsFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.ResetStreamFrame;
import tech.kwik.core.frame.StopSendingFrame;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.impl.ImplementationError;
import tech.kwik.core.impl.QuicClientConnectionImpl;
import tech.kwik.core.impl.QuicConnectionImpl;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class StreamManager {
    private static final Consumer NO_OP_CONSUMER = new Consumer() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda1
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            StreamManager.lambda$static$0((QuicStream) obj);
        }
    };
    private long absoluteBidirectionalStreamIdLimit;
    private long absoluteUnidirectionalStreamIdLimit;
    private final ExecutorService callbackExecutor;
    private volatile ConnectionConfig config;
    private final QuicConnectionImpl connection;
    private long cumulativeReceiveOffset;
    private volatile int currentBidirectionalStreamIdLimit;
    private volatile int currentUnidirectionalStreamIdLimit;
    private long flowControlIncrement;
    private long flowControlLastAdvertised;
    private volatile long flowControlMax;
    private volatile FlowControl flowController;
    private final Logger log;
    private volatile boolean maxOpenStreamsBidiUpdateQueued;
    private volatile boolean maxOpenStreamsUniUpdateQueued;
    private volatile Long maxStreamsAcceptedByPeerBidi;
    private volatile Long maxStreamsAcceptedByPeerUni;
    private volatile int nextPeerInitiatedBidirectionalStreamId;
    private volatile int nextPeerInitiatedUnidirectionalStreamId;
    private final Role role;
    private final Version quicVersion = Version.getDefault();
    private final Map streams = new ConcurrentHashMap();
    private final Semaphore openBidirectionalStreams = new Semaphore(0);
    private final Semaphore openUnidirectionalStreams = new Semaphore(0);
    private volatile Consumer peerInitiatedStreamCallback = NO_OP_CONSUMER;
    private final ReentrantLock maxOpenStreamsUpdateLock = new ReentrantLock();
    private final ReentrantLock updateFlowControlLock = new ReentrantLock();
    private final AtomicInteger nextStreamIdBidirectional = new AtomicInteger();
    private final AtomicInteger nextStreamIdUnidirectional = new AtomicInteger();

    interface QuicStreamSupplier {
        QuicStreamImpl apply(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(QuicStream quicStream) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateConnectionFlowControl$6(QuicFrame quicFrame) {
    }

    public StreamManager(QuicConnectionImpl quicConnectionImpl, Role role, Logger logger, ConnectionConfig connectionConfig, ExecutorService executorService) {
        this.connection = quicConnectionImpl;
        this.role = role;
        this.log = logger;
        initStreamIds();
        this.callbackExecutor = executorService;
        initialize(connectionConfig);
    }

    public void initialize(ConnectionConfig connectionConfig) {
        this.config = connectionConfig;
        this.currentUnidirectionalStreamIdLimit = computeMaxStreamIdLimit(connectionConfig.maxOpenPeerInitiatedUnidirectionalStreams(), this.role.other(), false);
        this.currentBidirectionalStreamIdLimit = computeMaxStreamIdLimit(connectionConfig.maxOpenPeerInitiatedBidirectionalStreams(), this.role.other(), true);
        this.absoluteUnidirectionalStreamIdLimit = computeMaxStreamIdLimit((int) Long.min(2147483647L, connectionConfig.maxTotalPeerInitiatedUnidirectionalStreams()), this.role.other(), false);
        this.absoluteBidirectionalStreamIdLimit = computeMaxStreamIdLimit((int) Long.min(2147483647L, connectionConfig.maxTotalPeerInitiatedBidirectionalStreams()), this.role.other(), true);
        initConnectionFlowControl(connectionConfig.maxConnectionBufferSize());
    }

    private int computeMaxStreamIdLimit(int i, Role role, boolean z) {
        if (i < 0) {
            return 0;
        }
        Role role2 = Role.Client;
        int i2 = (role == role2 && z) ? 0 : Integer.MIN_VALUE;
        Role role3 = Role.Server;
        if (role == role3 && z) {
            i2 = 1;
        }
        if (role == role2 && !z) {
            i2 = 2;
        }
        if (role == role3 && !z) {
            i2 = 3;
        }
        int i3 = (i * 4) + i2;
        return i3 > 0 ? i3 : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    private void initStreamIds() {
        AtomicInteger atomicInteger = this.nextStreamIdBidirectional;
        Role role = this.role;
        Role role2 = Role.Client;
        atomicInteger.set(role == role2 ? 0 : 1);
        this.nextStreamIdUnidirectional.set(this.role == role2 ? 2 : 3);
        this.nextPeerInitiatedUnidirectionalStreamId = this.role != role2 ? 2 : 3;
        this.nextPeerInitiatedBidirectionalStreamId = this.role != role2 ? 0 : 1;
    }

    protected void initConnectionFlowControl(long j) {
        this.flowControlMax = j;
        this.flowControlLastAdvertised = this.flowControlMax;
        this.flowControlIncrement = this.flowControlMax / 10;
    }

    public QuicStream createStream(boolean z) {
        try {
            return createStream(z, 10000L, TimeUnit.DAYS);
        } catch (TimeoutException unused) {
            throw new RuntimeException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ QuicStreamImpl lambda$createStream$1(int i) {
        return new QuicStreamImpl(this.quicVersion, i, this.role, this.connection, this, this.flowController, this.log);
    }

    public QuicStream createStream(boolean z, long j, TimeUnit timeUnit) {
        return createStream(z, j, timeUnit, new QuicStreamSupplier() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda2
            @Override // tech.kwik.core.stream.StreamManager.QuicStreamSupplier
            public final QuicStreamImpl apply(int i) {
                return this.f$0.lambda$createStream$1(i);
            }
        });
    }

    private QuicStreamImpl createStream(boolean z, long j, TimeUnit timeUnit, QuicStreamSupplier quicStreamSupplier) throws TimeoutException {
        boolean zTryAcquire;
        try {
            if (z) {
                zTryAcquire = this.openBidirectionalStreams.tryAcquire(j, timeUnit);
            } else {
                zTryAcquire = this.openUnidirectionalStreams.tryAcquire(j, timeUnit);
            }
            if (!zTryAcquire) {
                throw new TimeoutException();
            }
            int iGenerateStreamId = generateStreamId(z);
            QuicStreamImpl quicStreamImplApply = quicStreamSupplier.apply(iGenerateStreamId);
            this.streams.put(Integer.valueOf(iGenerateStreamId), quicStreamImplApply);
            return quicStreamImplApply;
        } catch (InterruptedException unused) {
            this.log.debug("blocked createStream operation is interrupted");
            throw new TimeoutException("operation interrupted");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ QuicStreamImpl lambda$createEarlyDataStream$2(int i) {
        return new EarlyDataStream(this.quicVersion, i, (QuicClientConnectionImpl) this.connection, this, this.flowController, this.log);
    }

    public EarlyDataStream createEarlyDataStream(boolean z) {
        try {
            return (EarlyDataStream) createStream(z, 0L, TimeUnit.MILLISECONDS, new QuicStreamSupplier() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda3
                @Override // tech.kwik.core.stream.StreamManager.QuicStreamSupplier
                public final QuicStreamImpl apply(int i) {
                    return this.f$0.lambda$createEarlyDataStream$2(i);
                }
            });
        } catch (TimeoutException unused) {
            return null;
        }
    }

    private int generateStreamId(boolean z) {
        if (z) {
            return this.nextStreamIdBidirectional.getAndAdd(4);
        }
        return this.nextStreamIdUnidirectional.getAndAdd(4);
    }

    public void setFlowController(FlowControl flowControl) {
        this.flowController = flowControl;
    }

    public void process(StreamFrame streamFrame) {
        int streamId = streamFrame.getStreamId();
        QuicStreamImpl quicStreamImpl = (QuicStreamImpl) this.streams.get(Integer.valueOf(streamId));
        checkConnectionFlowControl(quicStreamImpl, streamFrame);
        if (quicStreamImpl != null) {
            this.cumulativeReceiveOffset += quicStreamImpl.addStreamData(streamFrame);
            return;
        }
        if (isPeerInitiated(streamId)) {
            QuicStreamImpl quicStreamImplCreatePeerInitiatedStream = createPeerInitiatedStream(streamId);
            if (quicStreamImplCreatePeerInitiatedStream != null) {
                this.cumulativeReceiveOffset += quicStreamImplCreatePeerInitiatedStream.addStreamData(streamFrame);
                return;
            }
            return;
        }
        this.log.warn("Receiving frame for non-existent stream " + streamId);
    }

    private QuicStreamImpl createPeerInitiatedStream(final int i) throws TransportError {
        if ((isUni(i) && i < this.currentUnidirectionalStreamIdLimit) || (isBidi(i) && i < this.currentBidirectionalStreamIdLimit)) {
            if (isUni(i)) {
                createPeerInitiatedStreams(i, this.nextPeerInitiatedUnidirectionalStreamId, new Runnable() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$createPeerInitiatedStream$3(i);
                    }
                });
            } else {
                createPeerInitiatedStreams(i, this.nextPeerInitiatedBidirectionalStreamId, new Runnable() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$createPeerInitiatedStream$4(i);
                    }
                });
            }
            return (QuicStreamImpl) this.streams.get(Integer.valueOf(i));
        }
        throw new TransportError(QuicConstants$TransportErrorCode.STREAM_LIMIT_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPeerInitiatedStream$3(int i) {
        this.nextPeerInitiatedUnidirectionalStreamId = i + 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPeerInitiatedStream$4(int i) {
        this.nextPeerInitiatedBidirectionalStreamId = i + 4;
    }

    private void createPeerInitiatedStreams(int i, int i2, Runnable runnable) {
        if (i >= i2) {
            while (i2 <= i) {
                final QuicStreamImpl quicStreamImpl = new QuicStreamImpl(this.quicVersion, i2, this.role, this.connection, this, this.flowController, this.log);
                this.streams.put(Integer.valueOf(i2), quicStreamImpl);
                this.callbackExecutor.submit(new Runnable() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$createPeerInitiatedStreams$5(quicStreamImpl);
                    }
                });
                i2 += 4;
            }
            runnable.run();
            return;
        }
        this.log.warn("Receiving data for already closed peer-initiated stream " + i + " (ignoring)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createPeerInitiatedStreams$5(QuicStreamImpl quicStreamImpl) {
        this.peerInitiatedStreamCallback.accept(quicStreamImpl);
    }

    public void process(StopSendingFrame stopSendingFrame) {
        QuicStreamImpl quicStreamImpl = (QuicStreamImpl) this.streams.get(Integer.valueOf(stopSendingFrame.getStreamId()));
        if (quicStreamImpl != null) {
            quicStreamImpl.resetStream(stopSendingFrame.getErrorCode());
        }
    }

    public void process(ResetStreamFrame resetStreamFrame) {
        QuicStreamImpl quicStreamImpl = (QuicStreamImpl) this.streams.get(Integer.valueOf(resetStreamFrame.getStreamId()));
        if (quicStreamImpl != null) {
            this.cumulativeReceiveOffset += quicStreamImpl.terminateStream(resetStreamFrame.getErrorCode(), resetStreamFrame.getFinalSize());
        }
    }

    public void updateConnectionFlowControl(int i) {
        try {
            this.updateFlowControlLock.lock();
            this.flowControlMax += (long) i;
            if (this.flowControlMax - this.flowControlLastAdvertised > this.flowControlIncrement) {
                this.connection.send(new MaxDataFrame(this.flowControlMax), new Consumer() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda7
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        StreamManager.lambda$updateConnectionFlowControl$6((QuicFrame) obj);
                    }
                }, true);
                this.flowControlLastAdvertised = this.flowControlMax;
            }
        } finally {
            this.updateFlowControlLock.unlock();
        }
    }

    private void checkConnectionFlowControl(QuicStreamImpl quicStreamImpl, StreamFrame streamFrame) throws TransportError {
        if (quicStreamImpl != null || isNewPeerInitiated(streamFrame.getStreamId())) {
            long receivedMaxOffset = quicStreamImpl != null ? quicStreamImpl.getReceivedMaxOffset() : 0L;
            if (streamFrame.getUpToOffset() > receivedMaxOffset) {
                long upToOffset = streamFrame.getUpToOffset() - receivedMaxOffset;
                if (this.cumulativeReceiveOffset + upToOffset <= this.flowControlMax) {
                    return;
                }
                this.log.error("Flow control error on stream: " + streamFrame.getStreamId() + StringUtils.PROCESS_POSTFIX_DELIMITER + this.cumulativeReceiveOffset + " + " + upToOffset + " > " + this.flowControlMax);
                throw new TransportError(QuicConstants$TransportErrorCode.FLOW_CONTROL_ERROR);
            }
        }
    }

    private boolean isNewPeerInitiated(int i) {
        return isPeerInitiated(i) && ((isUni(i) && i >= this.nextPeerInitiatedUnidirectionalStreamId) || (isBidi(i) && i >= this.nextPeerInitiatedBidirectionalStreamId));
    }

    void streamClosed(int i) {
        this.streams.remove(Integer.valueOf(i));
        if (isPeerInitiated(i)) {
            increaseMaxOpenStreams(i);
        }
    }

    private void increaseMaxOpenStreams(int i) {
        try {
            this.maxOpenStreamsUpdateLock.lock();
            if (isUni(i) && this.currentUnidirectionalStreamIdLimit + 4 < this.absoluteUnidirectionalStreamIdLimit) {
                this.currentUnidirectionalStreamIdLimit += 4;
                if (!this.maxOpenStreamsUniUpdateQueued) {
                    this.connection.send(new Function() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda4
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return this.f$0.createMaxStreamsUpdateUni(((Integer) obj).intValue());
                        }
                    }, 9, EncryptionLevel.App, new StreamManager$$ExternalSyntheticLambda5(this));
                    this.maxOpenStreamsUniUpdateQueued = true;
                }
            } else if (isBidi(i) && this.currentBidirectionalStreamIdLimit + 4 < this.absoluteBidirectionalStreamIdLimit) {
                this.currentBidirectionalStreamIdLimit += 4;
                if (!this.maxOpenStreamsBidiUpdateQueued) {
                    this.connection.send(new Function() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda6
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return this.f$0.createMaxStreamsUpdateBidi(((Integer) obj).intValue());
                        }
                    }, 9, EncryptionLevel.App, new StreamManager$$ExternalSyntheticLambda5(this));
                    this.maxOpenStreamsBidiUpdateQueued = true;
                }
            }
            this.maxOpenStreamsUpdateLock.unlock();
        } catch (Throwable th) {
            this.maxOpenStreamsUpdateLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QuicFrame createMaxStreamsUpdateUni(int i) {
        if (i < 9) {
            throw new ImplementationError();
        }
        try {
            this.maxOpenStreamsUpdateLock.lock();
            this.maxOpenStreamsUniUpdateQueued = false;
            this.maxOpenStreamsUpdateLock.unlock();
            return new MaxStreamsFrame(this.currentUnidirectionalStreamIdLimit / 4, false);
        } catch (Throwable th) {
            this.maxOpenStreamsUpdateLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QuicFrame createMaxStreamsUpdateBidi(int i) {
        if (i < 9) {
            throw new ImplementationError();
        }
        try {
            this.maxOpenStreamsUpdateLock.lock();
            this.maxOpenStreamsBidiUpdateQueued = false;
            this.maxOpenStreamsUpdateLock.unlock();
            return new MaxStreamsFrame(this.currentBidirectionalStreamIdLimit / 4, true);
        } catch (Throwable th) {
            this.maxOpenStreamsUpdateLock.unlock();
            throw th;
        }
    }

    void retransmitMaxStreams(QuicFrame quicFrame) {
        if (((MaxStreamsFrame) quicFrame).isAppliesToBidirectional()) {
            this.connection.send(createMaxStreamsUpdateBidi(ConnectionsManager.DEFAULT_DATACENTER_ID), new StreamManager$$ExternalSyntheticLambda5(this));
        } else {
            this.connection.send(createMaxStreamsUpdateUni(ConnectionsManager.DEFAULT_DATACENTER_ID), new StreamManager$$ExternalSyntheticLambda5(this));
        }
    }

    private boolean isPeerInitiated(int i) {
        return i % 2 == (this.role == Role.Client ? 1 : 0);
    }

    private boolean isUni(int i) {
        return i % 4 > 1;
    }

    private boolean isBidi(int i) {
        return i % 4 < 2;
    }

    public void process(MaxStreamsFrame maxStreamsFrame) {
        if (maxStreamsFrame.isAppliesToBidirectional()) {
            if (maxStreamsFrame.getMaxStreams() > this.maxStreamsAcceptedByPeerBidi.longValue()) {
                int maxStreams = (int) (maxStreamsFrame.getMaxStreams() - this.maxStreamsAcceptedByPeerBidi.longValue());
                this.log.debug("increased max bidirectional streams with " + maxStreams + " to " + maxStreamsFrame.getMaxStreams());
                this.maxStreamsAcceptedByPeerBidi = Long.valueOf(maxStreamsFrame.getMaxStreams());
                this.openBidirectionalStreams.release(maxStreams);
                return;
            }
            return;
        }
        if (maxStreamsFrame.getMaxStreams() > this.maxStreamsAcceptedByPeerUni.longValue()) {
            int maxStreams2 = (int) (maxStreamsFrame.getMaxStreams() - this.maxStreamsAcceptedByPeerUni.longValue());
            this.log.debug("increased max unidirectional streams with " + maxStreams2 + " to " + maxStreamsFrame.getMaxStreams());
            this.maxStreamsAcceptedByPeerUni = Long.valueOf(maxStreamsFrame.getMaxStreams());
            this.openUnidirectionalStreams.release(maxStreams2);
        }
    }

    public void abortAll() {
        this.streams.values().stream().forEach(new Consumer() { // from class: tech.kwik.core.stream.StreamManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((QuicStreamImpl) obj).abort();
            }
        });
    }

    public void setPeerInitiatedStreamCallback(Consumer consumer) {
        if (consumer != null) {
            this.peerInitiatedStreamCallback = consumer;
        } else {
            this.peerInitiatedStreamCallback = NO_OP_CONSUMER;
        }
    }

    public void setInitialMaxStreamsBidi(long j) {
        if (this.maxStreamsAcceptedByPeerBidi == null || j >= this.maxStreamsAcceptedByPeerBidi.longValue()) {
            this.log.debug("Initial max bidirectional stream: " + j);
            this.maxStreamsAcceptedByPeerBidi = Long.valueOf(j);
            if (j > 2147483647L) {
                this.log.error("Server initial max streams bidirectional is larger than supported; limiting to 2147483647");
                j = 2147483647L;
            }
            this.openBidirectionalStreams.release((int) j);
            return;
        }
        this.log.error("Attempt to reduce value of initial_max_streams_bidi from " + this.maxStreamsAcceptedByPeerBidi + " to " + j + "; ignoring.");
    }

    public void setInitialMaxStreamsUni(long j) {
        if (this.maxStreamsAcceptedByPeerUni == null || j >= this.maxStreamsAcceptedByPeerUni.longValue()) {
            this.log.debug("Initial max unidirectional stream: " + j);
            this.maxStreamsAcceptedByPeerUni = Long.valueOf(j);
            if (j > 2147483647L) {
                this.log.error("Server initial max streams unidirectional is larger than supported; limiting to 2147483647");
                j = 2147483647L;
            }
            this.openUnidirectionalStreams.release((int) j);
            return;
        }
        this.log.error("Attempt to reduce value of initial_max_streams_uni from " + this.maxStreamsAcceptedByPeerUni + " to " + j + "; ignoring.");
    }

    public long getMaxUnidirectionalStreamBufferSize() {
        return this.config.maxUnidirectionalStreamBufferSize();
    }

    public long getMaxBidirectionalStreamBufferSize() {
        return this.config.maxBidirectionalStreamBufferSize();
    }

    public void setDefaultBidirectionalStreamReceiveBufferSize(long j) {
        this.config = ConnectionConfigImpl.cloneWithMaxBidirectionalStreamReceiveBufferSize(this.config, j);
    }
}
