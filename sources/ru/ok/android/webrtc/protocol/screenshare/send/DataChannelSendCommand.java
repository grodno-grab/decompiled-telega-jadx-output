package ru.ok.android.webrtc.protocol.screenshare.send;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class DataChannelSendCommand {
    public final byte a;

    public DataChannelSendCommand(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get();
        this.a = byteBufferWrap.get();
        byteBufferWrap.getShort();
    }

    public boolean isKeyFrameRequest() {
        return this.a == 1;
    }
}
