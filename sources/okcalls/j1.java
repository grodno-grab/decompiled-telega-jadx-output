package okcalls;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import ru.ok.android.webrtc.protocol.screenshare.Codec;
import ru.ok.android.webrtc.protocol.screenshare.ScreensharePacketFlags;

/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends ScreensharePacketFlags {
    public final int b;
    public final Codec c;
    public final int d;
    public final ByteBuffer e;

    public j1(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        byteBufferWrap.get();
        this.b = byteBufferWrap.getShort() & 65535;
        byteBufferWrap.getInt();
        this.c = Codec.safeValueOf(byteBufferWrap.get());
        this.d = byteBufferWrap.getShort() & 65535;
        setFlagValue(byteBufferWrap.get());
        this.e = byteBufferWrap.slice();
    }
}
