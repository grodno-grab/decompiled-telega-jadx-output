package tech.kwik.core.impl;

import j$.time.Instant;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import tech.kwik.agent15.TlsProtocolException;
import tech.kwik.agent15.alert.ErrorAlert;
import tech.kwik.agent15.engine.TlsEngine;
import tech.kwik.core.ConnectionConfig;
import tech.kwik.core.ConnectionEstablishedEvent;
import tech.kwik.core.ConnectionTerminatedEvent;
import tech.kwik.core.QuicConnection;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.QuicStream;
import tech.kwik.core.ack.GlobalAckGenerator;
import tech.kwik.core.cid.ConnectionIdManager;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.concurrent.DaemonThreadFactory;
import tech.kwik.core.crypto.ConnectionSecrets;
import tech.kwik.core.crypto.CryptoStream;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.frame.ConnectionCloseFrame;
import tech.kwik.core.frame.CryptoFrame;
import tech.kwik.core.frame.DataBlockedFrame;
import tech.kwik.core.frame.DatagramFrame;
import tech.kwik.core.frame.FrameProcessor;
import tech.kwik.core.frame.MaxDataFrame;
import tech.kwik.core.frame.MaxStreamDataFrame;
import tech.kwik.core.frame.MaxStreamsFrame;
import tech.kwik.core.frame.NewConnectionIdFrame;
import tech.kwik.core.frame.Padding;
import tech.kwik.core.frame.PathChallengeFrame;
import tech.kwik.core.frame.PathResponseFrame;
import tech.kwik.core.frame.PingFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.ResetStreamFrame;
import tech.kwik.core.frame.StopSendingFrame;
import tech.kwik.core.frame.StreamDataBlockedFrame;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.frame.StreamsBlockedFrame;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.BasePacketFilter;
import tech.kwik.core.packet.PacketFilter;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.recovery.RecoveryManager;
import tech.kwik.core.send.Sender;
import tech.kwik.core.send.SenderImpl;
import tech.kwik.core.stream.FlowControl;
import tech.kwik.core.stream.StreamManager;
import tech.kwik.core.util.Bytes;
import tech.kwik.core.util.ProgressivelyIncreasingRateLimiter;
import tech.kwik.core.util.RateLimiter;

/* JADX INFO: loaded from: classes5.dex */
public abstract class QuicConnectionImpl implements QuicConnection, PacketProcessor, FrameProcessor, PacketFilter {
    protected final ExecutorService callbackThread;
    private RateLimiter closeFramesSendRateLimiter;
    protected final ConnectionSecrets connectionSecrets;
    protected volatile Status connectionState;
    protected volatile EncryptionLevel currentEncryptionLevel;
    private volatile Consumer datagramHandler;
    private volatile ExecutorService datagramHandlerExecutor;
    protected volatile FlowControl flowController;
    protected IdleTimer idleTimer;
    private volatile ConnectionCloseFrame lastConnectionCloseFrameSent;
    protected final Logger log;
    private volatile int maxDatagramFrameSize;
    protected final PacketFilter processorChain;
    protected final VersionHolder quicVersion;
    private FrameReceivedListener recoveryManager;
    private final Role role;
    private final ScheduledExecutorService scheduler;
    protected final boolean useStrictSmallestAllowedMaximumDatagramSize;
    protected VersionNegotiationStatus versionNegotiationStatus = VersionNegotiationStatus.NotStarted;
    protected volatile HandshakeState handshakeState = HandshakeState.Initial;
    protected final Object handshakeStateLock = new Object();
    protected List handshakeStateListeners = new CopyOnWriteArrayList();
    protected final List postProcessingActions = new ArrayList();
    protected final List cryptoStreams = new ArrayList();
    protected volatile int peerAckDelayExponent = 3;
    protected volatile DatagramExtensionStatus datagramExtensionStatus = DatagramExtensionStatus.Disabled;

    protected enum DatagramExtensionStatus {
        Disabled,
        Enable,
        Enabled,
        EnabledReceiveOnly
    }

    protected enum ErrorType {
        QUIC_LAYER_ERROR,
        APPLICATION_ERROR
    }

    public enum VersionNegotiationStatus {
        NotStarted,
        VersionChangeUnconfirmed,
        VersionNegotiated
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$process$3(QuicFrame quicFrame) {
    }

    public abstract void abortConnection(Throwable th);

    protected abstract PacketFilter createProcessorChain();

    protected abstract void cryptoProcessingErrorOcurred(Exception exc);

    protected void emit(ConnectionEstablishedEvent connectionEstablishedEvent) {
    }

    protected abstract GlobalAckGenerator getAckGenerator();

    protected abstract ConnectionIdManager getConnectionIdManager();

    public abstract byte[] getDestinationConnectionId();

    protected abstract SenderImpl getSender();

    public abstract byte[] getSourceConnectionId();

    protected abstract StreamManager getStreamManager();

    protected abstract TlsEngine getTlsEngine();

    protected void peerClosedWithError(ConnectionCloseFrame connectionCloseFrame) {
    }

    protected void postProcessCrypto(CryptoFrame cryptoFrame, QuicPacket quicPacket, Instant instant) {
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(Padding padding, QuicPacket quicPacket, PacketMetaData packetMetaData) {
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(PathResponseFrame pathResponseFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(PingFrame pingFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
    }

    protected abstract boolean usingIPv4();

    public enum Status {
        Created,
        Handshaking,
        Connected,
        Closing,
        Draining,
        Closed,
        Failed,
        Error;

        public boolean closingOrDraining() {
            return this == Closing || this == Draining || this == Closed || this == Failed || this == Error;
        }

        public boolean isClosing() {
            return this == Closing;
        }
    }

    protected QuicConnectionImpl(Version version, Role role, Path path, Logger logger, ConnectionConfig connectionConfig) {
        VersionHolder versionHolder = new VersionHolder(version);
        this.quicVersion = versionHolder;
        this.role = role;
        this.log = logger;
        this.useStrictSmallestAllowedMaximumDatagramSize = connectionConfig != null ? connectionConfig.useStrictSmallestAllowedMaximumDatagramSize() : false;
        this.processorChain = createProcessorChain();
        this.connectionSecrets = new ConnectionSecrets(versionHolder, role, path, logger);
        this.connectionState = Status.Created;
        this.closeFramesSendRateLimiter = new ProgressivelyIncreasingRateLimiter();
        this.scheduler = Executors.newScheduledThreadPool(1, new DaemonThreadFactory("scheduler"));
        this.callbackThread = Executors.newSingleThreadExecutor(new DaemonThreadFactory("callback-executor"));
        this.currentEncryptionLevel = EncryptionLevel.Initial;
    }

    public void addHandshakeStateListener(RecoveryManager recoveryManager) {
        this.handshakeStateListeners.add(recoveryManager);
    }

    public void send(QuicFrame quicFrame, Consumer consumer) {
        send(quicFrame, consumer, false);
    }

    public void send(QuicFrame quicFrame, Consumer consumer, boolean z) {
        getSender().send(quicFrame, EncryptionLevel.App, consumer);
        if (z) {
            getSender().flush();
        }
    }

    public void send(QuicFrame quicFrame, EncryptionLevel encryptionLevel, Consumer consumer, boolean z) {
        getSender().send(quicFrame, encryptionLevel, consumer);
        if (z) {
            getSender().flush();
        }
    }

    public void send(Function function, int i, EncryptionLevel encryptionLevel, Consumer consumer) {
        getSender().send(function, i, encryptionLevel, consumer);
    }

    public void send(Function function, int i, EncryptionLevel encryptionLevel, Consumer consumer, boolean z) {
        getSender().send(function, i, encryptionLevel, consumer);
        if (z) {
            getSender().flush();
        }
    }

    @Override // tech.kwik.core.QuicConnection
    public QuicStream createStream(boolean z) throws IOException {
        if (this.connectionState != Status.Connected) {
            throw new IOException("not connected");
        }
        return getStreamManager().createStream(z);
    }

    public void datagramProcessed() {
        getSender().packetProcessed(false);
        runPostProcessingActions();
    }

    protected void runPostProcessingActions() {
        this.postProcessingActions.forEach(new Consumer() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Runnable) obj).run();
            }
        });
        this.postProcessingActions.clear();
    }

    protected boolean checkDestinationConnectionId(QuicPacket quicPacket) {
        byte[] destinationConnectionId = quicPacket.getDestinationConnectionId();
        if (getConnectionIdManager().isActiveCid(destinationConnectionId)) {
            return true;
        }
        this.log.error(String.format("Dropping packet because dcid %s is not an active connection ID.", Bytes.bytesToHex(destinationConnectionId)));
        return false;
    }

    protected void processFrames(QuicPacket quicPacket, PacketMetaData packetMetaData) {
        Iterator it = quicPacket.getFrames().iterator();
        while (it.hasNext()) {
            ((QuicFrame) it.next()).accept(this, quicPacket, packetMetaData);
        }
    }

    protected void validateTransportParameters(TransportParameters transportParameters) throws TransportError {
        if (transportParameters.getMaxUdpPayloadSize() < 1200) {
            throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR);
        }
        if (transportParameters.getAckDelayExponent() > 20) {
            throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR);
        }
        if (transportParameters.getMaxAckDelay() >= 16384) {
            throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR);
        }
        if (transportParameters.getActiveConnectionIdLimit() < 2) {
            throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR);
        }
    }

    protected void processCommonTransportParameters(TransportParameters transportParameters) {
        getStreamManager().setInitialMaxStreamsBidi(transportParameters.getInitialMaxStreamsBidi());
        getStreamManager().setInitialMaxStreamsUni(transportParameters.getInitialMaxStreamsUni());
        this.peerAckDelayExponent = transportParameters.getAckDelayExponent();
        getSender().setReceiverMaxAckDelay(transportParameters.getMaxAckDelay());
        getSender().registerMaxUdpPayloadSize(transportParameters.getMaxUdpPayloadSize());
        updateDatagramExtensionStatus(transportParameters);
    }

    private void updateDatagramExtensionStatus(TransportParameters transportParameters) {
        if (transportParameters.getMaxDatagramFrameSize() > 0) {
            if (this.datagramExtensionStatus == DatagramExtensionStatus.Enable) {
                this.datagramExtensionStatus = DatagramExtensionStatus.Enabled;
                this.maxDatagramFrameSize = (int) Long.min(65535L, transportParameters.getMaxDatagramFrameSize());
                return;
            }
            return;
        }
        if (this.datagramExtensionStatus == DatagramExtensionStatus.Enable) {
            this.datagramExtensionStatus = DatagramExtensionStatus.EnabledReceiveOnly;
        }
    }

    public boolean canReceiveDatagram() {
        return this.datagramExtensionStatus == DatagramExtensionStatus.Enabled || this.datagramExtensionStatus == DatagramExtensionStatus.EnabledReceiveOnly;
    }

    @Override // tech.kwik.core.packet.PacketFilter
    public void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData) {
        if (quicPacket.accept(this, packetMetaData) == PacketProcessor.ProcessResult.Abort) {
            return;
        }
        getAckGenerator().packetReceived(quicPacket);
        this.idleTimer.packetProcessed();
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(AckFrame ackFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        ackFrame.setDelayExponent(this.peerAckDelayExponent);
        getAckGenerator().received(ackFrame, quicPacket.getPnSpace(), packetMetaData.timeReceived());
        this.recoveryManager.received(ackFrame, quicPacket.getPnSpace(), packetMetaData.timeReceived());
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(CryptoFrame cryptoFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        try {
            getCryptoStream(quicPacket.getEncryptionLevel()).add(cryptoFrame);
            postProcessCrypto(cryptoFrame, quicPacket, packetMetaData.timeReceived());
            this.log.receivedPacketInfo(getCryptoStream(quicPacket.getEncryptionLevel()).toStringReceived());
        } catch (TlsProtocolException e) {
            cryptoProcessingErrorOcurred(e);
            immediateCloseWithError(quicError(e), e.getMessage());
        } catch (TransportError e2) {
            cryptoProcessingErrorOcurred(e2);
            immediateCloseWithError(e2.getTransportErrorCode().value, "");
        }
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(ConnectionCloseFrame connectionCloseFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        handlePeerClosing(connectionCloseFrame, quicPacket.getEncryptionLevel());
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(DataBlockedFrame dataBlockedFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        this.log.warn("Received " + dataBlockedFrame);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(final DatagramFrame datagramFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        if (!canReceiveDatagram()) {
            immediateCloseWithError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value, "Datagram frame received, but datagram extension is not enabled");
        } else if (this.datagramHandler != null) {
            this.datagramHandlerExecutor.submit(new Runnable() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$process$2(datagramFrame);
                }
            });
        } else {
            this.log.warn("Received datagram frame, but no handler is set");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$2(DatagramFrame datagramFrame) {
        this.datagramHandler.accept(datagramFrame.getData());
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(MaxDataFrame maxDataFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        this.flowController.process(maxDataFrame);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(MaxStreamDataFrame maxStreamDataFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        try {
            this.flowController.process(maxStreamDataFrame);
        } catch (TransportError e) {
            immediateCloseWithError(e.getTransportErrorCode().value, (String) null);
        }
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(MaxStreamsFrame maxStreamsFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        getStreamManager().process(maxStreamsFrame);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(NewConnectionIdFrame newConnectionIdFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        getConnectionIdManager().process(newConnectionIdFrame);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(PathChallengeFrame pathChallengeFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        send(new PathResponseFrame(this.quicVersion.getVersion(), pathChallengeFrame.getData()), new Consumer() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda6
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                QuicConnectionImpl.lambda$process$3((QuicFrame) obj);
            }
        });
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(ResetStreamFrame resetStreamFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        try {
            getStreamManager().process(resetStreamFrame);
        } catch (TransportError e) {
            immediateCloseWithError(e.getTransportErrorCode().value, (String) null);
        }
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(StopSendingFrame stopSendingFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        getStreamManager().process(stopSendingFrame);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(StreamFrame streamFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        try {
            getStreamManager().process(streamFrame);
        } catch (TransportError e) {
            immediateCloseWithError(e.getTransportErrorCode().value, (String) null);
        }
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(StreamDataBlockedFrame streamDataBlockedFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        this.log.warn("Received " + streamDataBlockedFrame);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(StreamsBlockedFrame streamsBlockedFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        this.log.warn("Received " + streamsBlockedFrame);
    }

    protected CryptoStream getCryptoStream(EncryptionLevel encryptionLevel) {
        while (this.cryptoStreams.size() <= encryptionLevel.ordinal()) {
            this.cryptoStreams.add(null);
        }
        if (this.cryptoStreams.get(encryptionLevel.ordinal()) == null) {
            this.cryptoStreams.set(encryptionLevel.ordinal(), new CryptoStream(this.quicVersion, encryptionLevel, this.role, getTlsEngine(), this.log, getSender()));
        }
        return (CryptoStream) this.cryptoStreams.get(encryptionLevel.ordinal());
    }

    protected void determineIdleTimeout(long j, long j2) {
        long jMin = Long.min(j, j2);
        if (jMin == 0) {
            jMin = Long.max(j, j2);
        }
        if (jMin != 0) {
            this.log.debug("Effective idle timeout is " + jMin);
            this.idleTimer.setIdleTimeout(jMin);
        }
    }

    protected void silentlyCloseConnection(long j) {
        if (this.connectionState == Status.Closing || this.connectionState == Status.Draining) {
            return;
        }
        emit(new ConnectionTerminatedEvent(this, this.idleTimer.isTailLoss() ? ConnectionTerminatedEvent.CloseReason.ConnectionLost : ConnectionTerminatedEvent.CloseReason.IdleTimeout, false));
        getStreamManager().abortAll();
        getSender().stop();
        this.log.getQLog().emitConnectionClosedEvent(Instant.now());
        lambda$immediateCloseWithError$5();
    }

    protected void immediateCloseWithError(QuicConstants$TransportErrorCode quicConstants$TransportErrorCode, String str) {
        immediateCloseWithError(quicConstants$TransportErrorCode.value, ErrorType.QUIC_LAYER_ERROR, str);
    }

    protected void immediateCloseWithError(long j, String str) {
        immediateCloseWithError(j, ErrorType.QUIC_LAYER_ERROR, str);
    }

    protected void immediateCloseWithError(long j, ErrorType errorType, String str) {
        Status status = this.connectionState;
        Status status2 = Status.Closing;
        if (status == status2 || this.connectionState == Status.Draining) {
            this.log.debug("Immediate close ignored because already closing");
            return;
        }
        emit(new ConnectionTerminatedEvent(this, ConnectionTerminatedEvent.CloseReason.ImmediateClose, false, errorType == ErrorType.QUIC_LAYER_ERROR ? Long.valueOf(j) : null, errorType == ErrorType.APPLICATION_ERROR ? Long.valueOf(j) : null));
        getSender().stop();
        sendConnectionClose(j, errorType, str);
        this.connectionState = status2;
        getStreamManager().abortAll();
        if (this.currentEncryptionLevel != EncryptionLevel.Initial) {
            schedule(new Runnable() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$immediateCloseWithError$4();
                }
            }, getSender().getPto() * 3, TimeUnit.MILLISECONDS);
        } else {
            this.postProcessingActions.add(new Runnable() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$immediateCloseWithError$5();
                }
            });
        }
        this.log.getQLog().emitConnectionClosedEvent(Instant.now(), j, str);
    }

    private void sendConnectionClose(long j, ErrorType errorType, String str) {
        if (errorType == ErrorType.APPLICATION_ERROR && this.currentEncryptionLevel != EncryptionLevel.App) {
            sendConnectionClose(QuicConstants$TransportErrorCode.APPLICATION_ERROR.value, ErrorType.QUIC_LAYER_ERROR, "");
            return;
        }
        ConnectionCloseFrame connectionCloseFrame = new ConnectionCloseFrame(this.quicVersion.getVersion(), j, errorType == ErrorType.QUIC_LAYER_ERROR, str);
        int i = AnonymousClass1.$SwitchMap$tech$kwik$core$common$EncryptionLevel[this.currentEncryptionLevel.ordinal()];
        if (i == 1) {
            getSender().send(connectionCloseFrame, EncryptionLevel.Initial);
        } else if (i == 2) {
            getSender().send(connectionCloseFrame, EncryptionLevel.Initial);
            getSender().send(connectionCloseFrame, EncryptionLevel.Handshake);
        } else if (i == 3) {
            getSender().send(connectionCloseFrame, EncryptionLevel.App);
        }
        this.lastConnectionCloseFrameSent = connectionCloseFrame;
    }

    /* JADX INFO: renamed from: tech.kwik.core.impl.QuicConnectionImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$common$EncryptionLevel;

        static {
            int[] iArr = new int[EncryptionLevel.values().length];
            $SwitchMap$tech$kwik$core$common$EncryptionLevel = iArr;
            try {
                iArr[EncryptionLevel.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.Handshake.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.App.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected void connectionError(TransportError transportError) {
        immediateCloseWithError(transportError.getTransportErrorCode().value, transportError.getMessage());
        getSender().flush();
        runPostProcessingActions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$handlePacketInClosingState$6(QuicFrame quicFrame) {
        return quicFrame instanceof ConnectionCloseFrame;
    }

    protected void handlePacketInClosingState(final QuicPacket quicPacket) {
        if (quicPacket.getFrames().stream().filter(new Predicate() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return QuicConnectionImpl.lambda$handlePacketInClosingState$6((QuicFrame) obj);
            }
        }).findAny().isPresent()) {
            this.connectionState = Status.Draining;
        } else {
            this.closeFramesSendRateLimiter.execute(new Runnable() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$handlePacketInClosingState$7(quicPacket);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handlePacketInClosingState$7(QuicPacket quicPacket) {
        send((QuicFrame) this.lastConnectionCloseFrameSent, quicPacket.getEncryptionLevel(), Sender.NO_RETRANSMIT, false);
    }

    protected void handlePeerClosing(ConnectionCloseFrame connectionCloseFrame, EncryptionLevel encryptionLevel) {
        if (this.connectionState.closingOrDraining()) {
            return;
        }
        emit(new ConnectionTerminatedEvent(this, ConnectionTerminatedEvent.CloseReason.ImmediateClose, true, connectionCloseFrame.hasTransportError() ? Long.valueOf(connectionCloseFrame.getErrorCode()) : null, connectionCloseFrame.hasApplicationProtocolError() ? Long.valueOf(connectionCloseFrame.getErrorCode()) : null));
        if (connectionCloseFrame.hasError()) {
            peerClosedWithError(connectionCloseFrame);
        }
        getSender().stop();
        getStreamManager().abortAll();
        send((QuicFrame) new ConnectionCloseFrame(this.quicVersion.getVersion()), encryptionLevel, Sender.NO_RETRANSMIT, false);
        drain();
    }

    private void drain() {
        this.connectionState = Status.Draining;
        schedule(new Runnable() { // from class: tech.kwik.core.impl.QuicConnectionImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$drain$8();
            }
        }, getSender().getPto() * 3, TimeUnit.MILLISECONDS);
    }

    protected boolean enterDrainingState() {
        if (this.connectionState.closingOrDraining()) {
            return false;
        }
        getSender().stop();
        getStreamManager().abortAll();
        drain();
        return true;
    }

    protected void emit(ConnectionTerminatedEvent connectionTerminatedEvent) {
        String str;
        String str2 = connectionTerminatedEvent.closedByPeer() ? "Peer is closing " : "Closing ";
        if (connectionTerminatedEvent.hasError()) {
            str = " with error " + connectionTerminatedEvent.errorDescription();
        } else {
            str = " (reason: " + connectionTerminatedEvent.closeReason() + ")";
        }
        this.log.info(str2 + this + str);
    }

    protected String determineClosingErrorMessage(ConnectionCloseFrame connectionCloseFrame) {
        String str = "";
        if (connectionCloseFrame.hasTransportError()) {
            if (connectionCloseFrame.hasTlsError()) {
                long tlsError = connectionCloseFrame.getTlsError();
                if (connectionCloseFrame.hasReasonPhrase()) {
                    str = ": " + connectionCloseFrame.getReasonPhrase();
                }
                return "TLS error " + tlsError + str;
            }
            long errorCode = connectionCloseFrame.getErrorCode();
            if (connectionCloseFrame.hasReasonPhrase()) {
                str = ": " + connectionCloseFrame.getReasonPhrase();
            }
            return "transport error " + errorCode + str;
        }
        if (!connectionCloseFrame.hasApplicationProtocolError()) {
            return "";
        }
        long errorCode2 = connectionCloseFrame.getErrorCode();
        if (connectionCloseFrame.hasReasonPhrase()) {
            str = ": " + connectionCloseFrame.getReasonPhrase();
        }
        return "application protocol error " + errorCode2 + str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: terminate, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$immediateCloseWithError$5() {
        terminate(null);
    }

    protected void terminate(Runnable runnable) {
        this.idleTimer.shutdown();
        getSender().shutdown(runnable);
        this.connectionState = Status.Closed;
        this.scheduler.shutdown();
    }

    protected int quicError(TlsProtocolException tlsProtocolException) {
        if (tlsProtocolException instanceof ErrorAlert) {
            return ((ErrorAlert) tlsProtocolException).alertDescription().value + 256;
        }
        if (tlsProtocolException.getCause() instanceof TransportError) {
            return ((TransportError) tlsProtocolException.getCause()).getTransportErrorCode().value;
        }
        return QuicConstants$TransportErrorCode.INTERNAL_ERROR.value;
    }

    public int getMaxPacketSize() {
        if (this.useStrictSmallestAllowedMaximumDatagramSize) {
            return 1200;
        }
        return usingIPv4() ? 1252 : 1232;
    }

    @Override // tech.kwik.core.QuicConnection
    public void close(long j, String str) {
        immediateCloseWithError(j, ErrorType.APPLICATION_ERROR, str);
        getSender().flush();
    }

    private void schedule(Runnable runnable, int i, TimeUnit timeUnit) {
        try {
            this.scheduler.schedule(runnable, i, timeUnit);
        } catch (RejectedExecutionException unused) {
        }
    }

    public QuicConnection.QuicVersion getQuicVersion() {
        return this.quicVersion.getVersion().toQuicVersion();
    }

    public IdleTimer getIdleTimer() {
        return this.idleTimer;
    }

    public Role getRole() {
        return this.role;
    }

    public void addAckFrameReceivedListener(FrameReceivedListener frameReceivedListener) {
        this.recoveryManager = frameReceivedListener;
    }

    public void enableDatagramExtension() {
        DatagramExtensionStatus datagramExtensionStatus = this.datagramExtensionStatus;
        DatagramExtensionStatus datagramExtensionStatus2 = DatagramExtensionStatus.Disabled;
        if (datagramExtensionStatus != datagramExtensionStatus2) {
            throw new IllegalStateException("Datagram extension can only be disable once and before connection is established.");
        }
        if (this.datagramExtensionStatus == datagramExtensionStatus2) {
            this.datagramExtensionStatus = DatagramExtensionStatus.Enable;
        }
    }

    protected class CheckDestinationFilter extends BasePacketFilter {
        public CheckDestinationFilter(PacketFilter packetFilter) {
            super(packetFilter);
        }

        @Override // tech.kwik.core.packet.PacketFilter
        public void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData) {
            if (QuicConnectionImpl.this.checkDestinationConnectionId(quicPacket)) {
                next(quicPacket, packetMetaData);
            } else {
                discard(quicPacket, "with unknown destination connection ID");
            }
        }
    }

    protected class ClosingOrDrainingFilter extends BasePacketFilter {
        public ClosingOrDrainingFilter(PacketFilter packetFilter, Logger logger) {
            super(packetFilter, logger);
        }

        @Override // tech.kwik.core.packet.PacketFilter
        public void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData) {
            if (QuicConnectionImpl.this.connectionState.closingOrDraining()) {
                if (QuicConnectionImpl.this.connectionState.isClosing()) {
                    QuicConnectionImpl.this.handlePacketInClosingState(quicPacket);
                    return;
                } else {
                    discard(quicPacket, "in draining state");
                    return;
                }
            }
            next(quicPacket, packetMetaData);
        }
    }

    protected class PostProcessingFilter extends BasePacketFilter {
        public PostProcessingFilter(PacketFilter packetFilter) {
            super(packetFilter);
        }

        @Override // tech.kwik.core.packet.PacketFilter
        public void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData) {
            next(quicPacket, packetMetaData);
            QuicConnectionImpl.this.getSender().packetProcessed(packetMetaData.moreDataInDatagram());
        }
    }
}
