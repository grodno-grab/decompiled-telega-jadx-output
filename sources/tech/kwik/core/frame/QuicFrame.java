package tech.kwik.core.frame;

import java.nio.ByteBuffer;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public abstract class QuicFrame {
    public abstract void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData);

    public abstract int getFrameLength();

    public boolean isAckEliciting() {
        return true;
    }

    public abstract void serialize(ByteBuffer byteBuffer);

    protected int parseVariableLengthIntegerLimitedToInt(ByteBuffer byteBuffer) throws TransportError {
        try {
            return VariableLengthInteger.parseInt(byteBuffer);
        } catch (IntegerTooLargeException unused) {
            throw new TransportError(QuicConstants$TransportErrorCode.INTERNAL_ERROR, "value too large");
        }
    }
}
