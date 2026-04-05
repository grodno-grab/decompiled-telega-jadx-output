package tech.kwik.core.log;

import j$.time.Instant;
import java.util.List;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public interface QLog {
    void emitCongestionControlMetrics(long j, long j2);

    void emitConnectionClosedEvent(Instant instant);

    void emitConnectionClosedEvent(Instant instant, long j, String str);

    void emitPacketLostEvent(QuicPacket quicPacket, Instant instant);

    void emitPacketSentEvent(List list, Instant instant);

    void emitRecoveryMetrics(long j, long j2, int i, int i2, int i3);
}
