package ru.ok.android.webrtc.protocol.screenshare.send;

import java.nio.ByteBuffer;
import ru.ok.android.webrtc.protocol.screenshare.Codec;
import ru.ok.android.webrtc.protocol.screenshare.ScreensharePacketFlags;

/* JADX INFO: loaded from: classes5.dex */
public class DataChannelSendPacket extends ScreensharePacketFlags {
    public final byte b = 1;
    public final int c;
    public final long d;
    public final Codec e;
    public final int f;
    public final ByteBuffer g;

    public DataChannelSendPacket(int i, long j, Codec codec, int i2, boolean z, boolean z2, boolean z3, boolean z4, ByteBuffer byteBuffer) {
        this.c = i;
        this.d = j;
        this.e = codec;
        this.f = i2;
        setStart(z);
        setEnd(z2);
        setKeyFrame(z3);
        setEos(z4);
        this.g = byteBuffer;
    }

    public ByteBuffer getPayload() {
        return this.g;
    }

    public ByteBuffer header() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(11);
        byteBufferAllocate.put(this.b);
        byteBufferAllocate.putShort((short) this.c);
        byteBufferAllocate.putInt((int) this.d);
        byteBufferAllocate.put(this.e.encodedValue);
        byteBufferAllocate.putShort((short) this.f);
        byteBufferAllocate.put(getFlagValue());
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }
}
