package tech.kwik.core.frame;

import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public interface FrameProcessor {
    void process(AckFrame ackFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(ConnectionCloseFrame connectionCloseFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(CryptoFrame cryptoFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(DataBlockedFrame dataBlockedFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(DatagramFrame datagramFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(HandshakeDoneFrame handshakeDoneFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(MaxDataFrame maxDataFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(MaxStreamDataFrame maxStreamDataFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(MaxStreamsFrame maxStreamsFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(NewConnectionIdFrame newConnectionIdFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(NewTokenFrame newTokenFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(Padding padding, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(PathChallengeFrame pathChallengeFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(PathResponseFrame pathResponseFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(PingFrame pingFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(ResetStreamFrame resetStreamFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(RetireConnectionIdFrame retireConnectionIdFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(StopSendingFrame stopSendingFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(StreamDataBlockedFrame streamDataBlockedFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(StreamFrame streamFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);

    void process(StreamsBlockedFrame streamsBlockedFrame, QuicPacket quicPacket, PacketMetaData packetMetaData);
}
