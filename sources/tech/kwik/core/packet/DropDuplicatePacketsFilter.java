package tech.kwik.core.packet;

import java.util.Arrays;
import tech.kwik.core.common.PnSpace;

/* JADX INFO: loaded from: classes5.dex */
public class DropDuplicatePacketsFilter extends BasePacketFilter {
    private final WindowBasedProcessedPacketChecker[] packetNumberSpace;

    public DropDuplicatePacketsFilter(PacketFilter packetFilter) {
        this(packetFilter, 32, 32, 1024);
    }

    public DropDuplicatePacketsFilter(PacketFilter packetFilter, int... iArr) {
        super(packetFilter);
        this.packetNumberSpace = new WindowBasedProcessedPacketChecker[PnSpace.values().length];
        for (PnSpace pnSpace : PnSpace.values()) {
            this.packetNumberSpace[pnSpace.ordinal()] = new WindowBasedProcessedPacketChecker(iArr[pnSpace.ordinal()]);
        }
    }

    @Override // tech.kwik.core.packet.PacketFilter
    public void processPacket(QuicPacket quicPacket, PacketMetaData packetMetaData) {
        if (quicPacket.getPnSpace() == null || this.packetNumberSpace[quicPacket.getPnSpace().ordinal()].checkPacketNumber(quicPacket)) {
            next(quicPacket, packetMetaData);
        } else {
            discard(quicPacket, "duplicate packet");
        }
    }

    private class WindowBasedProcessedPacketChecker {
        private long[] processedPackets;
        private final int windowSize;

        public WindowBasedProcessedPacketChecker(int i) {
            this.windowSize = i;
            long[] jArr = new long[i];
            this.processedPackets = jArr;
            Arrays.fill(jArr, -1L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean checkPacketNumber(QuicPacket quicPacket) {
            Long packetNumber = quicPacket.getPacketNumber();
            int iLongValue = (int) (packetNumber.longValue() % ((long) this.windowSize));
            long jLongValue = packetNumber.longValue();
            long[] jArr = this.processedPackets;
            if (jLongValue <= jArr[iLongValue]) {
                return false;
            }
            jArr[iLongValue] = packetNumber.longValue();
            return true;
        }
    }
}
