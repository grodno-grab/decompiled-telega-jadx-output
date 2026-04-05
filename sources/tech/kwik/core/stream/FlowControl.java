package tech.kwik.core.stream;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.QuicStream;
import tech.kwik.core.frame.MaxDataFrame;
import tech.kwik.core.frame.MaxStreamDataFrame;
import tech.kwik.core.impl.ImplementationError;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.TransportParameters;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class FlowControl {
    private final long initialMaxData;
    private final long initialMaxStreamDataBidiLocal;
    private final long initialMaxStreamDataBidiRemote;
    private final long initialMaxStreamDataUni;
    private final Logger log;
    private long maxDataAllowed;
    private int maxOpenedStreamId;
    private final Role role;
    private final Map streamListeners = new ConcurrentHashMap();
    private long maxDataAssigned = 0;
    private Map maxStreamDataAllowed = new HashMap();
    private Map maxStreamDataAssigned = new HashMap();

    public FlowControl(Role role, long j, long j2, long j3, long j4, Logger logger) {
        this.role = role;
        this.initialMaxData = j;
        this.initialMaxStreamDataBidiLocal = j2;
        this.initialMaxStreamDataBidiRemote = j3;
        this.initialMaxStreamDataUni = j4;
        this.log = logger;
        this.maxDataAllowed = j;
    }

    public long increaseFlowControlLimit(QuicStream quicStream, long j) {
        long jLongValue;
        int streamId = quicStream.getStreamId();
        synchronized (this) {
            try {
                long jCurrentStreamCredits = currentStreamCredits(quicStream);
                long jLongValue2 = j - ((Long) this.maxStreamDataAssigned.get(Integer.valueOf(streamId))).longValue();
                long jMin = Long.min(jLongValue2, jCurrentStreamCredits);
                if (jLongValue2 < 0) {
                    throw new IllegalArgumentException();
                }
                this.maxDataAssigned += jMin;
                jLongValue = ((Long) this.maxStreamDataAssigned.get(Integer.valueOf(streamId))).longValue() + jMin;
                this.maxStreamDataAssigned.put(Integer.valueOf(streamId), Long.valueOf(jLongValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        return jLongValue;
    }

    public long getFlowControlLimit(QuicStream quicStream) {
        long jLongValue;
        synchronized (this) {
            jLongValue = ((Long) this.maxStreamDataAssigned.get(Integer.valueOf(quicStream.getStreamId()))).longValue() + currentStreamCredits(quicStream);
        }
        return jLongValue;
    }

    public BlockReason getFlowControlBlockReason(QuicStream quicStream) {
        int streamId = quicStream.getStreamId();
        if (!this.maxStreamDataAllowed.containsKey(Integer.valueOf(streamId))) {
            return BlockReason.NOT_BLOCKED;
        }
        if (((Long) this.maxStreamDataAssigned.get(Integer.valueOf(streamId))).equals(this.maxStreamDataAllowed.get(Integer.valueOf(streamId)))) {
            return BlockReason.STREAM_DATA_BLOCKED;
        }
        if (this.maxDataAllowed == this.maxDataAssigned) {
            return BlockReason.DATA_BLOCKED;
        }
        return BlockReason.NOT_BLOCKED;
    }

    public long getConnectionDataLimit() {
        return this.maxDataAllowed;
    }

    public synchronized void updateInitialValues(final TransportParameters transportParameters) {
        try {
            if (this.role == Role.Server) {
                throw new ImplementationError();
            }
            long initialMaxData = transportParameters.getInitialMaxData();
            long j = this.initialMaxData;
            if (initialMaxData > j) {
                this.log.info("Increasing initial max data from " + j + " to " + transportParameters.getInitialMaxData());
                if (transportParameters.getInitialMaxData() > this.maxDataAllowed) {
                    this.maxDataAllowed = transportParameters.getInitialMaxData();
                }
            } else {
                long initialMaxData2 = transportParameters.getInitialMaxData();
                long j2 = this.initialMaxData;
                if (initialMaxData2 < j2) {
                    this.log.error("Ignoring attempt to reduce initial max data from " + j2 + " to " + transportParameters.getInitialMaxData());
                }
            }
            long initialMaxStreamDataBidiLocal = transportParameters.getInitialMaxStreamDataBidiLocal();
            long j3 = this.initialMaxStreamDataBidiLocal;
            if (initialMaxStreamDataBidiLocal > j3) {
                this.log.info("Increasing initial max data from " + j3 + " to " + transportParameters.getInitialMaxStreamDataBidiLocal());
                this.maxStreamDataAllowed.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return FlowControl.lambda$updateInitialValues$0((Map.Entry) obj);
                    }
                }).forEach(new Consumer() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda2
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$updateInitialValues$1(transportParameters, (Map.Entry) obj);
                    }
                });
            } else {
                long initialMaxStreamDataBidiLocal2 = transportParameters.getInitialMaxStreamDataBidiLocal();
                long j4 = this.initialMaxStreamDataBidiLocal;
                if (initialMaxStreamDataBidiLocal2 < j4) {
                    this.log.error("Ignoring attempt to reduce max data from " + j4 + " to " + transportParameters.getInitialMaxStreamDataBidiLocal());
                }
            }
            long initialMaxStreamDataBidiRemote = transportParameters.getInitialMaxStreamDataBidiRemote();
            long j5 = this.initialMaxStreamDataBidiRemote;
            if (initialMaxStreamDataBidiRemote > j5) {
                this.log.info("Increasing initial max data from " + j5 + " to " + transportParameters.getInitialMaxStreamDataBidiRemote());
                this.maxStreamDataAllowed.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda3
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return FlowControl.lambda$updateInitialValues$2((Map.Entry) obj);
                    }
                }).forEach(new Consumer() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$updateInitialValues$3(transportParameters, (Map.Entry) obj);
                    }
                });
            } else {
                long initialMaxStreamDataBidiRemote2 = transportParameters.getInitialMaxStreamDataBidiRemote();
                long j6 = this.initialMaxStreamDataBidiRemote;
                if (initialMaxStreamDataBidiRemote2 < j6) {
                    this.log.error("Ignoring attempt to reduce max data from " + j6 + " to " + transportParameters.getInitialMaxStreamDataBidiRemote());
                }
            }
            long initialMaxStreamDataUni = transportParameters.getInitialMaxStreamDataUni();
            long j7 = this.initialMaxStreamDataUni;
            if (initialMaxStreamDataUni > j7) {
                this.log.info("Increasing initial max data from " + j7 + " to " + transportParameters.getInitialMaxStreamDataUni());
                this.maxStreamDataAllowed.entrySet().stream().filter(new Predicate() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda5
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return FlowControl.lambda$updateInitialValues$4((Map.Entry) obj);
                    }
                }).forEach(new Consumer() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda6
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$updateInitialValues$5(transportParameters, (Map.Entry) obj);
                    }
                });
            } else {
                long initialMaxStreamDataUni2 = transportParameters.getInitialMaxStreamDataUni();
                long j8 = this.initialMaxStreamDataUni;
                if (initialMaxStreamDataUni2 < j8) {
                    this.log.error("Ignoring attempt to reduce max data from " + j8 + " to " + transportParameters.getInitialMaxStreamDataUni());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateInitialValues$0(Map.Entry entry) {
        return ((Integer) entry.getKey()).intValue() % 4 == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateInitialValues$1(TransportParameters transportParameters, Map.Entry entry) {
        if (transportParameters.getInitialMaxStreamDataBidiLocal() > ((Long) entry.getValue()).longValue()) {
            this.maxStreamDataAllowed.put((Integer) entry.getKey(), Long.valueOf(transportParameters.getInitialMaxStreamDataBidiLocal()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateInitialValues$2(Map.Entry entry) {
        return ((Integer) entry.getKey()).intValue() % 4 == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateInitialValues$3(TransportParameters transportParameters, Map.Entry entry) {
        if (transportParameters.getInitialMaxStreamDataBidiRemote() > ((Long) entry.getValue()).longValue()) {
            this.maxStreamDataAllowed.put((Integer) entry.getKey(), Long.valueOf(transportParameters.getInitialMaxStreamDataBidiRemote()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateInitialValues$4(Map.Entry entry) {
        return ((Integer) entry.getKey()).intValue() % 4 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateInitialValues$5(TransportParameters transportParameters, Map.Entry entry) {
        if (transportParameters.getInitialMaxStreamDataUni() > ((Long) entry.getValue()).longValue()) {
            this.maxStreamDataAllowed.put((Integer) entry.getKey(), Long.valueOf(transportParameters.getInitialMaxStreamDataUni()));
        }
    }

    public void register(QuicStream quicStream, FlowControlUpdateListener flowControlUpdateListener) {
        this.streamListeners.put(Integer.valueOf(quicStream.getStreamId()), flowControlUpdateListener);
    }

    public void unregister(QuicStream quicStream) {
        this.streamListeners.remove(Integer.valueOf(quicStream.getStreamId()));
    }

    public void streamOpened(QuicStream quicStream) {
        int streamId = quicStream.getStreamId();
        synchronized (this) {
            try {
                if (!this.maxStreamDataAllowed.containsKey(Integer.valueOf(streamId))) {
                    this.maxStreamDataAllowed.put(Integer.valueOf(streamId), Long.valueOf(determineInitialMaxStreamData(quicStream)));
                    this.maxStreamDataAssigned.put(Integer.valueOf(streamId), 0L);
                }
                if (streamId > this.maxOpenedStreamId) {
                    this.maxOpenedStreamId = streamId;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void streamClosed(QuicStream quicStream) {
        int streamId = quicStream.getStreamId();
        synchronized (this) {
            this.maxStreamDataAssigned.remove(Integer.valueOf(streamId));
            this.maxStreamDataAllowed.remove(Integer.valueOf(streamId));
        }
    }

    private long determineInitialMaxStreamData(QuicStream quicStream) {
        if (quicStream.isUnidirectional()) {
            return this.initialMaxStreamDataUni;
        }
        Role role = this.role;
        Role role2 = Role.Client;
        if (role != role2 || !quicStream.isClientInitiatedBidirectional()) {
            Role role3 = this.role;
            Role role4 = Role.Server;
            if (role3 != role4 || !quicStream.isServerInitiatedBidirectional()) {
                if ((this.role == role2 && quicStream.isServerInitiatedBidirectional()) || (this.role == role4 && quicStream.isClientInitiatedBidirectional())) {
                    return this.initialMaxStreamDataBidiLocal;
                }
                throw new ImplementationError();
            }
        }
        return this.initialMaxStreamDataBidiRemote;
    }

    private long currentStreamCredits(QuicStream quicStream) {
        int streamId = quicStream.getStreamId();
        long jLongValue = ((Long) this.maxStreamDataAllowed.get(Integer.valueOf(streamId))).longValue() - ((Long) this.maxStreamDataAssigned.get(Integer.valueOf(streamId))).longValue();
        long j = this.maxDataAllowed - this.maxDataAssigned;
        return jLongValue > j ? j : jLongValue;
    }

    public void process(MaxDataFrame maxDataFrame) {
        synchronized (this) {
            try {
                long maxData = maxDataFrame.getMaxData();
                long j = this.maxDataAllowed;
                if (maxData > j) {
                    boolean z = j == this.maxDataAssigned;
                    this.maxDataAllowed = maxDataFrame.getMaxData();
                    if (z) {
                        this.streamListeners.forEach(new BiConsumer() { // from class: tech.kwik.core.stream.FlowControl$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                this.f$0.lambda$process$6((Integer) obj, (FlowControlUpdateListener) obj2);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$6(Integer num, FlowControlUpdateListener flowControlUpdateListener) {
        if (((Long) this.maxStreamDataAssigned.get(num)).equals(this.maxStreamDataAllowed.get(num))) {
            return;
        }
        flowControlUpdateListener.streamNotBlocked(num.intValue());
    }

    public void process(MaxStreamDataFrame maxStreamDataFrame) {
        synchronized (this) {
            try {
                int streamId = maxStreamDataFrame.getStreamId();
                long maxData = maxStreamDataFrame.getMaxData();
                if (this.maxStreamDataAllowed.containsKey(Integer.valueOf(streamId))) {
                    if (maxData > ((Long) this.maxStreamDataAllowed.get(Integer.valueOf(streamId))).longValue()) {
                        boolean z = ((Long) this.maxStreamDataAssigned.get(Integer.valueOf(streamId))).longValue() == ((Long) this.maxStreamDataAllowed.get(Integer.valueOf(streamId))).longValue() && this.maxDataAssigned != this.maxDataAllowed;
                        this.maxStreamDataAllowed.put(Integer.valueOf(streamId), Long.valueOf(maxData));
                        if (z) {
                            ((FlowControlUpdateListener) this.streamListeners.get(Integer.valueOf(streamId))).streamNotBlocked(streamId);
                        }
                    }
                } else if (locallyInitiated(streamId) && streamId > this.maxOpenedStreamId) {
                    throw new TransportError(QuicConstants$TransportErrorCode.STREAM_STATE_ERROR);
                }
            } finally {
            }
        }
    }

    private boolean locallyInitiated(int i) {
        return this.role == Role.Client ? i % 2 == 0 : i % 2 == 1;
    }
}
