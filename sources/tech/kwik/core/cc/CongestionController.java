package tech.kwik.core.cc;

import java.util.List;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public interface CongestionController {
    void discard(List list);

    long getBytesInFlight();

    long getWindowSize();

    void registerAcked(List list);

    void registerInFlight(QuicPacket quicPacket);

    void registerLost(List list);

    long remainingCwnd();
}
