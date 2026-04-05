package tech.kwik.core.cid;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.frame.NewConnectionIdFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.RetireConnectionIdFrame;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.send.Sender;
import tech.kwik.core.server.ServerConnectionRegistry;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionIdManager {
    private final SourceConnectionIdRegistry cidRegistry;
    private final BiConsumer closeConnectionCallback;
    private final int connectionIdLength;
    private final ServerConnectionRegistry connectionRegistry;
    private final byte[] initialConnectionId;
    private final byte[] initialPeerConnectionId;
    private volatile int maxPeerCids;
    private final byte[] originalDestinationConnectionId;
    private final DestinationConnectionIdRegistry peerCidRegistry;
    private volatile byte[] retrySourceCid;
    private final Sender sender;
    private volatile int maxCids = 2;
    private final Version quicVersion = Version.QUIC_version_1;

    public ConnectionIdManager(Integer num, int i, Sender sender, BiConsumer biConsumer, Logger logger) {
        this.maxPeerCids = i;
        this.sender = sender;
        SourceConnectionIdRegistry sourceConnectionIdRegistry = new SourceConnectionIdRegistry(num, logger);
        this.cidRegistry = sourceConnectionIdRegistry;
        this.connectionIdLength = sourceConnectionIdRegistry.getConnectionIdlength();
        this.initialConnectionId = sourceConnectionIdRegistry.getCurrent();
        this.closeConnectionCallback = biConsumer;
        byte[] bArr = new byte[8];
        this.originalDestinationConnectionId = bArr;
        new SecureRandom().nextBytes(bArr);
        this.peerCidRegistry = new DestinationConnectionIdRegistry(bArr, logger);
        this.initialPeerConnectionId = bArr;
        this.connectionRegistry = new ServerConnectionRegistry() { // from class: tech.kwik.core.cid.ConnectionIdManager.1
            @Override // tech.kwik.core.server.ServerConnectionRegistry
            public void deregisterConnectionId(byte[] bArr2) {
            }

            @Override // tech.kwik.core.server.ServerConnectionRegistry
            public void registerAdditionalConnectionId(byte[] bArr2, byte[] bArr3) {
            }
        };
    }

    public void process(NewConnectionIdFrame newConnectionIdFrame) {
        if (this.peerCidRegistry == null) {
            this.closeConnectionCallback.accept(Integer.valueOf(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value), "new connection id frame not allowed when using zero-length connection ID");
            return;
        }
        if (newConnectionIdFrame.getRetirePriorTo() > newConnectionIdFrame.getSequenceNr()) {
            this.closeConnectionCallback.accept(Integer.valueOf(QuicConstants$TransportErrorCode.FRAME_ENCODING_ERROR.value), "exceeding active connection id limit");
            return;
        }
        if (!this.peerCidRegistry.connectionIds.containsKey(Integer.valueOf(newConnectionIdFrame.getSequenceNr()))) {
            if (!this.peerCidRegistry.registerNewConnectionId(newConnectionIdFrame.getSequenceNr(), newConnectionIdFrame.getConnectionId(), newConnectionIdFrame.getStatelessResetToken())) {
                lambda$process$0(Integer.valueOf(newConnectionIdFrame.getSequenceNr()));
            }
        } else if (!Arrays.equals(((ConnectionIdInfo) this.peerCidRegistry.connectionIds.get(Integer.valueOf(newConnectionIdFrame.getSequenceNr()))).getConnectionId(), newConnectionIdFrame.getConnectionId())) {
            this.closeConnectionCallback.accept(Integer.valueOf(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value), "different cids or same sequence number");
            return;
        }
        if (newConnectionIdFrame.getRetirePriorTo() > 0) {
            this.peerCidRegistry.retireAllBefore(newConnectionIdFrame.getRetirePriorTo()).forEach(new Consumer() { // from class: tech.kwik.core.cid.ConnectionIdManager$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$process$0((Integer) obj);
                }
            });
        }
        if (this.peerCidRegistry.getActiveConnectionIds().size() > this.maxPeerCids) {
            this.closeConnectionCallback.accept(Integer.valueOf(QuicConstants$TransportErrorCode.CONNECTION_ID_LIMIT_ERROR.value), "exceeding active connection id limit");
        }
    }

    public void process(RetireConnectionIdFrame retireConnectionIdFrame, byte[] bArr) {
        if (retireConnectionIdFrame.getSequenceNr() > this.cidRegistry.getMaxSequenceNr()) {
            this.closeConnectionCallback.accept(Integer.valueOf(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value), "invalid connection ID sequence number");
            return;
        }
        int sequenceNr = retireConnectionIdFrame.getSequenceNr();
        if (Arrays.equals(this.cidRegistry.get(sequenceNr), bArr)) {
            this.closeConnectionCallback.accept(Integer.valueOf(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION.value), "cannot retire current connection ID");
            return;
        }
        byte[] bArrRetireConnectionId = this.cidRegistry.retireConnectionId(sequenceNr);
        if (bArrRetireConnectionId != null) {
            this.connectionRegistry.deregisterConnectionId(bArrRetireConnectionId);
            if (this.cidRegistry.getActiveConnectionIds().size() < this.maxCids) {
                sendNewCid(0);
            }
        }
    }

    public void registerPeerCidLimit(int i) {
        this.maxCids = Integer.min(i, 6);
    }

    private ConnectionIdInfo sendNewCid(int i) {
        ConnectionIdInfo connectionIdInfoGenerateNew = this.cidRegistry.generateNew();
        this.connectionRegistry.registerAdditionalConnectionId(this.cidRegistry.getActive(), connectionIdInfoGenerateNew.getConnectionId());
        this.sender.send(new NewConnectionIdFrame(this.quicVersion, connectionIdInfoGenerateNew.getSequenceNumber(), i, connectionIdInfoGenerateNew.getConnectionId()), EncryptionLevel.App, new ConnectionIdManager$$ExternalSyntheticLambda1(this));
        return connectionIdInfoGenerateNew;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitFrame(QuicFrame quicFrame) {
        this.sender.send(quicFrame, EncryptionLevel.App, new ConnectionIdManager$$ExternalSyntheticLambda1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendRetireCid, reason: merged with bridge method [inline-methods] */
    public void lambda$process$0(Integer num) {
        this.sender.send(new RetireConnectionIdFrame(this.quicVersion, num.intValue()), EncryptionLevel.App, new ConnectionIdManager$$ExternalSyntheticLambda1(this));
    }

    public List getActiveConnectionIds() {
        return this.cidRegistry.getActiveConnectionIds();
    }

    public byte[] getCurrentPeerConnectionId() {
        DestinationConnectionIdRegistry destinationConnectionIdRegistry = this.peerCidRegistry;
        if (destinationConnectionIdRegistry != null) {
            return destinationConnectionIdRegistry.getCurrent();
        }
        return new byte[0];
    }

    public byte[] getInitialConnectionId() {
        return this.initialConnectionId;
    }

    public byte[] getOriginalDestinationConnectionId() {
        return this.originalDestinationConnectionId;
    }

    public void registerConnectionIdInUse(byte[] bArr) {
        if (!this.cidRegistry.registerUsedConnectionId(bArr) || this.cidRegistry.getActiveConnectionIds().size() >= this.maxCids) {
            return;
        }
        sendNewCid(0);
    }

    public void registerRetrySourceConnectionId(byte[] bArr) {
        this.retrySourceCid = bArr;
    }

    public boolean validateRetrySourceConnectionId(byte[] bArr) {
        return Arrays.equals(this.retrySourceCid, bArr);
    }

    public void registerInitialPeerCid(byte[] bArr) {
        this.peerCidRegistry.replaceInitialConnectionId(bArr);
    }

    public void setInitialStatelessResetToken(byte[] bArr) {
        this.peerCidRegistry.setInitialStatelessResetToken(bArr);
    }

    public boolean isStatelessResetToken(byte[] bArr) {
        return this.peerCidRegistry.isStatelessResetToken(bArr);
    }

    public int getConnectionIdLength() {
        return this.connectionIdLength;
    }

    public byte[] getCurrentConnectionId() {
        return this.cidRegistry.getActive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isActiveCid$2(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr2, bArr);
    }

    public boolean isActiveCid(final byte[] bArr) {
        return getActiveConnectionIds().stream().anyMatch(new Predicate() { // from class: tech.kwik.core.cid.ConnectionIdManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ConnectionIdManager.lambda$isActiveCid$2(bArr, (byte[]) obj);
            }
        });
    }
}
