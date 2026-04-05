package tech.kwik.core.crypto;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import tech.kwik.agent15.ProtectionKeysType;
import tech.kwik.agent15.TlsConstants;
import tech.kwik.agent15.alert.InternalErrorAlert;
import tech.kwik.agent15.engine.TlsEngine;
import tech.kwik.agent15.engine.TlsMessageParser;
import tech.kwik.agent15.extension.Extension;
import tech.kwik.agent15.extension.ExtensionParser;
import tech.kwik.agent15.handshake.CertificateMessage;
import tech.kwik.agent15.handshake.CertificateRequestMessage;
import tech.kwik.agent15.handshake.CertificateVerifyMessage;
import tech.kwik.agent15.handshake.ClientHello;
import tech.kwik.agent15.handshake.EncryptedExtensions;
import tech.kwik.agent15.handshake.FinishedMessage;
import tech.kwik.agent15.handshake.HandshakeMessage;
import tech.kwik.agent15.handshake.NewSessionTicketMessage;
import tech.kwik.agent15.handshake.ServerHello;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.frame.CryptoFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.log.Logger;
import tech.kwik.core.send.Sender;
import tech.kwik.core.stream.ReceiveBuffer;
import tech.kwik.core.stream.ReceiveBufferImpl;
import tech.kwik.core.tls.QuicTransportParametersExtension;

/* JADX INFO: loaded from: classes5.dex */
public class CryptoStream {
    private final List bufferedMessages;
    private volatile boolean buffering;
    private final List dataToSend;
    private volatile int dataToSendOffset;
    private final EncryptionLevel encryptionLevel;
    private final Logger log;
    private final int maxMessageSize;
    private final List messagesReceived;
    private final List messagesSent;
    private volatile int msgSize;
    private volatile boolean msgSizeRead = false;
    private volatile byte msgType;
    private final Role peerRole;
    private final VersionHolder quicVersion;
    private volatile int readOffset;
    private final ReceiveBuffer receiveBuffer;
    private volatile int sendStreamSize;
    private volatile Sender sender;
    private volatile TlsEngine tlsEngine;
    private final TlsMessageParser tlsMessageParser;
    private final ProtectionKeysType tlsProtectionType;

    public CryptoStream(VersionHolder versionHolder, EncryptionLevel encryptionLevel, Role role, TlsEngine tlsEngine, Logger logger, Sender sender) {
        ProtectionKeysType protectionKeysType;
        this.quicVersion = versionHolder;
        this.encryptionLevel = encryptionLevel;
        this.peerRole = role.other();
        this.tlsEngine = tlsEngine;
        this.log = logger;
        this.sender = sender;
        if (encryptionLevel == EncryptionLevel.Handshake) {
            protectionKeysType = ProtectionKeysType.Handshake;
        } else {
            protectionKeysType = encryptionLevel == EncryptionLevel.App ? ProtectionKeysType.Application : ProtectionKeysType.None;
        }
        this.tlsProtectionType = protectionKeysType;
        this.messagesReceived = new ArrayList();
        this.messagesSent = new ArrayList();
        this.bufferedMessages = new ArrayList();
        this.tlsMessageParser = new TlsMessageParser(new ExtensionParser() { // from class: tech.kwik.core.crypto.CryptoStream$$ExternalSyntheticLambda2
            @Override // tech.kwik.agent15.extension.ExtensionParser
            public final Extension apply(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType) {
                return this.f$0.quicExtensionsParser(byteBuffer, handshakeType);
            }
        });
        this.dataToSend = new ArrayList();
        this.maxMessageSize = determineMaxMessageSize(role, encryptionLevel);
        this.receiveBuffer = new ReceiveBufferImpl();
    }

    public void add(CryptoFrame cryptoFrame) throws InternalErrorAlert, TransportError {
        try {
            boolean zAdd = this.receiveBuffer.add(cryptoFrame);
            long jBytesAvailable = this.receiveBuffer.bytesAvailable();
            if (cryptoFrame.getUpToOffset() - (((long) this.readOffset) + jBytesAvailable) > 4096) {
                throw new TransportError(QuicConstants$TransportErrorCode.CRYPTO_BUFFER_EXCEEDED);
            }
            if (!zAdd) {
                this.log.debug("Discarding " + cryptoFrame + ", because stream already parsed to " + this.receiveBuffer.readOffset());
                return;
            }
            while (true) {
                if ((!this.msgSizeRead || jBytesAvailable < this.msgSize) && (this.msgSizeRead || jBytesAvailable < 4)) {
                    return;
                }
                if (!this.msgSizeRead && jBytesAvailable >= 4) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                    this.readOffset += this.receiveBuffer.read(byteBufferAllocate);
                    this.msgType = byteBufferAllocate.get(0);
                    byteBufferAllocate.put(0, (byte) 0);
                    this.msgSize = byteBufferAllocate.getInt();
                    if (this.msgSize > this.maxMessageSize) {
                        throw new InternalErrorAlert("TLS message size too large: " + this.msgSize);
                    }
                    this.msgSizeRead = true;
                    jBytesAvailable -= 4;
                }
                if (this.msgSizeRead && jBytesAvailable >= this.msgSize) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(this.msgSize + 4);
                    byteBufferAllocate2.putInt(this.msgSize);
                    byteBufferAllocate2.put(0, this.msgType);
                    int i = this.receiveBuffer.read(byteBufferAllocate2);
                    this.readOffset += i;
                    jBytesAvailable -= (long) i;
                    this.msgSizeRead = false;
                    processMessage(byteBufferAllocate2);
                    if (byteBufferAllocate2.hasRemaining()) {
                        throw new RuntimeException();
                    }
                }
            }
        } catch (IOException unused) {
            throw new RuntimeException();
        }
    }

    private void processMessage(ByteBuffer byteBuffer) {
        if (!this.buffering) {
            this.messagesReceived.add(this.tlsMessageParser.parseAndProcessHandshakeMessage(byteBuffer, this.tlsEngine, this.tlsProtectionType));
        } else {
            this.bufferedMessages.add(this.tlsMessageParser.parseAndProcessHandshakeMessage(byteBuffer, getTlsEngineStub(), this.tlsProtectionType));
        }
    }

    Extension quicExtensionsParser(ByteBuffer byteBuffer, TlsConstants.HandshakeType handshakeType) {
        short s = byteBuffer.getShort();
        if (QuicTransportParametersExtension.isCodepoint(this.quicVersion.getVersion(), s & 65535)) {
            return new QuicTransportParametersExtension(this.quicVersion.getVersion()).parse(byteBuffer, this.peerRole, this.log);
        }
        return null;
    }

    /* JADX INFO: renamed from: tech.kwik.core.crypto.CryptoStream$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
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
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.ZeroRTT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private int determineMaxMessageSize(Role role, EncryptionLevel encryptionLevel) {
        int i = AnonymousClass2.$SwitchMap$tech$kwik$core$common$EncryptionLevel[encryptionLevel.ordinal()];
        if (i == 1) {
            return 3000;
        }
        if (i == 2) {
            return role == Role.Client ? 16384 : 100;
        }
        if (i != 3) {
            return 0;
        }
        return role == Role.Client ? 65535 : 300;
    }

    public String toString() {
        return toStringWith(Collections.emptyList());
    }

    public String toStringReceived() {
        return toStringWith(this.messagesReceived);
    }

    public String toStringSent() {
        return toStringWith(this.messagesSent);
    }

    private String toStringWith(List list) {
        return "CryptoStream[" + this.encryptionLevel.name().charAt(0) + "|" + ((String) list.stream().map(new Function() { // from class: tech.kwik.core.crypto.CryptoStream$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CryptoStream.lambda$toStringWith$0((HandshakeMessage) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.crypto.CryptoStream$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CryptoStream.lambda$toStringWith$1((String) obj);
            }
        }).collect(Collectors.joining(StringUtils.COMMA))) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$toStringWith$0(HandshakeMessage handshakeMessage) {
        return handshakeMessage.getClass().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$toStringWith$1(String str) {
        return str.endsWith("Message") ? str.substring(0, str.length() - 7) : str;
    }

    public void write(HandshakeMessage handshakeMessage, boolean z) {
        write(handshakeMessage.getBytes());
        if (z) {
            this.sender.flush();
        }
        this.messagesSent.add(handshakeMessage);
    }

    void write(byte[] bArr) {
        this.dataToSend.add(ByteBuffer.wrap(bArr));
        this.sendStreamSize += bArr.length;
        this.sender.send(new CryptoStream$$ExternalSyntheticLambda3(this), 10, this.encryptionLevel, new CryptoStream$$ExternalSyntheticLambda4(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QuicFrame sendFrame(int i) {
        int i2 = this.sendStreamSize - this.dataToSendOffset;
        int iMin = Integer.min(i2, i - 10);
        if (iMin == 0) {
            return null;
        }
        if (iMin < i2) {
            this.sender.send(new CryptoStream$$ExternalSyntheticLambda3(this), 10, this.encryptionLevel, new CryptoStream$$ExternalSyntheticLambda4(this));
        }
        byte[] bArr = new byte[iMin];
        int i3 = 0;
        while (i3 < iMin) {
            int iMin2 = Integer.min(iMin - i3, ((ByteBuffer) this.dataToSend.get(0)).remaining());
            ((ByteBuffer) this.dataToSend.get(0)).get(bArr, i3, iMin2);
            if (((ByteBuffer) this.dataToSend.get(0)).remaining() == 0) {
                this.dataToSend.remove(0);
            }
            i3 += iMin2;
        }
        CryptoFrame cryptoFrame = new CryptoFrame(this.quicVersion.getVersion(), this.dataToSendOffset, bArr);
        this.dataToSendOffset += iMin;
        return cryptoFrame;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitCrypto(QuicFrame quicFrame) {
        this.log.recovery("Retransmitting " + quicFrame + " on level " + this.encryptionLevel);
        this.sender.send(quicFrame, this.encryptionLevel, new CryptoStream$$ExternalSyntheticLambda4(this));
    }

    public void reset() {
        this.dataToSendOffset = 0;
        this.sendStreamSize = 0;
        this.dataToSend.clear();
    }

    private static TlsEngine getTlsEngineStub() {
        return new TlsEngine() { // from class: tech.kwik.core.crypto.CryptoStream.1
            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(CertificateMessage certificateMessage, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(CertificateRequestMessage certificateRequestMessage, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(CertificateVerifyMessage certificateVerifyMessage, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(ClientHello clientHello, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(EncryptedExtensions encryptedExtensions, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(FinishedMessage finishedMessage, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(NewSessionTicketMessage newSessionTicketMessage, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.MessageProcessor
            public void received(ServerHello serverHello, ProtectionKeysType protectionKeysType) {
            }

            @Override // tech.kwik.agent15.engine.TrafficSecrets
            public byte[] getClientEarlyTrafficSecret() {
                return new byte[0];
            }

            @Override // tech.kwik.agent15.engine.TrafficSecrets
            public byte[] getClientHandshakeTrafficSecret() {
                return new byte[0];
            }

            @Override // tech.kwik.agent15.engine.TrafficSecrets
            public byte[] getServerHandshakeTrafficSecret() {
                return new byte[0];
            }

            @Override // tech.kwik.agent15.engine.TrafficSecrets
            public byte[] getClientApplicationTrafficSecret() {
                return new byte[0];
            }

            @Override // tech.kwik.agent15.engine.TrafficSecrets
            public byte[] getServerApplicationTrafficSecret() {
                return new byte[0];
            }
        };
    }
}
