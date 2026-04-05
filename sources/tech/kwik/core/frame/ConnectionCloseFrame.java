package tech.kwik.core.frame;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;
import tech.kwik.core.generic.IntegerTooLargeException;
import tech.kwik.core.generic.InvalidIntegerEncodingException;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;
import tech.kwik.core.packet.PacketMetaData;
import tech.kwik.core.packet.QuicPacket;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionCloseFrame extends QuicFrame {
    private long errorCode;
    private int frameType;
    private byte[] reasonPhrase;
    private int tlsError;
    private long triggeringFrameType;

    @Override // tech.kwik.core.frame.QuicFrame
    public boolean isAckEliciting() {
        return false;
    }

    public ConnectionCloseFrame(Version version) {
        this.reasonPhrase = new byte[0];
        this.tlsError = -1;
        this.frameType = 28;
        this.errorCode = 0L;
    }

    public ConnectionCloseFrame(Version version, long j, boolean z, String str) {
        this.reasonPhrase = new byte[0];
        this.tlsError = -1;
        this.frameType = z ? 28 : 29;
        this.errorCode = j;
        if (j >= 256 && j < 512) {
            this.tlsError = (int) (j - 256);
        }
        if (str == null || PeerConnectionClient$$ExternalSyntheticBackport0.m(str)) {
            return;
        }
        this.reasonPhrase = str.getBytes(StandardCharsets.UTF_8);
    }

    public ConnectionCloseFrame parse(ByteBuffer byteBuffer, Logger logger) throws InvalidIntegerEncodingException, IntegerTooLargeException {
        int i = byteBuffer.get() & 255;
        this.frameType = i;
        if (i != 28 && i != 29) {
            throw new RuntimeException();
        }
        this.errorCode = VariableLengthInteger.parseLong(byteBuffer);
        if (this.frameType == 28) {
            this.triggeringFrameType = VariableLengthInteger.parseLong(byteBuffer);
        }
        int i2 = VariableLengthInteger.parseInt(byteBuffer);
        if (i2 > 0) {
            byte[] bArr = new byte[i2];
            this.reasonPhrase = bArr;
            byteBuffer.get(bArr);
        }
        if (this.frameType == 28) {
            long j = this.errorCode;
            if (j >= 256 && j < 512) {
                this.tlsError = (int) (j - 256);
            }
        }
        return this;
    }

    public boolean hasTransportError() {
        return this.frameType == 28 && this.errorCode != 0;
    }

    public boolean hasTlsError() {
        return this.tlsError != -1;
    }

    public long getTlsError() {
        if (hasTlsError()) {
            return this.tlsError;
        }
        throw new IllegalStateException("Close does not have a TLS error");
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    public boolean hasReasonPhrase() {
        return this.reasonPhrase != null;
    }

    public String getReasonPhrase() {
        try {
            return new String(this.reasonPhrase, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public boolean hasApplicationProtocolError() {
        return this.frameType == 29 && this.errorCode != 0;
    }

    public boolean hasError() {
        return hasTransportError() || hasApplicationProtocolError();
    }

    public int getFrameType() {
        return this.frameType;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public int getFrameLength() {
        return VariableLengthInteger.bytesNeeded(this.errorCode) + 1 + (this.frameType == 28 ? VariableLengthInteger.bytesNeeded(0L) : 0) + VariableLengthInteger.bytesNeeded(this.reasonPhrase.length) + this.reasonPhrase.length;
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void serialize(ByteBuffer byteBuffer) {
        if (this.frameType == 28) {
            byteBuffer.put((byte) 28);
            VariableLengthInteger.encode(this.errorCode, byteBuffer);
            VariableLengthInteger.encode(0, byteBuffer);
            VariableLengthInteger.encode(this.reasonPhrase.length, byteBuffer);
            byteBuffer.put(this.reasonPhrase);
            return;
        }
        byteBuffer.put((byte) 29);
        VariableLengthInteger.encode(this.errorCode, byteBuffer);
        VariableLengthInteger.encode(this.reasonPhrase.length, byteBuffer);
        byteBuffer.put(this.reasonPhrase);
    }

    public String toString() {
        Object objValueOf;
        if (hasTlsError()) {
            objValueOf = "TLS " + this.tlsError;
        } else {
            objValueOf = Long.valueOf(this.errorCode);
        }
        long j = this.triggeringFrameType;
        byte[] bArr = this.reasonPhrase;
        return "ConnectionCloseFrame[" + objValueOf + "|" + j + "|" + (bArr != null ? new String(bArr) : "-") + "]";
    }

    @Override // tech.kwik.core.frame.QuicFrame
    public void accept(FrameProcessor frameProcessor, QuicPacket quicPacket, PacketMetaData packetMetaData) {
        frameProcessor.process(this, quicPacket, packetMetaData);
    }
}
