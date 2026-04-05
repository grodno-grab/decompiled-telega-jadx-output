package tech.kwik.core.recovery;

import j$.time.Instant;
import java.util.function.Consumer;
import tech.kwik.core.packet.PacketInfo;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
class PacketStatus extends PacketInfo {
    private boolean acked;
    private boolean lost;

    public PacketStatus(Instant instant, QuicPacket quicPacket, Consumer consumer) {
        super(instant, quicPacket, consumer);
    }

    public synchronized boolean acked() {
        return this.acked;
    }

    public synchronized boolean setAcked() {
        if (this.acked || this.lost) {
            return false;
        }
        this.acked = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean inFlight() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.acked     // Catch: java.lang.Throwable -> Lb
            if (r0 != 0) goto Ld
            boolean r0 = r1.lost     // Catch: java.lang.Throwable -> Lb
            if (r0 != 0) goto Ld
            r0 = 1
            goto Le
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.kwik.core.recovery.PacketStatus.inFlight():boolean");
    }

    public synchronized boolean setLost() {
        if (this.acked || this.lost) {
            return false;
        }
        this.lost = true;
        return true;
    }

    public String status() {
        if (this.acked) {
            return "Acked";
        }
        if (this.lost) {
            return "Lost";
        }
        return "Inflight";
    }

    public String toString() {
        return "Packet " + packet().getEncryptionLevel().name().charAt(0) + "|" + (packet().getPacketNumber().longValue() >= 0 ? packet().getPacketNumber() : ".") + "| |" + packet().getSize() + "|" + status();
    }
}
