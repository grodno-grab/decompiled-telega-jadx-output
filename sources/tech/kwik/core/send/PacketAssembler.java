package tech.kwik.core.send;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import tech.kwik.agent15.engine.impl.TlsClientEngineImpl$$ExternalSyntheticBackport1;
import tech.kwik.core.ack.AckGenerator;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.frame.PingFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.packet.HandshakePacket;
import tech.kwik.core.packet.QuicPacket;
import tech.kwik.core.packet.ShortHeaderPacket;
import tech.kwik.core.packet.ZeroRttPacket;

/* JADX INFO: loaded from: classes5.dex */
public class PacketAssembler {
    protected static final Consumer EMPTY_CALLBACK = new Consumer() { // from class: tech.kwik.core.send.PacketAssembler$$ExternalSyntheticLambda1
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            PacketAssembler.lambda$static$0((QuicFrame) obj);
        }
    };
    protected final AckGenerator ackGenerator;
    private Consumer finalizerCallback;
    protected final EncryptionLevel level;
    private final PacketNumberGenerator packetNumberGenerator;
    protected final VersionHolder quicVersion;
    protected final SendRequestQueue requestQueue;
    private volatile boolean stopping;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(QuicFrame quicFrame) {
    }

    public PacketAssembler(VersionHolder versionHolder, EncryptionLevel encryptionLevel, SendRequestQueue sendRequestQueue, AckGenerator ackGenerator) {
        this(versionHolder, encryptionLevel, sendRequestQueue, ackGenerator, new PacketNumberGenerator());
    }

    public PacketAssembler(VersionHolder versionHolder, EncryptionLevel encryptionLevel, SendRequestQueue sendRequestQueue, AckGenerator ackGenerator, PacketNumberGenerator packetNumberGenerator) {
        this.quicVersion = versionHolder;
        this.level = encryptionLevel;
        this.requestQueue = sendRequestQueue;
        this.ackGenerator = ackGenerator;
        this.packetNumberGenerator = packetNumberGenerator;
    }

    Optional assemble(int i, int i2, byte[] bArr, byte[] bArr2) {
        AckFrame ackFrame;
        Optional optionalOf;
        Consumer consumer;
        int iMin = Integer.min(i, i2);
        QuicPacket quicPacketCreatePacket = createPacket(bArr, bArr2);
        List arrayList = new ArrayList();
        if (this.requestQueue.mustAndWillSendAck() && this.ackGenerator.hasNewAckToSend()) {
            ackFrame = (AckFrame) this.ackGenerator.generateAck().get();
            if (quicPacketCreatePacket.estimateLength(ackFrame.getFrameLength()) <= i2) {
                quicPacketCreatePacket.addFrame(ackFrame);
                arrayList.add(EMPTY_CALLBACK);
                this.ackGenerator.registerAckSendWithPacket(ackFrame, quicPacketCreatePacket.getPacketNumber().longValue());
            } else {
                this.requestQueue.addAckRequest();
                return Optional.empty();
            }
        } else {
            ackFrame = null;
        }
        int frameLength = (ackFrame == null && this.requestQueue.hasRequests() && this.ackGenerator.hasAckToSend() && (ackFrame = (AckFrame) this.ackGenerator.generateAck().orElse(null)) != null) ? ackFrame.getFrameLength() : 0;
        if (this.requestQueue.hasProbeWithData()) {
            List probe = this.requestQueue.getProbe();
            if (quicPacketCreatePacket.estimateLength(probe.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.core.send.PacketAssembler$$ExternalSyntheticLambda2
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((QuicFrame) obj).getFrameLength();
                }
            }).sum()) > i2) {
                PingFrame pingFrame = new PingFrame();
                if (quicPacketCreatePacket.estimateLength(pingFrame.getFrameLength()) > i2) {
                    return Optional.empty();
                }
                probe = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{pingFrame});
            }
            quicPacketCreatePacket.setIsProbe(true);
            quicPacketCreatePacket.addFrames(probe);
            return Optional.of(new SendItem(quicPacketCreatePacket));
        }
        if (this.requestQueue.hasRequests()) {
            int iEstimateLength = quicPacketCreatePacket.estimateLength(1000) - 1000;
            while (iEstimateLength < iMin) {
                int i3 = iMin - iEstimateLength;
                int i4 = i3 - frameLength;
                Optional next = this.requestQueue.next(i4);
                if (!TlsClientEngineImpl$$ExternalSyntheticBackport1.m(next) || frameLength <= 0) {
                    i3 = i4;
                } else {
                    next = this.requestQueue.next(i3);
                }
                if (TlsClientEngineImpl$$ExternalSyntheticBackport1.m(next)) {
                    break;
                }
                QuicFrame frame = ((SendRequest) next.get()).getFrame(i3);
                if (frame != null) {
                    if (frame.getFrameLength() > i3) {
                        throw new RuntimeException("supplier does not produce frame of right (max) size: " + frame.getFrameLength() + " > " + i3 + " frame: " + frame);
                    }
                    iEstimateLength += frame.getFrameLength();
                    quicPacketCreatePacket.addFrame(frame);
                    arrayList.add(((SendRequest) next.get()).getLostCallback());
                    if (frameLength > 0 && iEstimateLength + frameLength <= iMin) {
                        quicPacketCreatePacket.addFrame(ackFrame);
                        arrayList.add(EMPTY_CALLBACK);
                        this.ackGenerator.registerAckSendWithPacket(ackFrame, quicPacketCreatePacket.getPacketNumber().longValue());
                        iEstimateLength += ackFrame.getFrameLength();
                        frameLength = 0;
                    }
                }
            }
        }
        if (this.requestQueue.hasProbe() && quicPacketCreatePacket.getFrames().isEmpty()) {
            this.requestQueue.getProbe();
            quicPacketCreatePacket.setIsProbe(true);
            quicPacketCreatePacket.addFrame(new PingFrame());
            arrayList.add(EMPTY_CALLBACK);
        }
        if (quicPacketCreatePacket.getFrames().isEmpty()) {
            restorePacketNumber();
            optionalOf = Optional.empty();
        } else {
            optionalOf = Optional.of(new SendItem(quicPacketCreatePacket, createPacketLostCallback(quicPacketCreatePacket, arrayList)));
        }
        if (this.stopping && this.requestQueue.isEmpty(false) && (consumer = this.finalizerCallback) != null) {
            consumer.accept(this);
        }
        return optionalOf;
    }

    protected long nextPacketNumber() {
        return this.packetNumberGenerator.nextPacketNumber();
    }

    protected void restorePacketNumber() {
        this.packetNumberGenerator.restorePacketNumber();
    }

    private Consumer createPacketLostCallback(QuicPacket quicPacket, final List list) {
        if (quicPacket.getFrames().size() != list.size()) {
            throw new IllegalStateException();
        }
        return new Consumer() { // from class: tech.kwik.core.send.PacketAssembler$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PacketAssembler.lambda$createPacketLostCallback$2(list, (QuicPacket) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createPacketLostCallback$2(List list, QuicPacket quicPacket) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != EMPTY_CALLBACK) {
                ((Consumer) list.get(i)).accept((QuicFrame) quicPacket.getFrames().get(i));
            }
        }
    }

    /* JADX INFO: renamed from: tech.kwik.core.send.PacketAssembler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$common$EncryptionLevel;

        static {
            int[] iArr = new int[EncryptionLevel.values().length];
            $SwitchMap$tech$kwik$core$common$EncryptionLevel = iArr;
            try {
                iArr[EncryptionLevel.Handshake.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.App.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.ZeroRTT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected QuicPacket createPacket(byte[] bArr, byte[] bArr2) {
        QuicPacket handshakePacket;
        int i = AnonymousClass1.$SwitchMap$tech$kwik$core$common$EncryptionLevel[this.level.ordinal()];
        if (i == 1) {
            handshakePacket = new HandshakePacket(this.quicVersion.getVersion(), bArr, bArr2, null);
        } else if (i == 2) {
            handshakePacket = new ShortHeaderPacket(this.quicVersion.getVersion(), bArr2, null);
        } else if (i == 3) {
            handshakePacket = new ZeroRttPacket(this.quicVersion.getVersion(), bArr, bArr2, null);
        } else {
            throw new RuntimeException();
        }
        handshakePacket.setPacketNumber(nextPacketNumber());
        return handshakePacket;
    }

    public void stop(Consumer consumer) {
        this.finalizerCallback = consumer;
        this.requestQueue.clear(false);
        this.stopping = true;
    }

    public String toString() {
        return "PacketAssembler[" + this.level + "]";
    }
}
