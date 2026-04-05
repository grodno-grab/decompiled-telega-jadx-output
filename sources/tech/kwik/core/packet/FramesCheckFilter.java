package tech.kwik.core.packet;

import java.util.function.Predicate;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.frame.AckFrame;
import tech.kwik.core.frame.ConnectionCloseFrame;
import tech.kwik.core.frame.CryptoFrame;
import tech.kwik.core.frame.HandshakeDoneFrame;
import tech.kwik.core.frame.NewTokenFrame;
import tech.kwik.core.frame.Padding;
import tech.kwik.core.frame.PathResponseFrame;
import tech.kwik.core.frame.PingFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.impl.TransportError;

/* JADX INFO: loaded from: classes5.dex */
public class FramesCheckFilter extends BasePacketFilter {
    private void checkFrames(ShortHeaderPacket shortHeaderPacket) {
    }

    public FramesCheckFilter(PacketFilter packetFilter) {
        super(packetFilter);
    }

    @Override // tech.kwik.core.packet.PacketFilter
    public void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData) throws TransportError {
        checkNotEmpty(quicPacket);
        if (quicPacket instanceof InitialPacket) {
            checkFrames((InitialPacket) quicPacket);
        } else if (quicPacket instanceof HandshakePacket) {
            checkFrames((HandshakePacket) quicPacket);
        } else if (quicPacket instanceof ZeroRttPacket) {
            checkFrames((ZeroRttPacket) quicPacket);
        } else if (quicPacket instanceof ShortHeaderPacket) {
            checkFrames((ShortHeaderPacket) quicPacket);
        }
        next(quicPacket, packetMetaData);
    }

    private void checkFrames(InitialPacket initialPacket) throws TransportError {
        if (initialPacket.getFrames().stream().allMatch(new Predicate() { // from class: tech.kwik.core.packet.FramesCheckFilter$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FramesCheckFilter.lambda$checkFrames$0((QuicFrame) obj);
            }
        })) {
            return;
        }
        discard(initialPacket, "packet contains frame type that is not permitted");
        throw new TransportError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION, "packet contains frame type that is not permitted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$checkFrames$0(QuicFrame quicFrame) {
        return (quicFrame instanceof Padding) || (quicFrame instanceof PingFrame) || (quicFrame instanceof AckFrame) || (quicFrame instanceof CryptoFrame) || ((quicFrame instanceof ConnectionCloseFrame) && ((ConnectionCloseFrame) quicFrame).getFrameType() == 28);
    }

    private void checkFrames(ZeroRttPacket zeroRttPacket) throws TransportError {
        if (zeroRttPacket.getFrames().stream().anyMatch(new Predicate() { // from class: tech.kwik.core.packet.FramesCheckFilter$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FramesCheckFilter.lambda$checkFrames$1((QuicFrame) obj);
            }
        })) {
            discard(zeroRttPacket, "packet contains frame type that is not permitted");
            throw new TransportError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION, "packet contains frame type that is not permitted");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$checkFrames$1(QuicFrame quicFrame) {
        return (quicFrame instanceof CryptoFrame) || (quicFrame instanceof AckFrame) || (quicFrame instanceof NewTokenFrame) || (quicFrame instanceof PathResponseFrame) || (quicFrame instanceof HandshakeDoneFrame);
    }

    private void checkFrames(HandshakePacket handshakePacket) throws TransportError {
        if (handshakePacket.getFrames().stream().allMatch(new Predicate() { // from class: tech.kwik.core.packet.FramesCheckFilter$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FramesCheckFilter.lambda$checkFrames$2((QuicFrame) obj);
            }
        })) {
            return;
        }
        discard(handshakePacket, "packet contains frame type that is not permitted");
        throw new TransportError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION, "packet contains frame type that is not permitted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$checkFrames$2(QuicFrame quicFrame) {
        return (quicFrame instanceof Padding) || (quicFrame instanceof PingFrame) || (quicFrame instanceof AckFrame) || (quicFrame instanceof CryptoFrame) || ((quicFrame instanceof ConnectionCloseFrame) && ((ConnectionCloseFrame) quicFrame).getFrameType() == 28);
    }

    private void checkNotEmpty(QuicPacket quicPacket) throws TransportError {
        if ((quicPacket instanceof RetryPacket) || (quicPacket instanceof VersionNegotiationPacket) || !quicPacket.getFrames().isEmpty()) {
            return;
        }
        discard(quicPacket, "packet must contain at least one frame");
        throw new TransportError(QuicConstants$TransportErrorCode.PROTOCOL_VIOLATION, "packet must contain at least one frame");
    }
}
