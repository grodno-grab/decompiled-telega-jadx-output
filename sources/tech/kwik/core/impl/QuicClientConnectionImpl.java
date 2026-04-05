package tech.kwik.core.impl;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import j$.time.Duration;
import j$.time.Instant;
import java.io.IOException;
import java.net.ConnectException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;
import tech.kwik.agent15.NewSessionTicket;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.TlsProtocolException;
import tech.kwik.agent15.engine.CertificateWithPrivateKey;
import tech.kwik.agent15.engine.ClientMessageSender;
import tech.kwik.agent15.engine.HostnameVerifier;
import tech.kwik.agent15.engine.TlsClientEngine;
import tech.kwik.agent15.engine.TlsClientEngineFactory;
import tech.kwik.agent15.engine.TlsStatusEventHandler;
import tech.kwik.agent15.extension.ApplicationLayerProtocolNegotiationExtension;
import tech.kwik.agent15.extension.EarlyDataExtension;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.handshake.CertificateMessage;
import tech.kwik.agent15.handshake.CertificateVerifyMessage;
import tech.kwik.agent15.handshake.ClientHello;
import tech.kwik.agent15.handshake.FinishedMessage;
import tech.kwik.core.ConnectionEstablishedEvent;
import tech.kwik.core.ConnectionTerminatedEvent;
import tech.kwik.core.DatagramSocketFactory;
import tech.kwik.core.QuicClientConnection;
import tech.kwik.core.QuicConnection;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.QuicSessionTicket;
import tech.kwik.core.QuicStream;
import tech.kwik.core.ack.GlobalAckGenerator;
import tech.kwik.core.cid.ConnectionIdManager;
import tech.kwik.core.client.CertificateSelector;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.crypto.ConnectionSecrets;
import tech.kwik.core.crypto.CryptoStream;
import tech.kwik.core.frame.ConnectionCloseFrame;
import tech.kwik.core.frame.FrameProcessor;
import tech.kwik.core.frame.HandshakeDoneFrame;
import tech.kwik.core.frame.NewTokenFrame;
import tech.kwik.core.frame.RetireConnectionIdFrame;
import tech.kwik.core.impl.PacketProcessor;
import tech.kwik.core.impl.QuicConnectionImpl;
import tech.kwik.core.impl.TransportParameters;
import tech.kwik.core.log.Logger;
import tech.kwik.core.log.NullLogger;
import tech.kwik.core.packet.ClientRolePacketParser;
import tech.kwik.core.packet.DatagramParserFilter;
import tech.kwik.core.packet.DatagramPostProcessingFilter;
import tech.kwik.core.packet.DropDuplicatePacketsFilter;
import tech.kwik.core.packet.FramesCheckFilter;
import tech.kwik.core.packet.HandshakePacket;
import tech.kwik.core.packet.InitialPacket;
import tech.kwik.core.packet.PacketFilter;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.PacketParser;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.packet.RetryPacket;
import tech.kwik.core.packet.ShortHeaderPacket;
import tech.kwik.core.packet.VersionNegotiationPacket;
import tech.kwik.core.packet.ZeroRttPacket;
import tech.kwik.core.receive.RawPacket;
import tech.kwik.core.receive.Receiver;
import tech.kwik.core.send.SenderImpl;
import tech.kwik.core.stream.EarlyDataStream;
import tech.kwik.core.stream.FlowControl;
import tech.kwik.core.stream.StreamManager;
import tech.kwik.core.tls.QuicTransportParametersExtension;
import tech.kwik.core.util.Bytes;
import tech.kwik.core.util.InetTools;

/* JADX INFO: loaded from: classes5.dex */
public class QuicClientConnectionImpl extends QuicConnectionImpl implements QuicClientConnection, PacketProcessor, TlsStatusEventHandler, FrameProcessor {
    private final GlobalAckGenerator ackGenerator;
    private String applicationProtocol;
    private final List cipherSuites;
    private final X509Certificate clientCertificate;
    private final PrivateKey clientCertificateKey;
    private Integer clientHelloEnlargement;
    private final long connectTimeout;
    private final ConnectionIdManager connectionIdManager;
    private final ClientConnectionConfig connectionProperties;
    private volatile EarlyDataStatus earlyDataStatus;
    private volatile String handshakeError;
    private final CountDownLatch handshakeFinishedCondition;
    private final String host;
    private boolean ignoreVersionNegotiation;
    private X509ExtendedKeyManager keyManager;
    private final List newSessionTickets;
    private volatile ClientHello originalClientHello;
    private final Version originalVersion;
    private volatile PacketParser parser;
    private volatile TransportParameters peerTransportParams;
    private final Version preferredVersion;
    private volatile boolean processedRetryPacket;
    private final Receiver receiver;
    private volatile Thread receiverThread;
    private final SenderImpl sender;
    private final InetAddress serverAddress;
    private final int serverPort;
    private final QuicSessionTicket sessionTicket;
    private final DatagramSocket socket;
    private final DatagramSocketFactory socketFactory;
    private final StreamManager streamManager;
    private final TlsClientEngine tlsEngine;
    private volatile byte[] token;
    private volatile TransportParameters transportParams;
    private final boolean usingIPv4;

    public enum EarlyDataStatus {
        None,
        Requested,
        Accepted,
        Refused
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$trustAnyServerCertificate$10(String str, X509Certificate x509Certificate) {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private QuicClientConnectionImpl(String str, int i, InetTools.IPversionOption iPversionOption, String str2, long j, ClientConnectionConfig clientConnectionConfig, QuicSessionTicket quicSessionTicket, Version version, Version version2, final Logger logger, String str3, Path path, Integer num, Integer num2, List list, X509Certificate x509Certificate, PrivateKey privateKey, DatagramSocketFactory datagramSocketFactory) throws UnknownHostException {
        String str4 = str;
        Role role = Role.Client;
        super(version, role, path, logger, clientConnectionConfig);
        this.handshakeFinishedCondition = new CountDownLatch(1);
        this.newSessionTickets = Collections.synchronizedList(new ArrayList());
        this.earlyDataStatus = EarlyDataStatus.None;
        this.processedRetryPacket = false;
        this.applicationProtocol = str2;
        this.connectTimeout = j;
        this.connectionProperties = clientConnectionConfig;
        logger.info("Creating connection with " + str4 + StringUtils.PROCESS_POSTFIX_DELIMITER + i + " with " + version);
        this.originalVersion = version;
        this.preferredVersion = version2;
        this.host = str4;
        this.serverPort = i;
        InetAddress inetAddressLookupAddress = InetTools.lookupAddress(str3 != null ? str3 : str4, iPversionOption);
        this.serverAddress = inetAddressLookupAddress;
        this.usingIPv4 = InetTools.isIPv4(inetAddressLookupAddress);
        this.sessionTicket = quicSessionTicket;
        this.cipherSuites = list;
        this.clientCertificate = x509Certificate;
        this.clientCertificateKey = privateKey;
        DatagramSocketFactory datagramSocketFactory2 = datagramSocketFactory != null ? datagramSocketFactory : new DatagramSocketFactory() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda3
            @Override // tech.kwik.core.DatagramSocketFactory
            public final DatagramSocket createSocket(InetAddress inetAddress) {
                return QuicClientConnectionImpl.lambda$new$0(inetAddress);
            }
        };
        this.socketFactory = datagramSocketFactory2;
        DatagramSocket datagramSocketCreateSocket = datagramSocketFactory2.createSocket(inetAddressLookupAddress);
        this.socket = datagramSocketCreateSocket;
        this.idleTimer = new IdleTimer(this, logger);
        final SenderImpl senderImpl = new SenderImpl(this.quicVersion, getMaxPacketSize(), datagramSocketCreateSocket, new InetSocketAddress(inetAddressLookupAddress, i), this, "", num, logger);
        this.sender = senderImpl;
        senderImpl.enableAllLevels();
        IdleTimer idleTimer = this.idleTimer;
        Objects.requireNonNull(senderImpl);
        idleTimer.setPtoSupplier(new IntSupplier() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda4
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return senderImpl.getPto();
            }
        });
        this.ackGenerator = senderImpl.getGlobalAckGenerator();
        this.receiver = new Receiver(datagramSocketCreateSocket, logger, new Consumer() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.abortConnection((Throwable) obj);
            }
        }, createPacketFilter());
        this.streamManager = new StreamManager(this, role, logger, clientConnectionConfig, this.callbackThread);
        this.connectionIdManager = new ConnectionIdManager(num2, 2, senderImpl, new BiConsumer() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda6
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.lambda$new$1((Integer) obj, (String) obj2);
            }
        }, logger);
        this.connectionState = QuicConnectionImpl.Status.Created;
        this.tlsEngine = TlsClientEngineFactory.createClientEngine(new ClientMessageSender() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl.1
            @Override // tech.kwik.agent15.engine.ClientMessageSender
            public void send(ClientHello clientHello) {
                CryptoStream cryptoStream = QuicClientConnectionImpl.this.getCryptoStream(EncryptionLevel.Initial);
                cryptoStream.write(clientHello, true);
                QuicClientConnectionImpl.this.connectionState = QuicConnectionImpl.Status.Handshaking;
                QuicClientConnectionImpl.this.connectionSecrets.setClientRandom(clientHello.getClientRandom());
                logger.sentPacketInfo(cryptoStream.toStringSent());
                QuicClientConnectionImpl.this.originalClientHello = clientHello;
            }

            @Override // tech.kwik.agent15.engine.ClientMessageSender
            public void send(FinishedMessage finishedMessage) {
                CryptoStream cryptoStream = QuicClientConnectionImpl.this.getCryptoStream(EncryptionLevel.Handshake);
                cryptoStream.write(finishedMessage, true);
                logger.sentPacketInfo(cryptoStream.toStringSent());
            }

            @Override // tech.kwik.agent15.engine.ClientMessageSender
            public void send(CertificateMessage certificateMessage) {
                CryptoStream cryptoStream = QuicClientConnectionImpl.this.getCryptoStream(EncryptionLevel.Handshake);
                cryptoStream.write(certificateMessage, true);
                logger.sentPacketInfo(cryptoStream.toStringSent());
            }

            @Override // tech.kwik.agent15.engine.ClientMessageSender
            public void send(CertificateVerifyMessage certificateVerifyMessage) {
                CryptoStream cryptoStream = QuicClientConnectionImpl.this.getCryptoStream(EncryptionLevel.Handshake);
                cryptoStream.write(certificateVerifyMessage, true);
                logger.sentPacketInfo(cryptoStream.toStringSent());
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DatagramSocket lambda$new$0(InetAddress inetAddress) {
        return new DatagramSocket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Integer num, String str) {
        immediateCloseWithError(num.intValue(), str);
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected PacketFilter createProcessorChain() {
        return new QuicConnectionImpl.CheckDestinationFilter(new DropDuplicatePacketsFilter(new FramesCheckFilter(new QuicConnectionImpl.PostProcessingFilter(new QuicConnectionImpl.ClosingOrDrainingFilter(this, this.log)))));
    }

    private Predicate createPacketFilter() {
        return new Predicate() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$createPacketFilter$2((DatagramPacket) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createPacketFilter$2(DatagramPacket datagramPacket) {
        return datagramPacket.getAddress().equals(this.serverAddress) && datagramPacket.getPort() == this.serverPort;
    }

    boolean handleUnprotectPacketFailure(ByteBuffer byteBuffer, Exception exc) {
        if (!checkForStatelessResetToken(byteBuffer)) {
            return false;
        }
        emit(new ConnectionTerminatedEvent(this, ConnectionTerminatedEvent.CloseReason.StatelessReset, true, null, null));
        if (enterDrainingState()) {
            this.log.info("Entering draining state because stateless reset was received");
            return true;
        }
        this.log.debug("Received stateless reset");
        return true;
    }

    protected TransportParameters initTransportParameters() {
        TransportParameters transportParameters = new TransportParameters();
        if (this.connectionProperties.maxIdleTimeout() > 0) {
            transportParameters.setMaxIdleTimeout(this.connectionProperties.maxIdleTimeout());
            if (this.connectionProperties.maxConnectionBufferSize() > 0) {
                transportParameters.setInitialMaxData(this.connectionProperties.maxConnectionBufferSize());
                if (this.connectionProperties.maxUnidirectionalStreamBufferSize() > 0) {
                    transportParameters.setInitialMaxStreamDataUni(this.connectionProperties.maxUnidirectionalStreamBufferSize());
                    if (this.connectionProperties.maxBidirectionalStreamBufferSize() > 0) {
                        transportParameters.setInitialMaxStreamDataBidiLocal(this.connectionProperties.maxBidirectionalStreamBufferSize());
                        transportParameters.setInitialMaxStreamDataBidiRemote(this.connectionProperties.maxBidirectionalStreamBufferSize());
                        if (this.connectionProperties.maxOpenPeerInitiatedBidirectionalStreams() >= 0) {
                            transportParameters.setInitialMaxStreamsBidi(this.connectionProperties.maxOpenPeerInitiatedBidirectionalStreams());
                            if (this.connectionProperties.maxOpenPeerInitiatedUnidirectionalStreams() >= 0) {
                                transportParameters.setInitialMaxStreamsUni(this.connectionProperties.maxOpenPeerInitiatedUnidirectionalStreams());
                                if (this.connectionProperties.getActiveConnectionIdLimit() >= 2) {
                                    transportParameters.setActiveConnectionIdLimit(this.connectionProperties.getActiveConnectionIdLimit());
                                    if (this.connectionProperties.getMaxUdpPayloadSize() >= 1200) {
                                        transportParameters.setMaxUdpPayloadSize(this.connectionProperties.getMaxUdpPayloadSize());
                                        if (this.datagramExtensionStatus == QuicConnectionImpl.DatagramExtensionStatus.Enable) {
                                            transportParameters.setMaxDatagramFrameSize(65535L);
                                        }
                                        return transportParameters;
                                    }
                                    throw new IllegalArgumentException("maxUdpPayloadSize must be set");
                                }
                                throw new IllegalArgumentException("activeConnectionIdLimit must be set");
                            }
                            throw new IllegalArgumentException("maxOpenUnidirectionalStreams must be set");
                        }
                        throw new IllegalArgumentException("maxOpenBidirectionalStreams must be set");
                    }
                    throw new IllegalArgumentException("maxBidirectionalStreamBufferSize must be set");
                }
                throw new IllegalArgumentException("maxBidirectionalStreamBufferSize must be set");
            }
            throw new IllegalArgumentException("maxConnectionBufferSize must be set");
        }
        throw new IllegalArgumentException("maxIdleTimeout must be set");
    }

    @Override // tech.kwik.core.QuicClientConnection
    public void connect() {
        connect(null);
    }

    public synchronized List connect(List list) {
        List<QuicStream> listSendEarlyData;
        try {
            if (this.connectionState != QuicConnectionImpl.Status.Created) {
                throw new IllegalStateException("Cannot connect a connection that is in state " + this.connectionState);
            }
            if (list != null && !list.isEmpty() && this.sessionTicket == null) {
                throw new IllegalStateException("Cannot send early data without session ticket");
            }
            this.streamManager.initialize(this.connectionProperties);
            this.transportParams = initTransportParameters();
            this.transportParams.setInitialSourceConnectionId(this.connectionIdManager.getInitialConnectionId());
            if (list == null) {
                list = Collections.emptyList();
            }
            this.log.info(String.format("Original destination connection id: %s (scid: %s)", Bytes.bytesToHex(this.connectionIdManager.getOriginalDestinationConnectionId()), Bytes.bytesToHex(this.connectionIdManager.getInitialConnectionId())));
            generateInitialKeys();
            this.receiver.start();
            this.sender.start(this.connectionSecrets);
            startReceiverLoop();
            startHandshake(this.applicationProtocol, !list.isEmpty());
            listSendEarlyData = sendEarlyData(list);
            try {
                if (!this.handshakeFinishedCondition.await(this.connectTimeout, TimeUnit.MILLISECONDS)) {
                    abortHandshake();
                    throw new ConnectException("Connection timed out after " + this.connectTimeout + " ms");
                }
                if (this.connectionState != QuicConnectionImpl.Status.Connected) {
                    abortHandshake();
                    throw new ConnectException("Handshake error: " + (this.handshakeError != null ? this.handshakeError : ""));
                }
                emit(new ConnectionEstablishedEvent(this));
                if (!list.isEmpty()) {
                    if (this.earlyDataStatus != EarlyDataStatus.Accepted) {
                        this.log.info("Server did not accept early data; retransmitting all data.");
                    }
                    for (QuicStream quicStream : listSendEarlyData) {
                        if (quicStream != null) {
                            ((EarlyDataStream) quicStream).writeRemaining(this.earlyDataStatus == EarlyDataStatus.Accepted);
                        }
                    }
                }
            } catch (InterruptedException unused) {
                abortHandshake();
                throw new RuntimeException();
            }
        } catch (Throwable th) {
            throw th;
        }
        return listSendEarlyData;
    }

    private List sendEarlyData(List list) {
        if (!list.isEmpty()) {
            TransportParameters transportParameters = new TransportParameters();
            this.sessionTicket.copyTo(transportParameters);
            setZeroRttTransportParameters(transportParameters);
            this.sessionTicket.getInitialMaxData();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                EarlyDataStream earlyDataStreamCreateEarlyDataStream = this.streamManager.createEarlyDataStream(true);
                if (earlyDataStreamCreateEarlyDataStream != null) {
                    throw null;
                }
                this.log.info("Creating early data stream failed, max bidi streams = " + transportParameters.getInitialMaxStreamsBidi());
                arrayList.add(earlyDataStreamCreateEarlyDataStream);
            }
            this.earlyDataStatus = EarlyDataStatus.Requested;
            return arrayList;
        }
        return Collections.emptyList();
    }

    private void abortHandshake() {
        this.connectionState = QuicConnectionImpl.Status.Failed;
        this.sender.stop();
        lambda$immediateCloseWithError$5();
    }

    private void startReceiverLoop() {
        this.receiverThread = new Thread(new Runnable() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.receiveAndProcessPackets();
            }
        }, "receiver-loop");
        this.receiverThread.setDaemon(true);
        this.receiverThread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void receiveAndProcessPackets() {
        Thread threadCurrentThread = Thread.currentThread();
        this.parser = new ClientRolePacketParser(this.connectionSecrets, this.quicVersion, this.connectionIdManager.getConnectionIdLength(), this.connectionIdManager.getOriginalDestinationConnectionId(), createProcessorChain(), new BiFunction() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda10
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Boolean.valueOf(this.f$0.handleUnprotectPacketFailure((ByteBuffer) obj, (Exception) obj2));
            }
        }, this.log);
        DatagramPostProcessingFilter datagramPostProcessingFilter = new DatagramPostProcessingFilter(new Runnable() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.datagramProcessed();
            }
        }, new DatagramParserFilter(this.parser));
        int i = 0;
        while (!threadCurrentThread.isInterrupted()) {
            try {
                RawPacket rawPacket = this.receiver.get(15);
                if (rawPacket != null) {
                    if (this.connectionProperties.getEnforceMaxUdpPayloadSize() && rawPacket.getLength() > this.connectionProperties.getMaxUdpPayloadSize()) {
                        this.log.error("Dropping UDP packet with size " + rawPacket.getLength() + ", which is larger than the maximum allowed UDP payload size of " + this.connectionProperties.getMaxUdpPayloadSize());
                    } else {
                        Duration durationBetween = Duration.between(rawPacket.getTimeReceived(), Instant.now());
                        i++;
                        this.log.raw("Start processing packet " + i + " (" + rawPacket.getLength() + " bytes)", rawPacket.getData(), 0, rawPacket.getLength());
                        this.log.debug("Processing delay for packet #" + i + ": " + durationBetween.toMillis() + " ms");
                        datagramPostProcessingFilter.processDatagram(rawPacket.getData(), new PacketMetaData(rawPacket.getTimeReceived(), null, i));
                        this.sender.datagramProcessed(this.receiver.hasMore());
                    }
                }
            } catch (InterruptedException unused) {
                this.log.debug("Terminating receiver loop because of interrupt");
                return;
            } catch (RuntimeException e) {
                this.log.debug("Terminating receiver loop because of error", e);
                abortConnection(e);
                return;
            } catch (TransportError e2) {
                connectionError(e2);
                return;
            }
        }
    }

    private void generateInitialKeys() {
        this.connectionSecrets.computeInitialKeys(this.connectionIdManager.getCurrentPeerConnectionId());
    }

    private void startHandshake(String str, boolean z) {
        this.tlsEngine.setServerName(this.host);
        this.tlsEngine.addSupportedCiphers(this.cipherSuites);
        handleClientAuthentication();
        Version version = this.preferredVersion;
        if (version != null && !version.equals(this.originalVersion)) {
            TransportParameters transportParameters = this.transportParams;
            Version version2 = this.originalVersion;
            transportParameters.setVersionInformation(new TransportParameters.VersionInformation(version2, TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{this.preferredVersion, version2})));
        } else if (this.quicVersion.getVersion().isV2()) {
            TransportParameters transportParameters2 = this.transportParams;
            Version version3 = Version.QUIC_version_2;
            transportParameters2.setVersionInformation(new TransportParameters.VersionInformation(version3, TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{version3, Version.QUIC_version_1})));
        }
        QuicTransportParametersExtension quicTransportParametersExtension = new QuicTransportParametersExtension(this.quicVersion.getVersion(), this.transportParams, Role.Client);
        Integer num = this.clientHelloEnlargement;
        if (num != null) {
            quicTransportParametersExtension.addDiscardTransportParameter(num.intValue());
        }
        this.tlsEngine.add(quicTransportParametersExtension);
        this.tlsEngine.add(new ApplicationLayerProtocolNegotiationExtension(str));
        if (z) {
            this.tlsEngine.add(new EarlyDataExtension());
        }
        QuicSessionTicket quicSessionTicket = this.sessionTicket;
        if (quicSessionTicket != null) {
            this.tlsEngine.setNewSessionTicket(quicSessionTicket.getTlsSessionTicket());
        }
        try {
            this.tlsEngine.startHandshake(TlsConstants.NamedGroup.secp256r1, TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{TlsConstants.SignatureScheme.rsa_pss_rsae_sha256, TlsConstants.SignatureScheme.rsa_pss_rsae_sha384, TlsConstants.SignatureScheme.rsa_pss_rsae_sha512, TlsConstants.SignatureScheme.ecdsa_secp256r1_sha256, TlsConstants.SignatureScheme.ecdsa_secp384r1_sha384, TlsConstants.SignatureScheme.ecdsa_secp521r1_sha512}));
        } catch (IOException unused) {
        }
    }

    private void handleClientAuthentication() {
        if (this.clientCertificate != null && this.clientCertificateKey != null) {
            this.tlsEngine.setClientCertificateCallback(new Function() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda12
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f$0.lambda$handleClientAuthentication$3((List) obj);
                }
            });
        }
        if (this.keyManager != null) {
            this.tlsEngine.setClientCertificateCallback(new Function() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda13
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f$0.lambda$handleClientAuthentication$4((List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CertificateWithPrivateKey lambda$handleClientAuthentication$3(List list) {
        if (!list.contains(this.clientCertificate.getIssuerX500Principal())) {
            this.log.warn("Client certificate is not signed by one of the requested authorities: " + list);
        }
        return new CertificateWithPrivateKey(this.clientCertificate, this.clientCertificateKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CertificateWithPrivateKey lambda$handleClientAuthentication$4(List list) {
        return new CertificateSelector(this.keyManager, this.log).selectCertificate(list, true);
    }

    @Override // tech.kwik.agent15.engine.TlsStatusEventHandler
    public void earlySecretsKnown() {
        QuicSessionTicket quicSessionTicket = this.sessionTicket;
        if (quicSessionTicket != null) {
            this.connectionSecrets.computeEarlySecrets(this.tlsEngine, quicSessionTicket.getCipher(), this.quicVersion.getVersion());
        }
    }

    @Override // tech.kwik.agent15.engine.TlsStatusEventHandler
    public void handshakeSecretsKnown() {
        ConnectionSecrets connectionSecrets = this.connectionSecrets;
        TlsClientEngine tlsClientEngine = this.tlsEngine;
        connectionSecrets.computeHandshakeSecrets(tlsClientEngine, tlsClientEngine.getSelectedCipher());
        hasHandshakeKeys();
    }

    private void hasHandshakeKeys() {
        this.currentEncryptionLevel = EncryptionLevel.Handshake;
        synchronized (this.handshakeStateLock) {
            try {
                HandshakeState handshakeState = this.handshakeState;
                HandshakeState handshakeState2 = HandshakeState.HasHandshakeKeys;
                if (handshakeState.transitionAllowed(handshakeState2)) {
                    this.handshakeState = handshakeState2;
                    this.handshakeStateListeners.forEach(new Consumer() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda17
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            this.f$0.lambda$hasHandshakeKeys$5((HandshakeStateListener) obj);
                        }
                    });
                } else {
                    this.log.debug("Handshake state cannot be set to HasHandshakeKeys");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.postProcessingActions.add(new Runnable() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$hasHandshakeKeys$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hasHandshakeKeys$5(HandshakeStateListener handshakeStateListener) {
        handshakeStateListener.handshakeStateChangedEvent(this.handshakeState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hasHandshakeKeys$6() {
        discard(PnSpace.Initial, "first Handshake message is being sent");
        this.connectionSecrets.discardKeys(EncryptionLevel.Initial);
    }

    @Override // tech.kwik.agent15.engine.TlsStatusEventHandler
    public void handshakeFinished() {
        this.connectionSecrets.computeApplicationSecrets(this.tlsEngine);
        this.currentEncryptionLevel = EncryptionLevel.App;
        synchronized (this.handshakeStateLock) {
            try {
                HandshakeState handshakeState = this.handshakeState;
                HandshakeState handshakeState2 = HandshakeState.HasAppKeys;
                if (handshakeState.transitionAllowed(handshakeState2)) {
                    this.handshakeState = handshakeState2;
                    this.handshakeStateListeners.forEach(new Consumer() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda16
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            this.f$0.lambda$handshakeFinished$7((HandshakeStateListener) obj);
                        }
                    });
                } else {
                    this.log.error("Handshake state cannot be set to HasAppKeys; current state is " + this.handshakeState);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.connectionState = QuicConnectionImpl.Status.Connected;
        this.handshakeFinishedCondition.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handshakeFinished$7(HandshakeStateListener handshakeStateListener) {
        handshakeStateListener.handshakeStateChangedEvent(this.handshakeState);
    }

    @Override // tech.kwik.agent15.engine.TlsStatusEventHandler
    public void newSessionTicketReceived(NewSessionTicket newSessionTicket) {
        addNewSessionTicket(newSessionTicket);
    }

    @Override // tech.kwik.agent15.engine.TlsStatusEventHandler
    public void extensionsReceived(List list) throws TlsProtocolException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Extension extension = (Extension) it.next();
            if (extension instanceof EarlyDataExtension) {
                setEarlyDataStatus(EarlyDataStatus.Accepted);
                this.log.info("Server has accepted early data.");
            } else if (extension instanceof QuicTransportParametersExtension) {
                try {
                    setPeerTransportParameters(((QuicTransportParametersExtension) extension).getTransportParameters());
                } catch (TransportError e) {
                    throw new TlsProtocolException("Invalid transport parameters", e);
                }
            } else {
                continue;
            }
        }
    }

    private void discard(PnSpace pnSpace, String str) {
        this.sender.discard(pnSpace, str);
    }

    @Override // tech.kwik.core.impl.PacketProcessor
    public PacketProcessor.ProcessResult process(InitialPacket initialPacket, PacketMetaData packetMetaData) {
        if (initialPacket.getToken() != null && initialPacket.getToken().length > 0) {
            this.log.error("Received Initial packet with non-zero token length; discarding packet");
            return PacketProcessor.ProcessResult.Abort;
        }
        if (!initialPacket.getVersion().equals(this.quicVersion.getVersion())) {
            handleVersionNegotiation(initialPacket.getVersion());
        }
        this.connectionIdManager.registerInitialPeerCid(initialPacket.getSourceConnectionId());
        processFrames(initialPacket, packetMetaData);
        this.ignoreVersionNegotiation = true;
        return PacketProcessor.ProcessResult.Continue;
    }

    private void handleVersionNegotiation(Version version) {
        if (!version.equals(this.quicVersion.getVersion()) && version.equals(this.preferredVersion) && this.versionNegotiationStatus == QuicConnectionImpl.VersionNegotiationStatus.NotStarted) {
            this.versionNegotiationStatus = QuicConnectionImpl.VersionNegotiationStatus.VersionChangeUnconfirmed;
            this.quicVersion.setVersion(version);
            this.connectionSecrets.recomputeInitialKeys();
        }
    }

    @Override // tech.kwik.core.impl.PacketProcessor
    public PacketProcessor.ProcessResult process(HandshakePacket handshakePacket, PacketMetaData packetMetaData) {
        processFrames(handshakePacket, packetMetaData);
        return PacketProcessor.ProcessResult.Continue;
    }

    @Override // tech.kwik.core.impl.PacketProcessor
    public PacketProcessor.ProcessResult process(ShortHeaderPacket shortHeaderPacket, PacketMetaData packetMetaData) {
        this.connectionIdManager.registerConnectionIdInUse(shortHeaderPacket.getDestinationConnectionId());
        processFrames(shortHeaderPacket, packetMetaData);
        return PacketProcessor.ProcessResult.Continue;
    }

    @Override // tech.kwik.core.impl.PacketProcessor
    public PacketProcessor.ProcessResult process(VersionNegotiationPacket versionNegotiationPacket, PacketMetaData packetMetaData) {
        if (!this.ignoreVersionNegotiation && !versionNegotiationPacket.getServerSupportedVersions().contains(this.quicVersion.getVersion())) {
            this.log.info("Server doesn't support " + this.quicVersion + ", but only: " + ((String) versionNegotiationPacket.getServerSupportedVersions().stream().map(new Function() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda14
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((Version) obj).toString();
                }
            }).collect(Collectors.joining(", "))));
            throw new VersionNegotiationFailure();
        }
        this.log.debug("Ignoring Version Negotiation packet");
        return PacketProcessor.ProcessResult.Continue;
    }

    @Override // tech.kwik.core.impl.PacketProcessor
    public PacketProcessor.ProcessResult process(RetryPacket retryPacket, PacketMetaData packetMetaData) {
        if (retryPacket.validateIntegrityTag(this.connectionIdManager.getOriginalDestinationConnectionId())) {
            if (!this.processedRetryPacket) {
                this.processedRetryPacket = true;
                this.token = retryPacket.getRetryToken();
                this.sender.setInitialToken(this.token);
                EncryptionLevel encryptionLevel = EncryptionLevel.Initial;
                getCryptoStream(encryptionLevel).reset();
                byte[] sourceConnectionId = retryPacket.getSourceConnectionId();
                this.connectionIdManager.registerInitialPeerCid(sourceConnectionId);
                this.connectionIdManager.registerRetrySourceConnectionId(sourceConnectionId);
                this.log.debug("Changing destination connection id into: " + Bytes.bytesToHex(sourceConnectionId));
                generateInitialKeys();
                ((ClientRolePacketParser) this.parser).setOriginalDestinationConnectionId(sourceConnectionId);
                this.sender.resetRecovery(PnSpace.Initial);
                getCryptoStream(encryptionLevel).write(this.originalClientHello, true);
            } else {
                this.log.error("Ignoring RetryPacket, because already processed one.");
            }
        } else {
            this.log.error("Discarding Retry packet, because integrity tag is invalid.");
        }
        return PacketProcessor.ProcessResult.Continue;
    }

    @Override // tech.kwik.core.impl.PacketProcessor
    public PacketProcessor.ProcessResult process(ZeroRttPacket zeroRttPacket, PacketMetaData packetMetaData) {
        return PacketProcessor.ProcessResult.Abort;
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(HandshakeDoneFrame handshakeDoneFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        synchronized (this.handshakeStateLock) {
            try {
                HandshakeState handshakeState = this.handshakeState;
                HandshakeState handshakeState2 = HandshakeState.Confirmed;
                if (handshakeState.transitionAllowed(handshakeState2)) {
                    this.handshakeState = handshakeState2;
                    this.handshakeStateListeners.forEach(new Consumer() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda15
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            this.f$0.lambda$process$9((HandshakeStateListener) obj);
                        }
                    });
                } else {
                    this.log.debug("Handshake state cannot be set to Confirmed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.sender.discard(PnSpace.Handshake, "HandshakeDone is received");
        this.connectionSecrets.discardKeys(EncryptionLevel.Handshake);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$9(HandshakeStateListener handshakeStateListener) {
        handshakeStateListener.handshakeStateChangedEvent(this.handshakeState);
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(NewTokenFrame newTokenFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        if (newTokenFrame.getToken().length == 0) {
            immediateCloseWithError(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR, "empty token in NEW_TOKEN frame");
        }
    }

    @Override // tech.kwik.core.frame.FrameProcessor
    public void process(RetireConnectionIdFrame retireConnectionIdFrame, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        this.connectionIdManager.process(retireConnectionIdFrame, quicPacket.getDestinationConnectionId());
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected void immediateCloseWithError(long j, QuicConnectionImpl.ErrorType errorType, String str) {
        super.immediateCloseWithError(j, errorType, str);
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected void cryptoProcessingErrorOcurred(Exception exc) {
        if (this.connectionState == QuicConnectionImpl.Status.Handshaking) {
            this.handshakeError = exc.toString();
            this.log.error("Handshake failed with crypto error", exc);
        } else {
            this.log.error("Processing crypto frame failed with ", exc);
        }
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected void peerClosedWithError(ConnectionCloseFrame connectionCloseFrame) {
        super.peerClosedWithError(connectionCloseFrame);
        if (this.connectionState == QuicConnectionImpl.Status.Handshaking) {
            this.handshakeError = "Server closed connection: " + determineClosingErrorMessage(connectionCloseFrame);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // tech.kwik.core.impl.QuicConnectionImpl
    /* JADX INFO: renamed from: terminate */
    public void lambda$immediateCloseWithError$5() {
        super.lambda$immediateCloseWithError$5();
        this.handshakeFinishedCondition.countDown();
        this.receiver.shutdown();
        this.socket.close();
        if (this.receiverThread != null) {
            this.receiverThread.interrupt();
        }
    }

    void setPeerTransportParameters(TransportParameters transportParameters) throws TransportError {
        validateTransportParameters(transportParameters);
        if (verifyConnectionIds(transportParameters)) {
            if (this.versionNegotiationStatus == QuicConnectionImpl.VersionNegotiationStatus.VersionChangeUnconfirmed) {
                verifyVersionNegotiation(transportParameters);
            }
            this.peerTransportParams = transportParameters;
            if (this.flowController == null) {
                this.flowController = new FlowControl(Role.Client, this.peerTransportParams.getInitialMaxData(), this.peerTransportParams.getInitialMaxStreamDataBidiLocal(), this.peerTransportParams.getInitialMaxStreamDataBidiRemote(), this.peerTransportParams.getInitialMaxStreamDataUni(), this.log);
                this.streamManager.setFlowController(this.flowController);
            } else {
                this.log.debug("Updating flow controller with new transport parameters");
                this.flowController.updateInitialValues(this.peerTransportParams);
            }
            this.connectionIdManager.registerPeerCidLimit(this.peerTransportParams.getActiveConnectionIdLimit());
            determineIdleTimeout(this.transportParams.getMaxIdleTimeout(), this.peerTransportParams.getMaxIdleTimeout());
            this.connectionIdManager.setInitialStatelessResetToken(this.peerTransportParams.getStatelessResetToken());
            if (this.processedRetryPacket) {
                if (this.peerTransportParams.getRetrySourceConnectionId() == null || !this.connectionIdManager.validateRetrySourceConnectionId(this.peerTransportParams.getRetrySourceConnectionId())) {
                    throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR, "incorrect retry_source_connection_id transport parameter");
                }
            } else if (this.peerTransportParams.getRetrySourceConnectionId() != null) {
                throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR, "unexpected retry_source_connection_id transport parameter");
            }
            processCommonTransportParameters(this.peerTransportParams);
        }
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected void validateTransportParameters(TransportParameters transportParameters) throws TransportError {
        super.validateTransportParameters(transportParameters);
        if (transportParameters.getStatelessResetToken() != null && transportParameters.getStatelessResetToken().length != 16) {
            throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR, "Invalid stateless reset token length");
        }
        if (transportParameters.getPreferredAddress() != null) {
            if (this.connectionIdManager.getCurrentPeerConnectionId().length == 0) {
                throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR, "Unexpected preferred address parameter for server using zero-length connection ID");
            }
            if (transportParameters.getPreferredAddress().getConnectionId().length == 0) {
                throw new TransportError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR, "Preferred address with zero-length connection ID");
            }
        }
    }

    private void setZeroRttTransportParameters(TransportParameters transportParameters) {
        determineIdleTimeout(this.transportParams.getMaxIdleTimeout(), transportParameters.getMaxIdleTimeout());
        this.flowController = new FlowControl(Role.Client, transportParameters.getInitialMaxData(), transportParameters.getInitialMaxStreamDataBidiLocal(), transportParameters.getInitialMaxStreamDataBidiRemote(), transportParameters.getInitialMaxStreamDataUni(), this.log);
        this.streamManager.setFlowController(this.flowController);
        this.streamManager.setInitialMaxStreamsBidi(transportParameters.getInitialMaxStreamsBidi());
        this.streamManager.setInitialMaxStreamsUni(transportParameters.getInitialMaxStreamsUni());
        this.connectionIdManager.registerPeerCidLimit(transportParameters.getActiveConnectionIdLimit());
    }

    private void verifyVersionNegotiation(TransportParameters transportParameters) {
        TransportParameters.VersionInformation versionInformation = transportParameters.getVersionInformation();
        if (versionInformation == null || !versionInformation.getChosenVersion().equals(this.quicVersion.getVersion())) {
            this.log.error(String.format("Chosen version is not equal to negotiated version: connection version: %s, version info: %s", this.quicVersion, versionInformation));
            immediateCloseWithError(QuicConstants$TransportErrorCode.VERSION_NEGOTIATION_ERROR.value, "Chosen version does not match packet version");
        } else {
            this.versionNegotiationStatus = QuicConnectionImpl.VersionNegotiationStatus.VersionNegotiated;
            this.log.info(String.format("Version negotiation resulted in changing version from %s to %s", this.originalVersion, this.quicVersion));
        }
    }

    private boolean verifyConnectionIds(TransportParameters transportParameters) {
        if (transportParameters.getInitialSourceConnectionId() == null || transportParameters.getOriginalDestinationConnectionId() == null) {
            this.log.error("Missing connection id from server transport parameter");
            if (transportParameters.getInitialSourceConnectionId() == null) {
                immediateCloseWithError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR.value, "missing initial_source_connection_id transport parameter");
            } else {
                immediateCloseWithError(QuicConstants$TransportErrorCode.TRANSPORT_PARAMETER_ERROR.value, "missing original_destination_connection_id transport parameter");
            }
            return false;
        }
        if (!Arrays.equals(this.connectionIdManager.getCurrentPeerConnectionId(), transportParameters.getInitialSourceConnectionId())) {
            this.log.error("Source connection id does not match corresponding transport parameter");
            immediateCloseWithError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value, "initial_source_connection_id transport parameter does not match");
            return false;
        }
        if (Arrays.equals(this.connectionIdManager.getOriginalDestinationConnectionId(), transportParameters.getOriginalDestinationConnectionId())) {
            return true;
        }
        this.log.error("Original destination connection id does not match corresponding transport parameter");
        immediateCloseWithError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value, "original_destination_connection_id transport parameter does not match");
        return false;
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    public void abortConnection(Throwable th) {
        if (this.connectionState == QuicConnectionImpl.Status.Handshaking) {
            this.handshakeError = th.toString();
        }
        this.connectionState = QuicConnectionImpl.Status.Error;
        if (th != null) {
            this.log.error("Aborting connection because of error", th);
        }
        this.handshakeFinishedCondition.countDown();
        this.sender.stop();
        lambda$immediateCloseWithError$5();
        this.streamManager.abortAll();
    }

    protected boolean checkForStatelessResetToken(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        byteBuffer.get(bArr);
        return this.connectionIdManager.isStatelessResetToken(bArr);
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected boolean usingIPv4() {
        return this.usingIPv4;
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected SenderImpl getSender() {
        return this.sender;
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected GlobalAckGenerator getAckGenerator() {
        return this.ackGenerator;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // tech.kwik.core.impl.QuicConnectionImpl
    public TlsClientEngine getTlsEngine() {
        return this.tlsEngine;
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected StreamManager getStreamManager() {
        return this.streamManager;
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    protected ConnectionIdManager getConnectionIdManager() {
        return this.connectionIdManager;
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    public byte[] getSourceConnectionId() {
        return this.connectionIdManager.getCurrentConnectionId();
    }

    @Override // tech.kwik.core.impl.QuicConnectionImpl
    public byte[] getDestinationConnectionId() {
        return this.connectionIdManager.getCurrentPeerConnectionId();
    }

    @Override // tech.kwik.core.QuicConnection
    public void setPeerInitiatedStreamCallback(Consumer consumer) {
        this.streamManager.setPeerInitiatedStreamCallback(consumer);
    }

    @Override // tech.kwik.core.QuicConnection
    public void setDefaultBidirectionalStreamReceiveBufferSize(long j) {
        if (j < 1024) {
            throw new IllegalArgumentException("Receiver buffer size must be at least 1024");
        }
        if (j > this.connectionProperties.maxConnectionBufferSize()) {
            throw new IllegalArgumentException("Bidirectional stream buffer size cannot be larger than connection buffer size");
        }
        if (this.connectionState == QuicConnectionImpl.Status.Created) {
            this.connectionProperties.setMaxBidirectionalStreamBufferSize(j);
        } else {
            if (this.connectionState == QuicConnectionImpl.Status.Connected) {
                this.streamManager.setDefaultBidirectionalStreamReceiveBufferSize(j);
                return;
            }
            throw new IllegalStateException("Cannot change setting while connection is being established or closed");
        }
    }

    public void addNewSessionTicket(NewSessionTicket newSessionTicket) {
        if (newSessionTicket.hasEarlyDataExtension() && newSessionTicket.getEarlyDataMaxSize() != 4294967295L) {
            this.log.error("Invalid quic new session ticket (invalid early data size); ignoring ticket.");
        }
        this.newSessionTickets.add(new QuicSessionTicketImpl(newSessionTicket, this.peerTransportParams));
    }

    public void setEarlyDataStatus(EarlyDataStatus earlyDataStatus) {
        this.earlyDataStatus = earlyDataStatus;
    }

    @Override // tech.kwik.core.QuicClientConnection
    public boolean isConnected() {
        return this.connectionState == QuicConnectionImpl.Status.Connected;
    }

    protected void trustAnyServerCertificate() {
        X509TrustManager x509TrustManager = new X509TrustManager() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl.2
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return null;
            }
        };
        String property = System.getProperty("tech.kwik.core.no-security-warnings");
        if (property == null || !property.toLowerCase().equals("true")) {
            System.out.println("SECURITY WARNING: INSECURE configuration! Server certificate validation is disabled; QUIC connections may be subject to man-in-the-middle attacks!");
        }
        this.tlsEngine.setTrustManager(x509TrustManager);
        this.tlsEngine.setHostnameVerifier(new HostnameVerifier() { // from class: tech.kwik.core.impl.QuicClientConnectionImpl$$ExternalSyntheticLambda7
            @Override // tech.kwik.agent15.engine.HostnameVerifier
            public final boolean verify(String str, X509Certificate x509Certificate) {
                return QuicClientConnectionImpl.lambda$trustAnyServerCertificate$10(str, x509Certificate);
            }
        });
    }

    protected void setTrustManager(X509TrustManager x509TrustManager) {
        this.tlsEngine.setTrustManager(x509TrustManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyManager(X509ExtendedKeyManager x509ExtendedKeyManager) {
        this.keyManager = x509ExtendedKeyManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableQuantumReadinessTest(int i) {
        this.clientHelloEnlargement = Integer.valueOf(i);
    }

    public String toString() {
        return "ClientConnection[" + Bytes.bytesToHex(this.connectionIdManager.getOriginalDestinationConnectionId()) + "/" + Bytes.bytesToHex(this.connectionIdManager.getInitialConnectionId()) + "(" + getQuicVersion() + ") with " + new InetSocketAddress(this.serverAddress, this.serverPort) + "]";
    }

    public static QuicClientConnection.Builder newBuilder() {
        return new BuilderImpl();
    }

    private static class BuilderImpl implements QuicClientConnection.Builder {
        private String applicationProtocol;
        private List cipherSuites;
        private X509Certificate clientCertificate;
        private PrivateKey clientCertificateKey;
        private long connectTimeoutInMillis;
        private Integer connectionIdLength;
        protected ClientConnectionConfig connectionProperties;
        private X509TrustManager customTrustManager;
        private boolean enableDatagramExtension;
        private String host;
        private Integer initialRtt;
        private InetTools.IPversionOption ipVersionOption;
        private X509ExtendedKeyManager keyManager;
        private String keyPassword;
        private KeyStore keyStore;
        private Logger log;
        private boolean omitCertificateCheck;
        private int port;
        private QuicConnection.QuicVersion preferredVersion;
        private String proxyHost;
        private Integer quantumReadinessTest;
        private QuicConnection.QuicVersion quicVersion;
        private Path secretsFile;
        private QuicSessionTicket sessionTicket;
        private DatagramSocketFactory socketFactory;

        private BuilderImpl() {
            this.connectionProperties = new ClientConnectionConfig();
            this.quicVersion = QuicConnection.QuicVersion.V1;
            this.log = new NullLogger();
            this.cipherSuites = new ArrayList();
            this.connectTimeoutInMillis = 10000L;
            this.applicationProtocol = "";
            this.connectionProperties.setMaxIdleTimeout(60000);
            this.connectionProperties.setMaxOpenPeerInitiatedUnidirectionalStreams(3);
            this.connectionProperties.setMaxOpenPeerInitiatedBidirectionalStreams(3);
            this.connectionProperties.setMaxConnectionBufferSize(2500000L);
            this.connectionProperties.setMaxUnidirectionalStreamBufferSize(250000L);
            this.connectionProperties.setMaxBidirectionalStreamBufferSize(250000L);
            this.connectionProperties.setActiveConnectionIdLimit(2);
            this.connectionProperties.setMaxUdpPayloadSize(1500);
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnectionImpl build() {
            checkBuilderArguments();
            if (this.cipherSuites.isEmpty()) {
                this.cipherSuites.add(TlsConstants.CipherSuite.TLS_AES_128_GCM_SHA256);
            }
            QuicClientConnectionImpl quicClientConnectionImpl = new QuicClientConnectionImpl(this.host, this.port, this.ipVersionOption, this.applicationProtocol, this.connectTimeoutInMillis, this.connectionProperties, this.sessionTicket, Version.of(this.quicVersion), Version.of(this.preferredVersion), this.log, this.proxyHost, this.secretsFile, this.initialRtt, this.connectionIdLength, this.cipherSuites, this.clientCertificate, this.clientCertificateKey, this.socketFactory);
            if (this.omitCertificateCheck) {
                quicClientConnectionImpl.trustAnyServerCertificate();
            }
            X509TrustManager x509TrustManager = this.customTrustManager;
            if (x509TrustManager != null) {
                quicClientConnectionImpl.setTrustManager(x509TrustManager);
            }
            X509ExtendedKeyManager x509ExtendedKeyManager = this.keyManager;
            if (x509ExtendedKeyManager != null) {
                quicClientConnectionImpl.setKeyManager(x509ExtendedKeyManager);
            }
            Integer num = this.quantumReadinessTest;
            if (num != null) {
                quicClientConnectionImpl.enableQuantumReadinessTest(num.intValue());
            }
            if (this.enableDatagramExtension) {
                quicClientConnectionImpl.enableDatagramExtension();
            }
            return quicClientConnectionImpl;
        }

        private void checkBuilderArguments() {
            if (this.host == null) {
                throw new IllegalStateException("Cannot create connection when URI is not set");
            }
            if (PeerConnectionClient$$ExternalSyntheticBackport0.m(this.applicationProtocol)) {
                throw new IllegalStateException("Application protocol must be set");
            }
            if (this.connectTimeoutInMillis < 1) {
                throw new IllegalArgumentException("Connect timeout must be larger than 0.");
            }
            Integer num = this.initialRtt;
            if (num != null && num.intValue() < 1) {
                throw new IllegalArgumentException("Initial RTT must be larger than 0.");
            }
            X509Certificate x509Certificate = this.clientCertificate;
            if (x509Certificate != null && this.keyStore != null) {
                throw new IllegalArgumentException("Cannot set both client certificate and key manager");
            }
            if (x509Certificate != null && this.clientCertificateKey == null) {
                throw new IllegalArgumentException("Client certificate key must be set when client certificate is set");
            }
            if (this.keyStore != null && this.keyPassword == null) {
                throw new IllegalArgumentException("Key password must be set when key manager is set");
            }
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder applicationProtocol(String str) {
            Objects.requireNonNull(str);
            this.applicationProtocol = str;
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder connectTimeout(Duration duration) {
            this.connectTimeoutInMillis = duration.toMillis();
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder maxOpenPeerInitiatedBidirectionalStreams(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Max open peer initiated bidirectional streams must be larger than 0.");
            }
            this.connectionProperties.setMaxOpenPeerInitiatedBidirectionalStreams(i);
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder maxOpenPeerInitiatedUnidirectionalStreams(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Max open peer initiated unidirectional streams must be larger than 0.");
            }
            this.connectionProperties.setMaxOpenPeerInitiatedUnidirectionalStreams(i);
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder version(QuicConnection.QuicVersion quicVersion) {
            this.quicVersion = quicVersion;
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder logger(Logger logger) {
            Objects.requireNonNull(logger);
            this.log = logger;
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder uri(URI uri) {
            this.host = uri.getHost();
            this.port = uri.getPort();
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder noServerCertificateCheck() {
            this.omitCertificateCheck = true;
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder customTrustManager(X509TrustManager x509TrustManager) {
            this.customTrustManager = x509TrustManager;
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder clientKeyManager(X509ExtendedKeyManager x509ExtendedKeyManager) {
            this.keyManager = x509ExtendedKeyManager;
            return this;
        }

        @Override // tech.kwik.core.QuicClientConnection.Builder
        public QuicClientConnection.Builder socketFactory(DatagramSocketFactory datagramSocketFactory) {
            this.socketFactory = datagramSocketFactory;
            return this;
        }
    }
}
