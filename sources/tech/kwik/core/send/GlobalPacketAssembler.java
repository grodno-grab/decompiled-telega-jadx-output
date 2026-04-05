package tech.kwik.core.send;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import tech.kwik.core.ack.AckGenerator;
import tech.kwik.core.ack.GlobalAckGenerator;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.Padding;
import tech.kwik.core.frame.PathChallengeFrame;
import tech.kwik.core.frame.PathResponseFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.VersionHolder;
import tech.kwik.core.packet.InitialPacket;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalPacketAssembler {
    private volatile EncryptionLevel[] enabledLevels;
    private volatile PacketAssembler[] packetAssembler = new PacketAssembler[EncryptionLevel.values().length];
    private SendRequestQueue[] sendRequestQueue;

    public GlobalPacketAssembler(final VersionHolder versionHolder, SendRequestQueue[] sendRequestQueueArr, final GlobalAckGenerator globalAckGenerator) {
        this.sendRequestQueue = sendRequestQueueArr;
        final PacketNumberGenerator packetNumberGenerator = new PacketNumberGenerator();
        Arrays.stream(EncryptionLevel.values()).forEach(new Consumer() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$new$0(globalAckGenerator, versionHolder, packetNumberGenerator, (EncryptionLevel) obj);
            }
        });
        this.enabledLevels = new EncryptionLevel[]{EncryptionLevel.Initial, EncryptionLevel.ZeroRTT, EncryptionLevel.Handshake};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(GlobalAckGenerator globalAckGenerator, VersionHolder versionHolder, PacketNumberGenerator packetNumberGenerator, EncryptionLevel encryptionLevel) {
        AckGenerator nullAckGenerator;
        int iOrdinal = encryptionLevel.ordinal();
        if (encryptionLevel != EncryptionLevel.ZeroRTT) {
            nullAckGenerator = globalAckGenerator.getAckGenerator(encryptionLevel.relatedPnSpace());
        } else {
            nullAckGenerator = new NullAckGenerator();
        }
        AckGenerator ackGenerator = nullAckGenerator;
        int i = AnonymousClass1.$SwitchMap$tech$kwik$core$common$EncryptionLevel[encryptionLevel.ordinal()];
        if (i == 1 || i == 2) {
            this.packetAssembler[iOrdinal] = new PacketAssembler(versionHolder, encryptionLevel, this.sendRequestQueue[iOrdinal], ackGenerator, packetNumberGenerator);
        } else if (i == 3) {
            this.packetAssembler[iOrdinal] = new InitialPacketAssembler(versionHolder, this.sendRequestQueue[iOrdinal], ackGenerator);
        } else {
            this.packetAssembler[iOrdinal] = new PacketAssembler(versionHolder, encryptionLevel, this.sendRequestQueue[iOrdinal], ackGenerator);
        }
    }

    /* JADX INFO: renamed from: tech.kwik.core.send.GlobalPacketAssembler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$common$EncryptionLevel;

        static {
            int[] iArr = new int[EncryptionLevel.values().length];
            $SwitchMap$tech$kwik$core$common$EncryptionLevel = iArr;
            try {
                iArr[EncryptionLevel.ZeroRTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.App.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$core$common$EncryptionLevel[EncryptionLevel.Initial.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public List assemble(int i, int i2, byte[] bArr, byte[] bArr2) {
        ArrayList arrayList = new ArrayList();
        int length = bArr2.length + 19;
        int iMin = Integer.min(i, i2);
        int i3 = 0;
        boolean z = false;
        boolean z2 = false;
        for (EncryptionLevel encryptionLevel : this.enabledLevels) {
            PacketAssembler packetAssembler = this.packetAssembler[encryptionLevel.ordinal()];
            if (packetAssembler != null) {
                Optional optionalAssemble = packetAssembler.assemble(iMin, i2 - i3, bArr, bArr2);
                if (optionalAssemble.isPresent()) {
                    arrayList.add((SendItem) optionalAssemble.get());
                    int iEstimateLength = ((SendItem) optionalAssemble.get()).getPacket().estimateLength(0);
                    i3 += iEstimateLength;
                    iMin -= iEstimateLength;
                    if (encryptionLevel == EncryptionLevel.Initial) {
                        z = true;
                    }
                    if (((SendItem) optionalAssemble.get()).getPacket().getFrames().stream().anyMatch(new Predicate() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda1
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return GlobalPacketAssembler.lambda$assemble$1((QuicFrame) obj);
                        }
                    })) {
                        z2 = true;
                    }
                }
                if (iMin < length && i2 - i3 < length) {
                    break;
                }
            }
        }
        if (z && i3 < 1200) {
            final int i4 = 1200 - i3;
            arrayList.stream().map(new Function() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda2
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((SendItem) obj).getPacket();
                }
            }).filter(new Predicate() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda3
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return GlobalPacketAssembler.lambda$assemble$3((QuicPacket) obj);
                }
            }).findFirst().ifPresent(new Consumer() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GlobalPacketAssembler.lambda$assemble$4(i4, (QuicPacket) obj);
                }
            });
            i3 += i4;
        }
        if (z2 && i3 < 1200) {
            final int i5 = 1200 - i3;
            arrayList.stream().map(new Function() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((SendItem) obj).getPacket();
                }
            }).findFirst().ifPresent(new Consumer() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda6
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    GlobalPacketAssembler.lambda$assemble$6(i5, (QuicPacket) obj);
                }
            });
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$assemble$1(QuicFrame quicFrame) {
        return (quicFrame instanceof PathChallengeFrame) || (quicFrame instanceof PathResponseFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$assemble$3(QuicPacket quicPacket) {
        return quicPacket instanceof InitialPacket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$assemble$4(int i, QuicPacket quicPacket) {
        quicPacket.addFrame(new Padding(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$assemble$6(int i, QuicPacket quicPacket) {
        quicPacket.addFrame(new Padding(i));
    }

    public Optional nextDelayedSendTime() {
        return Arrays.stream(this.enabledLevels).map(new Function() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f$0.lambda$nextDelayedSendTime$7((EncryptionLevel) obj);
            }
        }).map(new Function() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda8
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((SendRequestQueue) obj).nextDelayedSend();
            }
        }).filter(new Predicate() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Objects.nonNull((Instant) obj);
            }
        }).findFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SendRequestQueue lambda$nextDelayedSendTime$7(EncryptionLevel encryptionLevel) {
        return this.sendRequestQueue[encryptionLevel.ordinal()];
    }

    public void stop(final PnSpace pnSpace) {
        this.packetAssembler[pnSpace.relatedEncryptionLevel().ordinal()].stop(new Consumer() { // from class: tech.kwik.core.send.GlobalPacketAssembler$$ExternalSyntheticLambda10
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$stop$9(pnSpace, (PacketAssembler) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stop$9(PnSpace pnSpace, PacketAssembler packetAssembler) {
        this.packetAssembler[pnSpace.relatedEncryptionLevel().ordinal()] = null;
    }

    public void setInitialToken(byte[] bArr) {
        ((InitialPacketAssembler) this.packetAssembler[EncryptionLevel.Initial.ordinal()]).setInitialToken(bArr);
    }

    public void enableAppLevel() {
        this.enabledLevels = EncryptionLevel.values();
    }
}
