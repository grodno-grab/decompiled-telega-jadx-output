package tech.kwik.core.log;

import j$.time.Instant;
import java.util.List;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class NullQLog implements QLog {
    @Override // tech.kwik.core.log.QLog
    public void emitCongestionControlMetrics(long j, long j2) {
    }

    @Override // tech.kwik.core.log.QLog
    public void emitConnectionClosedEvent(Instant instant) {
    }

    @Override // tech.kwik.core.log.QLog
    public void emitConnectionClosedEvent(Instant instant, long j, String str) {
    }

    @Override // tech.kwik.core.log.QLog
    public void emitPacketLostEvent(QuicPacket quicPacket, Instant instant) {
    }

    @Override // tech.kwik.core.log.QLog
    public void emitPacketSentEvent(List list, Instant instant) {
    }

    @Override // tech.kwik.core.log.QLog
    public void emitRecoveryMetrics(long j, long j2, int i, int i2, int i3) {
    }
}
